package ma.enset.beneficiary.domain;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.UUID;
class BeneficiaryRulesTest {
 private AggregateTestFixture<BeneficiaryAggregate> fixture;
 @BeforeEach void setUp(){fixture=new AggregateTestFixture<>(BeneficiaryAggregate.class);}
 @Test void createsBeneficiaryWithValidRib(){
  UUID id=UUID.randomUUID();
  fixture.givenNoPriorActivity().when(new CreateBeneficiaryCommand(id,"Sara","Amrani","001234567890123456789012",BeneficiaryType.PHYSICAL))
   .expectEvents(new BeneficiaryCreatedEvent(id,"Sara","Amrani","001234567890123456789012",BeneficiaryType.PHYSICAL));
 }
 @Test void rejectsInvalidRib(){
  fixture.givenNoPriorActivity().when(new CreateBeneficiaryCommand(UUID.randomUUID(),"Sara","Amrani","123",BeneficiaryType.PHYSICAL))
   .expectException(IllegalArgumentException.class);
 }
}
