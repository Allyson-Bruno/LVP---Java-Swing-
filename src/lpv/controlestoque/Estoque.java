package lpv.controlestoque;

import java.util.Optional;

/**
 * interface que possui os métodos abaixo para organizar o estoque de produtos
 *  usando uma lista (java.util.List) de objetos da classe Produto.
 */
public interface Estoque {
	
	/** Insere um produto no estoque. */
	void inserir(Produto produto);
	
	/** Obtém um produto do estoque de acordo com o seu nome. */
	Optional<Produto> obter(String nome);
	
	/** Obtém o tamanho (número atual de produtos) do estoque. */
	int tamanho();
	
	/** Obtém a relação de produtos do estoque. */
	Produto[] estoque();
	

}//interface Estoque.
