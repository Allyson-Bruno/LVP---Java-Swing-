package lpv.estoques;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import lpv.controlestoque.ControleEstoque;
import lpv.controlestoque.Produto;

public class Limpeza extends ControleEstoque {
	
	//Dessa forma cada classe da herança implementa seus métodos de forma única.
	//Através de sua própria lista.
	private List<Produto> limpezaList = new ArrayList<>();
	
	//Tendo instanciado o produto, inicializa a lista.
	public Limpeza() {
		limpezaList = new ArrayList<>();
	}

	@Override
	public void inserir(Produto produto) {
		limpezaList.add(produto);
	}

	@Override
	public Optional<Produto> obter(String nome) {
		
		for (Produto produto : limpezaList) {
			
			if (nome.equalsIgnoreCase(produto.getNome())) {
			
				//Não preciso criar um optional, só dessa maneira funciona?
				return Optional.of(produto);
			}
		}
		
		return Optional.empty();
	}

	@Override
	public int tamanho() {
		return limpezaList.size();
	}

	@Override
	public Produto[] estoque() {

		Produto[] produtosLimpeza = new Produto[tamanho()];
		
		if (produtosLimpeza.length > 0) {
			
			for (int i = 0; i < tamanho(); i++) {
				
				produtosLimpeza[i] = limpezaList.get(i);
			}
		
			return produtosLimpeza;
		} 	
			
		return null;
	}

}//class Limpeza.
