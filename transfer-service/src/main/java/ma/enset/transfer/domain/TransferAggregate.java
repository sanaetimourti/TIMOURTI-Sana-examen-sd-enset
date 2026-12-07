package ma.enset.transfer.domain;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import java.math.BigDecimal; import java.util.UUID;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;
@Aggregate
public class TransferAggregate {
 @AggregateIdentifier private UUID id; private TransferStatus status;
 protected TransferAggregate(){}
 @CommandHandler public TransferAggregate(CreateTransferCommand c){
  if(c.id()==null || c.beneficiaryId()==null || c.sourceRib()==null || !c.sourceRib().replaceAll("\\s","").matches("\\d{24}"))
   throw new IllegalArgumentException("Données du virement invalides (RIB source ou bénéficiaire)");
  if(c.amount()==null || c.amount().compareTo(new BigDecimal("100"))<=0) throw new IllegalArgumentException("Le montant doit être strictement supérieur à 100 DH");
  if(c.type()==null) throw new IllegalArgumentException("Type de virement obligatoire");
  if(!hasSufficientBalance(c.sourceRib(),c.amount())) throw new IllegalArgumentException("Solde insuffisant");
  apply(new TransferCreatedEvent(c.id(),c.beneficiaryId(),c.sourceRib(),c.amount(),c.description(),
      c.date()==null?java.time.Instant.now():c.date(),c.type(),TransferStatus.PENDING));
 }
 @CommandHandler public void handle(ChangeTransferStatusCommand c){
  if(status==null) throw new IllegalStateException("Virement introuvable");
  if(!isAllowed(status,c.status())) throw new IllegalArgumentException("Transition interdite: "+status+" -> "+c.status());
  apply(new TransferStatusChangedEvent(id,c.status()));
 }
 private boolean hasSufficientBalance(String rib,BigDecimal amount){
  // Simulation privée de consultation du compte source; solde POC paramétré à 100000 DH.
  return amount.compareTo(new BigDecimal("100000"))<=0;
 }
 private boolean isAllowed(TransferStatus from,TransferStatus to){
  if(to==null || from==to) return false;
  return switch(from){
   case PENDING -> to==TransferStatus.EXECUTED || to==TransferStatus.REJECTED || to==TransferStatus.CANCELED;
   case EXECUTED, REJECTED, CANCELED -> false;
  };
 }
 @EventSourcingHandler public void on(TransferCreatedEvent e){id=e.id();status=e.status();}
 @EventSourcingHandler public void on(TransferStatusChangedEvent e){status=e.status();}
}
