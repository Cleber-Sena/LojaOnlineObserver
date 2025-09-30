package observer;

public class Main {
    public static void main(String[] args) {
        // criando o produto (Subject)
        Produto produto = new Produto("Celular", 1500.00, 10);

        // criando os clientes (Observers)
        Cliente cliente1 = new Cliente("Cleber");
        Cliente cliente2 = new Cliente("Margarida");
        Cliente cliente3 = new Cliente("Marcos");

        // adicionando os clientes como observadores do produto
        produto.adicionarObserver(cliente1);
        produto.adicionarObserver(cliente2);
        produto.adicionarObserver(cliente3);

        // alterando o preço do produto para todos observadores seremn notificados
        System.out.println("\nAlterando o preço do produto...");
        produto.setPreco(1400.00);  // notifica sobre o novo preço

        // alterando o estoque do produtotodos observadores serem notificados
        System.out.println("\nAlterando o estoque do produto...");
        produto.adicionarEstoque(15);  // notifica sobre o novo estoque
    }
}
