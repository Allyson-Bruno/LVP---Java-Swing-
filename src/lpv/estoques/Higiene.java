package lpv.estoques;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import lpv.controlestoque.ControleEstoque;
import lpv.controlestoque.Produto;

public class Higiene extends ControleEstoque {

	//Dessa forma cada classe da herança implementa seus métodos de forma única.
	//Através de sua própria lista.
	private List<Produto> higieneList = new ArrayList<>();
	
	//Tendo instanciado o produto, inicializa a lista.
	public Higiene() {
		higieneList = new ArrayList<>();
	}

	@Override
	public void inserir(Produto produto) {
		higieneList.add(produto);
	}

	@Override
	public Optional<Produto> obter(String nome) {
		
		for (Produto produto : higieneList) {
			
			if (nome.equalsIgnoreCase(produto.getNome())) {
			
				//Não preciso criar um optional, só dessa maneira funciona?
				return Optional.of(produto);
			}
		}
		
		return Optional.empty();
	}

	@Override
	public int tamanho() {
		return higieneList.size();
	}

	@Override
	public Produto[] estoque() {

		Produto[] produtosHigiene = new Produto[tamanho()];
		
		if (produtosHigiene.length > 0) {
			
			for (int i = 0; i < tamanho(); i++) {
				
				produtosHigiene[i] = higieneList.get(i);
			}
		
			return produtosHigiene;
		} 	
			
		return null;
	}

}//class Higiene.
