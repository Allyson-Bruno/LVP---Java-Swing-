package lpv.controlestoque;

/**
 * Ideia:
 * 
 * A classe estoque será uma classe abstrata implementa a interface.
 * 
 * E as três sub-classes de estoque recebem de herança.
 * 
 * Cada uma implementando para si os métodos de acordo com seu estoque.
 * 
 * 
 */
public abstract class ControleEstoque implements Estoque {
	
	//Os atributos de instância serão referentes as sub-classes estoque que herdam dessa.
	
	//a) Cria três estqoques de acordo com o tipo do produto.
	
	
	//b) Cadastra nome, quantidade, preço e o tipo do estoque escolhido pelo usuário.
	public void cadastroProduto() {
		
		EstoqueIg cadastroIg = new EstoqueIg();
		
		cadastroIg.setVisible(true);
		
		
	}
	
	public void menuOperacoes() {
		cadastroProduto();
	}
	
	public static void main(String[] args) {
		//Chama o método menuOperações.
	}
	
	
}//class ControleEstoque.
