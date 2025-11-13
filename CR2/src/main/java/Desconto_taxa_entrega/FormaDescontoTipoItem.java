/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Desconto_taxa_entrega;
import desconto.Item;
import desconto.Pedido;
import java.util.Map;
import java.util.HashMap;


/**
 *
 * @author André
 */
public class FormaDescontoTipoItem implements IFormaDescontoTaxaEntrega {
    
    private Map<String,Double> descontoPorTipoItem;
        
    
    public FormaDescontoTipoItem(){
        this.descontoPorTipoItem = new HashMap<>();
        this.descontoPorTipoItem.put("alimentação", 5.00);
        this.descontoPorTipoItem.put("educação", 2.00);
        this.descontoPorTipoItem.put("lazer", 1.50);}
    
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido){
            
        for(Item item : pedido.getItens()){
            String tipoItem = item.getTipo().toLowerCase();
            if(descontoPorTipoItem.containsKey(tipoItem)){
                double valorDesconto = descontoPorTipoItem.get(tipoItem);
                return new CupomDescontoEntrega("Cupom_" + tipoItem , valorDesconto);
            }
        }
        return null;
    }
    @Override  
    public boolean seAplica(Pedido pedido){
        for(Item item : pedido.getItens()){
            String tipoItem = item.getTipo().toLowerCase();
            
        return (descontoPorTipoItem.containsKey(tipoItem)); 
        }
        return false;
    }
}
