package ma.enset.transfer.query;
import ma.enset.transfer.domain.*; import org.axonframework.eventhandling.EventHandler; import org.springframework.stereotype.Component;
@Component
public class TransferProjection {
 private final TransferRepository repository;
 public TransferProjection(TransferRepository repository){this.repository=repository;}
 @EventHandler public void on(TransferCreatedEvent e){repository.save(new TransferView(e.id(),e.beneficiaryId(),e.sourceRib(),e.amount(),e.description(),e.date(),e.type().name(),e.status().name()));}
 @EventHandler public void on(TransferStatusChangedEvent e){repository.findById(e.id()).ifPresent(v->{v.setStatus(e.status().name());repository.save(v);});}
}
