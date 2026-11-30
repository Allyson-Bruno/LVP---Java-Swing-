package lpv.estoques;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import lpv.controlestoque.ControleEstoque;
import lpv.controlestoque.Produto;

public class Alimenticio extends ControleEstoque {
	
	//Dessa forma cada classe da herança implementa seus métodos de forma única.
	//Através de sua própria lista.
	private List<Produto> alimenticioList = new ArrayList<>();
	
	//Tendo instanciado o produto, inicializa a lista.
	public Alimenticio() {
		alimenticioList = new ArrayList<>();
	}

	@Override
	public void inserir(Produto produto) {
		alimenticioList.add(produto);
	}

	@Override
	public Optional<Produto> obter(String nome) {
		
		for (Produto produto : alimenticioList) {
			
			if (nome.equalsIgnoreCase(produto.getNome())) {
			
				//Não preciso criar um optional, só dessa maneira funciona?
				return Optional.of(produto);
			}
		}
		
		return Optional.empty();
	}

	@Override
	public int tamanho() {
		return alimenticioList.size();
	}

	@Override
	public Produto[] estoque() {

		Produto[] produtosAlimenticios = new Produto[tamanho()];
		
		if (produtosAlimenticios.length > 0) {
			
			for (int i = 0; i < tamanho(); i++) {
				
				produtosAlimenticios[i] = alimenticioList.get(i);
			}
		
			return produtosAlimenticios;
		} 	
			
		return null;
	}
	
	
}//class Alimenticio.
