package ma.enset.transfer.query;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.UUID;
public interface TransferRepository extends JpaRepository<TransferView,UUID>{}
