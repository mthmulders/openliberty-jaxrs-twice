package example;

import jakarta.enterprise.context.ApplicationScoped;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class ExampleService {
    private static final Logger log = LoggerFactory.getLogger(ExampleService.class);

    public ExampleService() {
        log.debug("Example Service instantiating; instance={}", this.hashCode());
    }

    public String whatever() {
        log.debug("Example Service executing whatever(); instance={}", this.hashCode());
        return "Whatever";
    }
}
