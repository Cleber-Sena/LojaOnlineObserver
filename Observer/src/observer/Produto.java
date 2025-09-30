package observer;

import java.util.ArrayList;
import java.util.List;

// Produto.java
public class Produto implements Subject {
    private String nome;
    private double preco;
    private int estoque;
    private List<Observer> observers;

    // construtor
    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.observers = new ArrayList<>();
    }

    // implementação dos métodos do Subject
    @Override
    public void adicionarObserver(Observer observer) {
        observers.add(observer);
        System.out.println("Novo observador adicionado.");
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers(String mensagem) {
        for (Observer observer : observers) {
            observer.atualizar(mensagem);
        }
    }

    // metodos específicos para alterar o preço e o estoque
    public void setPreco(double preco) {
        this.preco = preco;
        notificarObservers("O preço do produto " + nome + " foi alterado para R$ " + preco);
    }

    public void adicionarEstoque(int quantidade) {
        this.estoque += quantidade;
        notificarObservers("Novo estoque do produto " + nome + " disponível: " + estoque + " unidades.");
    }
}

