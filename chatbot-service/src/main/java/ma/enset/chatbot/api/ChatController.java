package ma.enset.chatbot.api;
import org.springframework.web.bind.annotation.*; import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono; import java.util.*;
@RestController @RequestMapping("/api/chat") @CrossOrigin
public class ChatController {
 private final WebClient client=WebClient.builder().build();
 public record ChatRequest(String message){}
 @PostMapping public Mono<Map<String,String>> chat(@RequestBody ChatRequest request){
  String q=request.message()==null?"":request.message().toLowerCase();
  String answer;
  if(q.contains("bénéficiaire")||q.contains("beneficiaire")) answer="Je peux consulter les bénéficiaires. Utilisez la liste des bénéficiaires dans l'espace Banque.";
  else if(q.contains("virement")) answer="Un virement doit dépasser 100 DH. Son état initial est PENDING; il peut ensuite être EXECUTED, REJECTED ou CANCELED.";
  else answer="Bonjour ! Je suis l'assistant bancaire. Posez-moi une question sur les bénéficiaires ou les virements.";
  return Mono.just(Map.of("answer",answer,"source","assistant POC"));
 }
}
