package desconto;

import java.util.Optional;

public interface IDescontoModel {
    public Optional<String> getCodigo();
    public double getPercentual();
    public void setCodigo(String codigo);
    public void setPercentual(double percentual);
}