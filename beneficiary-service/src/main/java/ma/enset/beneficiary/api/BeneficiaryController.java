package ma.enset.beneficiary.api;
import ma.enset.beneficiary.domain.*;
import ma.enset.beneficiary.query.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/beneficiaries")
@CrossOrigin
public class BeneficiaryController {
 private final CommandGateway gateway; private final BeneficiaryRepository repository;
 public BeneficiaryController(CommandGateway gateway,BeneficiaryRepository repository){this.gateway=gateway;this.repository=repository;}
 public record CreateRequest(String firstName,String lastName,String rib,BeneficiaryType type){}
 @PostMapping public ResponseEntity<Map<String,Object>> create(@RequestBody CreateRequest request) {
  UUID id=UUID.randomUUID();
  gateway.sendAndWait(new CreateBeneficiaryCommand(id,request.firstName(),request.lastName(),request.rib(),request.type()));
  return ResponseEntity.accepted().body(Map.of("id",id,"message","Commande acceptée; projection de lecture mise à jour de manière asynchrone."));
 }
 @GetMapping public List<BeneficiaryView> all(){return repository.findAll();}
 @GetMapping("/{id}") public ResponseEntity<BeneficiaryView> one(@PathVariable UUID id){return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
}
