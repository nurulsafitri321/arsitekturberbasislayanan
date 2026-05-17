package nurul.com.api_gateway;

import org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;


@Configuration
public class RouterConfig {

    @Bean
    public RouterFunction<ServerResponse> produkRoute() {
        return GatewayRouterFunctions.route("PRODUK")
                .route(RequestPredicates.path("/api/produk/**"),
                        HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("PRODUK"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> orderRoute() {
        return GatewayRouterFunctions.route("ORDER-SERVICE")
                .route(RequestPredicates.path("/api/order/**"),
                        HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("ORDER-SERVICE"))
                .build();
    }
}