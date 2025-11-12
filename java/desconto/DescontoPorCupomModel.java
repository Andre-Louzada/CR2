package desconto;
import java.time.LocalDateTime;

public  class DescontoPorCupomModel implements IDescontoModel{
    
    private String codigoCupom;
    private double percentual;
    private LocalDateTime validade, abertura;
    
    public DescontoPorCupomModel(String codigoCupom, double percentual, LocalDateTime abertura, LocalDateTime validade){
        this.codigoCupom = codigoCupom;
        this.percentual = percentual;
        this.abertura = abertura;
        this.validade = validade;
    }
    
    public void setCodigoCupom(String codigoCupom){
        this.codigoCupom = codigoCupom;
    }

    public void setValidade(LocalDateTime validade) {
        this.validade = validade;
    }

    public void setAbertura(LocalDateTime abertura) {
        this.abertura = abertura;
    }
    @Override
    public double getPercentual() {
        return this.percentual;
    }
    @Override
    public String getCodigo() {
        if(this.codigoCupom == null) return "Sem Cupom";
        return this.codigoCupom;
    }

    public void setPercentualDesconto(double novoPercentual) {
        this.percentual = novoPercentual;
    }

    public void setIntervalo(LocalDateTime novaAbertura, LocalDateTime novaValidade) {
        this.abertura = novaAbertura;
        this.validade = novaValidade;
    }

    public String getCodigoCupom() {
        return codigoCupom;
    }

    public LocalDateTime getValidade() {
        return validade;
    }

    public LocalDateTime getAbertura() {
        return abertura;
    }
}

