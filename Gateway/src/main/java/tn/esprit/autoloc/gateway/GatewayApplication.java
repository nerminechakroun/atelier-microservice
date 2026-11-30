
package tn.esprit.autoloc.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Bean;
import tn.esprit.autoloc.loadbalancer.CandidatLoadBalancerConfig;

@SpringBootApplication
@EnableDiscoveryClient
@LoadBalancerClient(
        name = "candidat",
        configuration = CandidatLoadBalancerConfig.class
)
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                // Candidat : Random Load Balancer + Circuit Breaker
                .route("Candidat", r -> r
                        .path("/candidat/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .circuitBreaker(config -> config
                                        .setName("candidatCB")
                                        .setFallbackUri("forward:/fallback/candidat")
                                )
                        )
                        .uri("lb://candidat"))

                // Job : Dynamic routing
                .route("Job", r -> r
                        .path("/jobs/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://job"))

                .build();
    }
}
