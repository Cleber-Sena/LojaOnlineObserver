package observer;

//Cliente.java
public class Cliente implements Observer {
	private String nome;

	public Cliente(String nome) {
		this.nome = nome;
	}
	
	// implementação do método atualizar da interface Observer
	@Override
	public void atualizar(String mensagem) {
		System.out.println("Olá, " + nome + "! Você recebeu uma notificação: " + mensagem);
		}
	}

