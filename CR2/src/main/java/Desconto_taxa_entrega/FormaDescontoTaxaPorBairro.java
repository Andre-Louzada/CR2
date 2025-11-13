package Desconto_taxa_entrega;

import desconto.Pedido;
import java.util.Map;
import java.util.HashMap;



public class FormaDescontoTaxaPorBairro implements IFormaDescontoTaxaEntrega {
    private Map <String, Double> bairrosComDesconto;
    
    public FormaDescontoTaxaPorBairro(){       
        this.bairrosComDesconto = new HashMap<>();
        this.bairrosComDesconto.put("Centro", 2.00);
        this.bairrosComDesconto.put("Bela Vista", 3.00);
        this.bairrosComDesconto.put("Cidade Maravilhosa", 1.50);
    }   
        //faz a mesma coisa que o Map acima
//        if (bairroCliente.equals("centro")) {;
//            return new CupomDescontoEntrega("Morador_C", 2.00);
//        } else if (bairroCliente.equals("bela vista")) {
//            return new CupomDescontoEntrega("Morador_BV", 3.00);
//        } else if (bairroCliente.equals("cidade maravilhosa")) {
//            return new CupomDescontoEntrega("Morador_CD", 1.50);
//        }

    
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido){
        String bairro = pedido.getCliente().getBairro();
        double valorDoDesconto = bairrosComDesconto.get(bairro);
        
        CupomDescontoEntrega cupomDescontoTaxaEntrega = null;
        
        
        if(valorDoDesconto > 0){
            cupomDescontoTaxaEntrega = new CupomDescontoEntrega("Desconto por Bairro - " + bairro, valorDoDesconto); 
        }
        return cupomDescontoTaxaEntrega;
    }
    

    @Override
    public boolean seAplica(Pedido pedido) {
        //return bairroCliente.equals("Centro") || bairroCliente.equals("Bela Vista") || bairroCliente.equals("Cidade Maravilhosa");
        return bairrosComDesconto.containsKey(pedido.getCliente().getBairro());
    }
}




