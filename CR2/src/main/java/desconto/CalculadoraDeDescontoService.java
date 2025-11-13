package desconto;

public class CalculadoraDeDescontoService{
    private IFormaDeDesconto estrategiaDeDesconto; 
    // escolho qual forma de desconto eu quero
   
    public CalculadoraDeDescontoService(IFormaDeDesconto desconto){ 
        this.estrategiaDeDesconto = desconto;
    }
    
    public void tentarAplicar(String codigoDesconto, Pedido pedido){
        if(estrategiaDeDesconto.seAplica(codigoDesconto, pedido))
            estrategiaDeDesconto.aplicarDesconto(codigoDesconto, pedido);
    //boolean codigoExiste = false;
    // vendo se o cupom existe
        //for(IDescontoRepository repositorio: repositorios){
           // IFormaDeDesconto codigo = estrategiaDeDesconto.buscarDesconto(codigoDesconto);

//            if (codigo != null) {
//                codigoExiste = true;
//                if (codigo.seAplica(pedido)) {
//                    pedido.aplicarDesconto(codigo); 
//                    return true;
//
//                } else {
//                    System.out.println("Log Auditoria: Cupom '" + codigoDesconto + "' não aplicável (expirado ou percentual menor)."); 
//                }
//            }
//        
//        if(!codigoExiste){
//            System.out.println("Log Auditoria: Cupom '" + codigoDesconto + "' não existe em nenhum repositório.");
//            return false;
//        }
//        return false;

        
    }
    
    public void setEstrategia(IFormaDeDesconto estrategia){
        this.estrategiaDeDesconto = estrategia;
    }
}

