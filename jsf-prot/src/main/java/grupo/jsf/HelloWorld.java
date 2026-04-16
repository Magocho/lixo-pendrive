package grupo.jsf;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class HelloWorld {

    public String getMensagem() {
        return "Hello World! - do JSF";
    }
}
