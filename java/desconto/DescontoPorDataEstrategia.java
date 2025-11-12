package desconto;
import java.time.LocalDate;

/**
 *
 * @author André
 */
public class DescontoPorDataEstrategia implements IFormaDeDesconto {
    DescontoPorDataRepository repositorio; 
    public DescontoPorDataEstrategia(DescontoPorDataRepository repositorio){
        this.repositorio = repositorio;
    }
    @Override
    public boolean seAplica(String codigo, Pedido pedido){
        LocalDate agora = LocalDate.now();
        DescontoPorDataModel model = repositorio.buscarDesconto(codigo);
        if(agora.isAfter(model.getAbertura()) && agora.isBefore(model.getFechamento())){
            if(pedido.getTemCupomAplicado())
                return (model.getPercentual() > pedido.getPercentualDescontoAplicado());
            else return true;
        }
        else return false;
    }
    @Override
    public void aplicarDesconto(String codigo, Pedido pedido) {
        LocalDate agora = LocalDate.now();
        DescontoPorDataModel model = repositorio.buscarDesconto(codigo);
        if(model != null){
            if(agora.isAfter(model.getAbertura()) && agora.isBefore(model.getFechamento())){
               pedido.aplicarDesconto(model);
            } else System.out.println("Log Auditoria: Cupom '" + model.getCodigo() + "' não aplicável (expirado ou percentual menor)."); 
        }else System.out.println("Log Auditoria: Cupom '" + codigo + "' não existe.");
    }
    
}
