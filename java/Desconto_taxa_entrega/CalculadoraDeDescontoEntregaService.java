
package Desconto_taxa_entrega;
import desconto.Pedido;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author André
 */

public class CalculadoraDeDescontoEntregaService {
    private final List<IFormaDescontoTaxaEntrega> metodosDeDesconto;

    public CalculadoraDeDescontoEntregaService(){
        this.metodosDeDesconto = new ArrayList<>();
        this.metodosDeDesconto.add(new FormaDescontoTaxaPorBairro());
        this.metodosDeDesconto.add(new FormaDescontoPorTipoCliente()); 
        this.metodosDeDesconto.add(new FormaDescontoTipoItem());
        this.metodosDeDesconto.add(new FormaDescontoValorPedido());
        
    }
    
    public CalculadoraDeDescontoEntregaService(List<IFormaDescontoTaxaEntrega> metodoDeDesconto) {
        this.metodosDeDesconto = metodoDeDesconto;
    }

    public List<CupomDescontoEntrega> calcularDescontos(Pedido pedido) {
        List<CupomDescontoEntrega> cuponsGerados = new ArrayList<>();
        for (IFormaDescontoTaxaEntrega metodo : this.metodosDeDesconto) {
            if (metodo.seAplica(pedido)){
                CupomDescontoEntrega cupom = metodo.calcularDesconto(pedido);
                if (cupom != null) {
                    cuponsGerados.add(cupom);
                }
            }
        }
        // CORRIGIR PARA RETORNAR A FORMA DE APLICAR O DESCONTO, E NAO A APLICACAO DO DESCONTO EM SI
        return cuponsGerados;
    }
}
