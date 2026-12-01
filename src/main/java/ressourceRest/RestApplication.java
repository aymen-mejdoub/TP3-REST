package ressourceRest;

import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.jsonb.JsonBindingFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

@ApplicationPath("/api")
public class RestApplication extends ResourceConfig {
    public RestApplication() {
        packages("ressourceRest");
        register(JsonBindingFeature.class);
        property(ServerProperties.FEATURE_AUTO_DISCOVERY_DISABLE, true);
    }
}