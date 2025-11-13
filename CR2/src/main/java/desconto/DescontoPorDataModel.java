package desconto;
import java.time.LocalDate;
import java.util.Optional;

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
        return this.abertura;
    }

    public void setAbertura(LocalDate abertura) {
        this.abertura = abertura;
    }

    public LocalDate getFechamento(){
        return this.fechamento;
    }

    public void setFechamento(LocalDate fechamento) {
        this.fechamento = fechamento;
    }
    @Override
    public double getPercentual() {
        return percentual;
    }
    @Override
    public void setPercentual(double percentual) {
        this.percentual = percentual;
    }
    @Override
    public Optional<String> getCodigo(){
        if(this.codigo == null) return Optional.empty();
        else return Optional.of(codigo);
    }
    @Override
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
}
