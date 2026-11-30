
package tn.esprit.autoloc.gateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class FallbackController {

    @GetMapping("/fallback/candidat")
    public Mono<ResponseEntity<Map<String, Object>>> candidatFallback() {
        return Mono.just(ResponseEntity.ok(Map.of(
                "message", "Service Candidat temporairement indisponible",
                "degraded", true
        )));
    }
}
