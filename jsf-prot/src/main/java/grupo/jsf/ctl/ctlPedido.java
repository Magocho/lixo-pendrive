package grupo.jsf.ctl;

import java.io.Serializable;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import grupo.jsf.modelPPPP.Pedido;
import grupo.jsf.modelPPPP.Produto;
import grupo.jsf.modelPPPP.Perecivel;
import grupo.jsf.modelPPPP.Permanente;

@Named
@ViewScoped
public class ctlPedido implements Serializable {
    
    private Pedido pedido = new Pedido();
    private Perecivel perecivel = new Perecivel();
    private Permanente permanente = new Permanente();

    public Pedido getPedido() {
      return pedido;
    }

    public Perecivel getPerecivel() {
      return perecivel;
    }

    public Permanente getPermanente() {
      return permanente;
    }

    // Registro do anterior tmp

    private Pedido ultimoPedido;
    private String tipoProduto;
    private String tipoAntigoProduto;
    private boolean imprimirResumo;
    
    public boolean isImprimirResumo() {
      return imprimirResumo;
    }

    public void setImprimirResumo(boolean imprimirResumo) {
      this.imprimirResumo = imprimirResumo;
    }

   
    public Pedido getUltimoPedido() {
      return ultimoPedido;
    }

    public String getTipoProduto() {
      return tipoProduto;
    }

    public void setTipoProduto(String tipoProduto) {
      this.tipoProduto = tipoProduto;
    }    

    public String getTipoAntigoProduto() {
      return tipoAntigoProduto;
    }

    public void setTipoAntigoProduto(String tipoAntigoProduto) {
      this.tipoAntigoProduto = tipoAntigoProduto;
    }

    public void finalizar() {
      if ("perecivel".equals(this.tipoProduto)) {
        this.pedido.setItem(perecivel);
        this.setTipoAntigoProduto("perecivel");
      } else if ("permanente".equals(this.tipoProduto)) {
        this.pedido.setItem(permanente);
        this.setTipoAntigoProduto("permanente");
      }
        
      if (this.pedido.getItem() == null) {
        this.imprimirResumo = false;
        return;
      }

      this.ultimoPedido = pedido;
      this.imprimirResumo = true;

      this.pedido = new Pedido();
      this.perecivel = new Perecivel();
      this.permanente = new Permanente();
      this.tipoProduto = null;
  }
}
