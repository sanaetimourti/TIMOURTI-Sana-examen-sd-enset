package ma.enset.transfer.api;
import ma.enset.transfer.domain.*; import ma.enset.transfer.query.*;
import org.axonframework.commandhandling.gateway.CommandGateway; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal; import java.time.Instant; import java.util.*;
@RestController @RequestMapping("/api/transfers") @CrossOrigin
public class TransferController {
 private final CommandGateway gateway; private final TransferRepository repository;
 public TransferController(CommandGateway gateway,TransferRepository repository){this.gateway=gateway;this.repository=repository;}
 public record CreateRequest(UUID beneficiaryId,String sourceRib,BigDecimal amount,String description,TransferType type){}
 public record StatusRequest(TransferStatus status){}
 @PostMapping public ResponseEntity<Map<String,Object>> create(@RequestBody CreateRequest r){
  UUID id=UUID.randomUUID(); gateway.sendAndWait(new CreateTransferCommand(id,r.beneficiaryId(),r.sourceRib(),r.amount(),r.description(),Instant.now(),r.type()));
  return ResponseEntity.accepted().body(Map.of("id",id,"status","PENDING"));
 }
 @PatchMapping("/{id}/status") public ResponseEntity<Map<String,String>> status(@PathVariable UUID id,@RequestBody StatusRequest r){
  gateway.sendAndWait(new ChangeTransferStatusCommand(id,r.status())); return ResponseEntity.ok(Map.of("message","Statut mis à jour","status",r.status().name()));
 }
 @GetMapping public List<TransferView> all(){return repository.findAll();}
 @GetMapping("/{id}") public ResponseEntity<TransferView> one(@PathVariable UUID id){return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
}
