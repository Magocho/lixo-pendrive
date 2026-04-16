package grupo.jsf.modelFCDV;

public enum FaseCicloDeVida {
    RESTORE_VIEW("1. Restore View", "A Component Tree é restaurada na memória.", "pos-fase-1"),
    APPLY_REQUEST_VALUES("2. Apply Request Values", "Valores do HTTP injetados nos UIComponents locais.", "pos-fase-2"),
    PROCESS_VALIDATIONS("3. Process Validations", "Conversores e validadores são acionados.", "pos-fase-3"),
    UPDATE_MODEL_VALUES("4. Update Model Values", "Valores transferidos para os Backing Beans.", "pos-fase-4"),
    INVOKE_APPLICATION("5. Invoke Application", "A lógica de controle (métodos action) é executada.", "pos-fase-5"),
    RENDER_RESPONSE("6. Render Response", "O HTML é gerado e empacotado na resposta HTTP.", "pos-fase-6");

    private final String titulo;
    private final String descricao;
    private final String cssPosition;

    FaseCicloDeVida(String titulo, String descricao, String cssPosition) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.cssPosition = cssPosition;
    }

    public String getTitulo() { 
      return titulo; 
    }

    public String getDescricao() { 
      return descricao; 
    }

    public String getCssPosition() { 
      return cssPosition; 
    }
}
