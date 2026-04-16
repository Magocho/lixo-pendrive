package grupo.jsf.modelPPPP;

import grupo.jsf.modelPPPP.Produto;

public class Perecivel extends Produto{
  private String data_validade;
  private String cidade_origem;

  public Perecivel(){
  }

  public Perecivel(String p1, String p2, int hp1, String hp2, double hp3){
    super(hp1, hp2, hp3);
    this.data_validade = p1;
    this.cidade_origem = p2;
  }

  public String getData_validade(){
    return this.data_validade;
  }

  public String getCidade_origem(){
    return this.cidade_origem;
  }

  public void setData_validade(String entrada){
    this.data_validade = entrada;
  }

  public void setCidade_origem(String entrada){
    this.cidade_origem = entrada;
  }
}
