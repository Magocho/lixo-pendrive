package grupo.jsf.ctl;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import grupo.jsf.modelPPPP.Produto;

@Named
@RequestScoped
public class ctlProduto {
    
    private Produto teste_produto = new Produto();

    public Produto getTeste_produto() {
      return teste_produto;
    }
}
