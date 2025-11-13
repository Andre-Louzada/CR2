/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Desconto_taxa_entrega;

import desconto.Pedido;
import java.util.HashMap;
import java.util.Map;

public class FormaDescontoTaxaPorTipoCliente implements IFormaDescontoTaxaEntrega {
    private final Map<String, Double> descontoPorTipoCliente;

    public FormaDescontoTaxaPorTipoCliente() {
        this.descontoPorTipoCliente = new HashMap<>();
        this.descontoPorTipoCliente.put("ouro", 3.00);
        this.descontoPorTipoCliente.put("prata", 2.00);
        this.descontoPorTipoCliente.put("bronze", 1.00);
    }

    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        String tipoCliente = pedido.getCliente().getTipo().toLowerCase();
        if (descontoPorTipoCliente.containsKey(tipoCliente)) {
            double valorDesconto = descontoPorTipoCliente.get(tipoCliente);
            return new CupomDescontoEntrega("Nivel_" + tipoCliente, valorDesconto);
        }
        return null;
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        String tipoCliente = pedido.getCliente().getTipo().toLowerCase();
        return descontoPorTipoCliente.containsKey(tipoCliente);
    }
}