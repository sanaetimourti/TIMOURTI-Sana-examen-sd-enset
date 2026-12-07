package ma.enset.chatbot.api;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.*;
@RestController
public class McpController {
 private final WebClient client;
 public McpController(@Value("${bank.gateway-url:http://gateway-service:8080}") String gatewayUrl) {
  this.client=WebClient.builder().baseUrl(gatewayUrl).build();
 }
 // POC MCP JSON-RPC : initialize, tools/list et tools/call (transport HTTP).
 @PostMapping(value="/mcp", consumes="application/json", produces="application/json")
 public Map<String,Object> mcp(@RequestBody Map<String,Object> request) {
  Object id=request.getOrDefault("id","");
  String method=String.valueOf(request.get("method"));
  Map<String,Object> result;
  if ("initialize".equals(method)) {
   result=Map.of("protocolVersion","2024-11-05","capabilities",Map.of("tools",Map.of()),
     "serverInfo",Map.of("name","banking-chatbot","version","1.0.0"));
  } else if ("tools/list".equals(method)) {
   result=Map.of("tools",List.of(
    Map.of("name","list_beneficiaries","description","Consulter les bénéficiaires bancaires","inputSchema",Map.of("type","object","properties",Map.of())),
    Map.of("name","list_transfers","description","Consulter les virements bancaires","inputSchema",Map.of("type","object","properties",Map.of()))
   ));
  } else if ("tools/call".equals(method)) {
   Map<?,?> params=(Map<?,?>)request.getOrDefault("params",Map.of());
   String tool=String.valueOf(params.get("name"));
   String path=switch(tool) {
    case "list_beneficiaries" -> "/api/beneficiaries";
    case "list_transfers" -> "/api/transfers";
    default -> null;
   };
   if (path==null) return Map.of("jsonrpc","2.0","id",id,"error",Map.of("code",-32602,"message","Unknown tool"));
   Object data=client.get().uri(path).retrieve().bodyToMono(Object.class).block();
   result=Map.of("content",List.of(Map.of("type","text","text",String.valueOf(data))));
  } else {
   return Map.of("jsonrpc","2.0","id",id,"error",Map.of("code",-32601,"message","Method not found"));
  }
  return Map.of("jsonrpc","2.0","id",id,"result",result);
 }
}
