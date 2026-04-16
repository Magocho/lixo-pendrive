package grupo.jsf.modelPPPP;

import grupo.jsf.modelPPPP.Produto;

public class Permanente extends Produto{
  private double perc_desvalorizacao;
  private boolean escritorio;

  public Permanente(){
  }

  public Permanente(double p1, boolean p2, int hp1, String hp2, double hp3){
    super(hp1, hp2, hp3);
    this.perc_desvalorizacao = p1;
    this.escritorio = p2;
  }

  public double getPerc_desvalorizacao(){
    return this.perc_desvalorizacao;
  }

  public boolean getEscritorio(){
    return this.escritorio;
  }

  public void setPerc_desvalorizacao(double entrada){
    this.perc_desvalorizacao = entrada;
  }

  public void setEscritorio(boolean entrada){
    this.escritorio = entrada;
  }
}
