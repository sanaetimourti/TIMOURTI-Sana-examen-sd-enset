package ma.enset.transfer.query;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant; import java.util.UUID;
@Entity @Table(name="transfer_view")
public class TransferView {
 @Id private UUID id; private UUID beneficiaryId; private String sourceRib; private BigDecimal amount;
 private String description; private Instant date; private String type; private String status;
 protected TransferView(){}
 public TransferView(UUID id,UUID beneficiaryId,String sourceRib,BigDecimal amount,String description,Instant date,String type,String status){
  this.id=id;this.beneficiaryId=beneficiaryId;this.sourceRib=sourceRib;this.amount=amount;this.description=description;this.date=date;this.type=type;this.status=status;
 }
 public UUID getId(){return id;} public UUID getBeneficiaryId(){return beneficiaryId;} public String getSourceRib(){return sourceRib;}
 public BigDecimal getAmount(){return amount;} public String getDescription(){return description;} public Instant getDate(){return date;}
 public String getType(){return type;} public String getStatus(){return status;}
 public void setStatus(String status){this.status=status;}
}
