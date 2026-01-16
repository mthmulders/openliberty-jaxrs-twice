package example;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationPath("/")
public class ExampleApplication extends Application {
    private static final Logger log = LoggerFactory.getLogger(ExampleApplication.class);

    public ExampleApplication() {
        log.info("ExampleApplication starting up; instance={}", this.hashCode(), new Exception());
    }
}
