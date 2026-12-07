package ma.enset.beneficiary.query;
import ma.enset.beneficiary.domain.BeneficiaryCreatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
@Component
public class BeneficiaryProjection {
 private final BeneficiaryRepository repository;
 public BeneficiaryProjection(BeneficiaryRepository repository){this.repository=repository;}
 @EventHandler public void on(BeneficiaryCreatedEvent event) {
  repository.save(new BeneficiaryView(event.id(),event.firstName(),event.lastName(),event.rib(),event.type().name()));
 }
}
