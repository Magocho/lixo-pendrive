package grupo.jsf.modelPPPP;

import grupo.jsf.modelPPPP.Produto;
import grupo.jsf.modelPPPP.Perecivel;
import grupo.jsf.modelPPPP.Permanente;

public class Pedido{
  private int codigo;
  private String data_pedido;
  private int quantidade;
  private Produto item;

  public Pedido(){
  }

  public Pedido(int p1, String p2, int p3, Produto p4){
    this.codigo = p1;
    this.data_pedido = p2;
    this.quantidade = p3;
    this.item = p4;
  }

  public int getCodigo(){
    return this.codigo;
  }

  public String getData_pedido(){
    return this.data_pedido;
  }

  public int getQuantidade(){
    return this.quantidade;
  }

  public Produto getItem(){
    return this.item;
  }

  public void setCodigo(int entrada){
    this.codigo = entrada;
  }

  public void setData_pedido(String entrada){
    this.data_pedido = entrada;
  }

  public void setQuantidade(int entrada){
    this.quantidade = entrada;
  }

  public void setItem(Produto entrada){
    this.item = entrada;
  }

  public double calcValorTotal(){
    if(this.item instanceof Permanente)
      return this.quantidade * this.item.getValor_unit() * (((Permanente) this.item).getPerc_desvalorizacao());
    else 
      return this.quantidade * this.item.getValor_unit();
  }
}

