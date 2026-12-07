package ma.enset.beneficiary.domain;
import java.util.UUID;
public record BeneficiaryCreatedEvent(UUID id, String firstName, String lastName, String rib, BeneficiaryType type) {}
