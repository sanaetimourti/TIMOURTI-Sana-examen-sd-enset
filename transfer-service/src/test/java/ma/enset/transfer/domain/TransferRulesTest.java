package ma.enset.transfer.domain;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
class TransferRulesTest {
 private AggregateTestFixture<TransferAggregate> fixture;
 private final UUID id=UUID.randomUUID(), beneficiary=UUID.randomUUID();
 private CreateTransferCommand valid(){return new CreateTransferCommand(id,beneficiary,"001234567890123456789012",new BigDecimal("250"),"Test",Instant.parse("2026-01-01T10:00:00Z"),TransferType.NORMAL);}
 @BeforeEach void setUp(){fixture=new AggregateTestFixture<>(TransferAggregate.class);}
 @Test void createsTransferInPending(){
  CreateTransferCommand c=valid();
  fixture.givenNoPriorActivity().when(c).expectEvents(new TransferCreatedEvent(id,beneficiary,c.sourceRib(),c.amount(),c.description(),c.date(),c.type(),TransferStatus.PENDING));
 }
 @Test void rejectsAmountOf100Dh(){
  CreateTransferCommand c=valid();
  fixture.givenNoPriorActivity().when(new CreateTransferCommand(id,beneficiary,c.sourceRib(),new BigDecimal("100"),c.description(),c.date(),c.type()))
   .expectException(IllegalArgumentException.class);
 }
 @Test void allowsPendingToExecuted(){
  CreateTransferCommand c=valid();
  fixture.given(new TransferCreatedEvent(id,beneficiary,c.sourceRib(),c.amount(),c.description(),c.date(),c.type(),TransferStatus.PENDING))
   .when(new ChangeTransferStatusCommand(id,TransferStatus.EXECUTED))
   .expectEvents(new TransferStatusChangedEvent(id,TransferStatus.EXECUTED));
 }
 @Test void rejectsTransitionFromExecuted(){
  CreateTransferCommand c=valid();
  fixture.given(new TransferCreatedEvent(id,beneficiary,c.sourceRib(),c.amount(),c.description(),c.date(),c.type(),TransferStatus.EXECUTED))
   .when(new ChangeTransferStatusCommand(id,TransferStatus.CANCELED)).expectException(IllegalArgumentException.class);
 }
}
