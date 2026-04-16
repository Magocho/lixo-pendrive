package grupo.jsf.modelPPPP;

public class Produto{
  private int codigo;
  private String descricao;
  private double valor_unit;

  public Produto(){
  }

  public Produto(int p1, String p2, double p3){
    this.codigo = p1;
    this.descricao = p2;
    this.valor_unit = p3;
  }

  public int getCodigo(){
    return this.codigo;
  }

  public String getDescricao(){
    return this.descricao;
  }

  public double getValor_unit(){
    return this.valor_unit;
  }

  public void setCodigo(int entrada){
    this.codigo = entrada;
  }

  public void setDescricao(String entrada){
    this.descricao = entrada;
  }

  public void setValor_unit(double entrada){
    this.valor_unit = entrada;
  }
}

