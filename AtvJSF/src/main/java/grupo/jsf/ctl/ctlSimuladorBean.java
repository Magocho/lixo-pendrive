package grupo.jsf.ctl;

import java.io.Serializable;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import grupo.jsf.modelFCDV.FaseCicloDeVida;

@Named
@ViewScoped
public class ctlSimuladorBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private FaseCicloDeVida faseAtual = FaseCicloDeVida.RESTORE_VIEW;
    private int indiceFase = 0;
    
    private String dadoInputNavegador = "Abacaxi";
    private String submittedValue = null;
    private String localValue = null;
    private String dadoBackingBean = null;
    private boolean erroValidacao = false;

    public void avancarFase() {
        // Interceptação de falha na validação (Fase 3 pula para Fase 6)
        if (erroValidacao && faseAtual == FaseCicloDeVida.PROCESS_VALIDATIONS) {
            this.faseAtual = FaseCicloDeVida.RENDER_RESPONSE;
            this.indiceFase = 5;
            return;
        }

        // Progressão sequencial do ciclo de vida
        if (indiceFase < FaseCicloDeVida.values().length - 1) {
            indiceFase++;
            this.faseAtual = FaseCicloDeVida.values()[indiceFase];
            processarRegrasSimulacao(this.faseAtual);
        }
    }

    public void reiniciar() {
        this.indiceFase = 0;
        this.faseAtual = FaseCicloDeVida.RESTORE_VIEW;
        this.submittedValue = null;
        this.localValue = null;
        this.dadoBackingBean = null;
        this.erroValidacao = false;
    }

    private void processarRegrasSimulacao(FaseCicloDeVida fase) {
        if (fase == FaseCicloDeVida.APPLY_REQUEST_VALUES) {
            this.submittedValue = this.dadoInputNavegador;
            this.localValue = null;
        } else if (fase == FaseCicloDeVida.PROCESS_VALIDATIONS){
            if (!erroValidacao){
                this.localValue = this.submittedValue;
                this.submittedValue = null;
            }
        } else if (fase == FaseCicloDeVida.UPDATE_MODEL_VALUES) {
            this.dadoBackingBean = this.localValue;
        }
    }

    // Acessores (Getters/Setters) exigidos pela Expression Language (EL)
    public FaseCicloDeVida getFaseAtual() { return faseAtual; }
    public int getIndiceFase() { return indiceFase; }
    public String getDadoInputNavegador() { return dadoInputNavegador; }
    public void setDadoInputNavegador(String dadoInputNavegador) { this.dadoInputNavegador = dadoInputNavegador; }
    public String getLocalValue() { return this.localValue; }
    public void setLocalValue(String localValue) { this.localValue = localValue;}
    public String getSubmittedValue() { return this.submittedValue;}
    public void setSubmittedValue(String submittedValue) { this.submittedValue = submittedValue; }
    public String getDadoBackingBean() { return dadoBackingBean; }
    public boolean isErroValidacao() { return erroValidacao; }
    public void setErroValidacao(boolean erroValidacao) { this.erroValidacao = erroValidacao; }
}
