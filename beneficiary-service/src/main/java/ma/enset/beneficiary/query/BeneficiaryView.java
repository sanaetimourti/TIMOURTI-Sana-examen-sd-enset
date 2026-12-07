package ma.enset.beneficiary.query;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
@Entity @Table(name="beneficiary_view")
public class BeneficiaryView {
 @Id private UUID id; private String firstName; private String lastName; private String rib; private String type;
 protected BeneficiaryView() {}
 public BeneficiaryView(UUID id,String firstName,String lastName,String rib,String type) {
  this.id=id; this.firstName=firstName; this.lastName=lastName; this.rib=rib; this.type=type;
 }
 public UUID getId(){return id;} public String getFirstName(){return firstName;}
 public String getLastName(){return lastName;} public String getRib(){return rib;} public String getType(){return type;}
}
