package ma.enset.transfer.domain;
import java.util.UUID;
public record TransferStatusChangedEvent(UUID id,TransferStatus status){}
