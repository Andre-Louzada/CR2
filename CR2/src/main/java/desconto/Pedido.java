package desconto;
import Desconto_taxa_entrega.CupomDescontoEntrega;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

public class Pedido {
    private double taxaEntrega = 10.00;
    private LocalDate data; 
    private Cliente cliente;
    private List<Item> itens;
    private double valorProdutos;
    private double valorTotalPedido = valorProdutos + taxaEntrega;
    
    private List<CupomDescontoEntrega> descontosEntrega;
    private double descontoNaEntrega;
    
    private IDescontoModel cupom;
    private boolean temCupomAplicado;
    private double valorDoDesconto;

    public Pedido(Cliente cliente){
        this.data = LocalDate.now();
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.descontosEntrega = new ArrayList<>();
        this.descontoNaEntrega = 0.00;
        this.valorProdutos = calcularValorProdutos();
        
        this.temCupomAplicado = false;
        this.valorDoDesconto = 0.0;
    }
    
    public void adicionarItem(Item item){
        this.itens.add(item);
    }
    
    private double calcularValorProdutos(){
       for(Item item : this.itens)
            valorProdutos += item.getValorTotal();
       return valorProdutos;
    }
    
    public double getValorProdutos(){
        double total = 0.0;
        for(Item item : this.itens)
             total += item.getValorTotal();
        this.valorProdutos = total;
        return valorProdutos; 
    }
    public Cliente getCliente(){
        return cliente;
    }
    public List<Item> getItens(){
        return itens;
    }
    public double getTaxaEntrega(){
        return taxaEntrega;
    }
    public void aplicarDescontoTaxaEntrega(CupomDescontoEntrega cupom){
        this.descontosEntrega.add(cupom);
        double valorDesconto = cupom.getValorDesconto();
        this.descontoNaEntrega += valorDesconto;
        
        if(this.taxaEntrega > valorDesconto) this.taxaEntrega -= valorDesconto;
           
        else{
            this.taxaEntrega = 0;
            this.descontoNaEntrega = 10;
        }
    }
    public double getDescontoConcedidoNaEntrega(){
            return descontoNaEntrega;
    }
    public List<CupomDescontoEntrega> getCupomDescontoEntrega(){
       return descontosEntrega;
    }
   @Override
    public String toString(){   
        double valorFinal = getValorProdutos() - valorDoDesconto + taxaEntrega;
        try{
            return "\t\t\n--->Pedido: \n" +
                "Data: " + data + "\n" +
                "Cliente: " + cliente.getNome() + "\n" + 
                "Valor Itens: R$" + getValorProdutos() + "\n" + 
                "Taxa Entrega: R$" + taxaEntrega + "\n" +
                "--- Descontos --- \n" +
                "Desconto Entrega: R$" + descontoNaEntrega + "\n" +
                "Cupom Produto: " + getInfoCupomCodigo() + " (" + getPercentualDescontoAplicado() * 100 + "%) \n" +
                "Desconto Produto: R$" + valorDoDesconto + "\n" +
                "--- Total --- \n" +
                "VALOR FINAL: R$" + valorFinal + "\n";
        }catch(Exception ex){
           return ex.getMessage();
       }
    }

    public double getPercentualDescontoAplicado(){
        if (this.cupom != null) {
            return cupom.getPercentual();
        }
        return 0.0;
    }
    
    public boolean getTemCupomAplicado(){
        return this.temCupomAplicado;
    }

    public void aplicarDesconto(IDescontoModel cupomAplicado) {
      this.valorDoDesconto = getValorProdutos() * cupomAplicado.getPercentual();
      this.temCupomAplicado = true;
    
      this.cupom = cupomAplicado;
    }
    
    private String getInfoCupomCodigo() {
        if (this.cupom == null) {
            return "Sem Cupom"; 
        }
        //como cupom é um Optional, posso fazer dessa maneira
        return this.cupom.getCodigo().orElse("N/A");
    }
    
}