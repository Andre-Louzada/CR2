/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package desconto;

public interface IFormaDeDesconto {
    public boolean seAplica(String codigo, Pedido pedido);
    public void aplicarDesconto(String codigo, Pedido pedido);
}
