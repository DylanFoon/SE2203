package SE2203.Exercise5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;

@SpringBootApplication
@StyleSheet("styles.css")
public class Exercise5Application implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(Exercise5Application.class, args);
    }
}
