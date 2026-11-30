package lpv.controlestoque;

/**
 * Classe que define as propriedades (atributos e métodos) de um produto.
 */
public class Produto {
	
	private String tipoEstoque;
	private String nome;
	private double quantidade;
	private double preco;
	
	public String getTipoEstoque() {
		return tipoEstoque;
	}
	
	public void setTipoEstoque(String tipoEstoque) {
		this.tipoEstoque = tipoEstoque;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public double getQuantidade() {
		return quantidade;
	}
	
	public void setQuantidade(double quantidade) {
		this.quantidade = quantidade;
	}
	
	public double getPreco() {
		return preco;
	}
	
	public void setPreco(double preco) {
		this.preco = preco;
	}

	@Override
	public String toString() {
		return String.format("%s | %s | %s | %s", tipoEstoque, nome,
				quantidade, preco);
	}
	
}//class Produto.
