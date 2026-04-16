package grupo.jsf.ctl;

import java.io.Serializable;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import grupo.jsf.modelPPPP.Produto;
import grupo.jsf.modelPPPP.Permanente;

@Named
@ViewScoped
public class ctlPermanente implements Serializable {
    
    private Permanente teste_permanente = new Permanente();

    public Produto getTeste_permanente() {
      return teste_permanente;
    }
}
