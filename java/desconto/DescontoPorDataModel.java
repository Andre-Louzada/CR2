package desconto;
import java.time.LocalDate;

public class DescontoPorDataModel implements IDescontoModel {
    private String codigo;
    private LocalDate abertura;
    private LocalDate fechamento;
    private double percentual;

    public DescontoPorDataModel(String codigo, LocalDate abertura, LocalDate fechamento, double percentual){
        this.codigo = codigo;
        this.abertura = abertura;
        this.fechamento = fechamento;
        this.percentual = percentual;
    }

    public LocalDate getAbertura() {
        return abertura;
    }

    public void setAbertura(LocalDate abertura) {
        this.abertura = abertura;
    }

    public LocalDate getFechamento() {
        return fechamento;
    }

    public void setFechamento(LocalDate fechamento) {
        this.fechamento = fechamento;
    }
    @Override
    public double getPercentual() {
        return percentual;
    }
    
    public void setPercentual(int percentual) {
        this.percentual = percentual;
    }
    @Override
    public String getCodigo(){
        return this.codigo;
    }
}
