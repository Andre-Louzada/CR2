/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Desconto_taxa_entrega;

import desconto.Pedido;

/**
 *
 * @author André
 */
public class FormaDescontoValorPedido implements IFormaDescontoTaxaEntrega {
    private double limiteValorPedido = 200;
    private final static double VALOR_DESCONTO = 5.0;
    
    public FormaDescontoValorPedido(){
        
    }
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido){
        if (seAplica(pedido)){
            return new CupomDescontoEntrega("Desconto_por_valor",VALOR_DESCONTO); 
        }
        return null;
    }
    @Override
    public boolean seAplica(Pedido pedido){
        return (pedido.getValorProdutos()>= limiteValorPedido) ;
    }
}
