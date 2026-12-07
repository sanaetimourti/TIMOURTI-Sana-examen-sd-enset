package ma.enset.beneficiary.domain;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.util.UUID;
public record CreateBeneficiaryCommand(@TargetAggregateIdentifier UUID id, String firstName, String lastName, String rib, BeneficiaryType type) {}
