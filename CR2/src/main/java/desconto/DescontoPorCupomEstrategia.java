package desconto;

import java.time.LocalDateTime;
import java.util.Optional;

public class DescontoPorCupomEstrategia implements IFormaDeDesconto {
    DescontoPorCupomRepository repositorio; 
    
    public DescontoPorCupomEstrategia(DescontoPorCupomRepository repositorio){
        this.repositorio = repositorio;
    }
    
    @Override
    public boolean seAplica(String codigo, Pedido pedido){
        LocalDateTime agora = LocalDateTime.now();
        Optional<DescontoPorCupomModel> optModel = repositorio.buscarDesconto(codigo);
        if(optModel.isPresent()){
            DescontoPorCupomModel model = optModel.get();
            if(agora.isAfter(model.getAbertura()) && agora.isBefore(model.getValidade())){
                if(pedido.getTemCupomAplicado())
                    return (model.getPercentual()> pedido.getPercentualDescontoAplicado());
                else return true;
            }
            else return false;
        }
        else return false;
    }
    @Override
    public void aplicarDesconto(String codigo, Pedido pedido) {
        LocalDateTime agora = LocalDateTime.now();
        Optional<DescontoPorCupomModel> optModel = repositorio.buscarDesconto(codigo);
        if(optModel.isPresent()){
            DescontoPorCupomModel model = optModel.get();
            if(agora.isAfter(model.getAbertura()) && agora.isBefore(model.getValidade())){
                if(pedido.getPercentualDescontoAplicado() < model.getPercentual()){
                    pedido.aplicarDesconto(model); // fere a blackbox ? estou aplicado desconto em um pedido fora do pedido
                } else {System.out.println("Log Auditoria: Cupom '" + codigo + "' tem percentual menor que o aplicado.");}
            } else {System.out.println("Log Auditoria: Cupom '" + codigo + "' não está no intervalo de validade.");}
        } else System.out.println("Log Auditoria: Cupom '" + codigo + "' não existe.");
    }
}
