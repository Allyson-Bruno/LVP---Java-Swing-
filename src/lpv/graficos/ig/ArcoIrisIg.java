package lpv.graficos.ig;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class ArcoIrisIg extends JFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ArcoIrisIg frame = new ArcoIrisIg();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ArcoIrisIg() {
		getContentPane().setBackground(new Color(255, 255, 255));
		setTitle("Arco-Íris");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//Repare: 450 largura e 300 altura.
		setBounds(100, 100, 450, 300);
		
		ContextoGrafico contextoGrafico = new ContextoGrafico();
		
		contextoGrafico.setBackground(Color.WHITE);
		
		//Não esquecer de adicionar e instanciar o componente.
		getContentPane().add(contextoGrafico);
		
		
	}//Fim do construtor principal (Janela)

	//Classes internas obviamente se criam fora do construtor.
	/*
	 * Ao criar uma classe que herda de JPanel.
	 * Torna-se possível modificar o seu comportamento de pintura. 
	 * Por meio da sobrescrita do método paintComponent().
	 */
	
	private class ContextoGrafico extends JPanel {
		
		private static final long serialVersionUID = 1L;

		@Override
		protected void paintComponent(Graphics g) {
			
			super.paintComponent(g);

			/*
			 * Estrutura do método principal:
			 * g.fillArc(x, y, width, height, startAngle, arcAngle);
			 * 
			 * Os últimos dois parâmetros indicam a parte do círculo que será colorida.
			 * 
			 */
			

			//Inicialmente irá ter um diamentro de 400. (25 para cada borda dos 450)
			//Para centralizar: deixar a mesma distância nas duas laterais.
			int diametro = 400;

			//Definindo a espessura de cada faixa do arco-íris (valor aproximado do desenho)
			int espessura = 22;
			
			//Para calcular a posição de x. (com base na largura)
			int x = (getWidth() - diametro) / 2;
			int y = 20;
			
			Color[] cores = {
					
				Color.RED,
				Color.ORANGE,
				Color.YELLOW,
				Color.GREEN,
				Color.BLUE,
				new Color(75, 0, 130), //índigo.
				new Color(128, 0, 128), //Violeta.
				Color.WHITE
			};
			
			
			for (int i = 0; i < cores.length; i++) {
				
				g.setColor(cores[i]);

				g.fillArc(x, y, diametro, diametro, 0, 180);
				
				x += espessura;
				y += espessura;
				
				diametro -= 2 * espessura;
				
			}
		
		}//Alterações no Jpanel.

		
	}//Construtor da classe gráfica.
	
	
}//class ArcoIrisIg.
