package ma.enset.beneficiary.query;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface BeneficiaryRepository extends JpaRepository<BeneficiaryView,UUID> {}
