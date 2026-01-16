package example;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/hello")
public class ExampleEndpoint {
    private static final Logger log = LoggerFactory.getLogger(ExampleEndpoint.class);

    private final ExampleService service;

    @Inject
    public ExampleEndpoint(final ExampleService service) {
        log.debug("Example Endpoint instantiating; instance={}", this.hashCode());
        this.service = service;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response hello() {
        log.debug("Example Endpoint executing hello(); instance={}", this.hashCode());
        var whatever = service.whatever();
        var message = new HelloMessage("Hello, %s!".formatted(whatever));
        return Response.ok(message).build();
    }

    public record HelloMessage(String message) { }
}
