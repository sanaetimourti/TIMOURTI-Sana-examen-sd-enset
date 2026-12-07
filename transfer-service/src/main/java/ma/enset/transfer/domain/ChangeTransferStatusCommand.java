package ma.enset.transfer.domain;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.util.UUID;
public record ChangeTransferStatusCommand(@TargetAggregateIdentifier UUID id, TransferStatus status) {}
