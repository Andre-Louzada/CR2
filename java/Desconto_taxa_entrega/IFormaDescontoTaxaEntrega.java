/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Desconto_taxa_entrega;

import desconto.Pedido;

/**
 *
 * @author André
 */
public interface IFormaDescontoTaxaEntrega { // abstracao dos tipos de desconto 
    public CupomDescontoEntrega calcularDesconto(Pedido pedido);
    public boolean seAplica(Pedido pedido);
}
