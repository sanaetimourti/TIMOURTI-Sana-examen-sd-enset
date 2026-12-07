package ma.enset.beneficiary.domain;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;
import java.util.UUID;
@Aggregate
public class BeneficiaryAggregate {
 @AggregateIdentifier private UUID id;
 protected BeneficiaryAggregate() {}
 @CommandHandler
 public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
  if (command.id()==null || command.firstName()==null || command.firstName().isBlank()
      || command.lastName()==null || command.lastName().isBlank() || command.type()==null)
   throw new IllegalArgumentException("Informations du bénéficiaire invalides");
  if (!isValidRib(command.rib())) throw new IllegalArgumentException("RIB invalide");
  apply(new BeneficiaryCreatedEvent(command.id(), command.firstName().trim(), command.lastName().trim(),
      command.rib().replaceAll("\\s",""), command.type()));
 }
 private boolean isValidRib(String rib) {
  // Simulation privée du service REST de validation RIB : format marocain de 24 chiffres.
  return rib != null && rib.replaceAll("\\s","").matches("\\d{24}");
 }
 @EventSourcingHandler public void on(BeneficiaryCreatedEvent event) { this.id=event.id(); }
}
