package lpv.graficos.ig;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class IgForma2D extends JFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Construtor da inteface.
	 */
	public IgForma2D() {
		
		setResizable(false);
		setTitle("Formas 2D");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 763, 530);
		
		JPanel panelSul = new JPanel();
		getContentPane().add(panelSul, BorderLayout.SOUTH);
		panelSul.setLayout(new BorderLayout(0, 0));
		
		JPanel panelLabel = new JPanel();
		panelSul.add(panelLabel, BorderLayout.WEST);
		
		JLabel lblPixels = new JLabel("pixels");
		panelLabel.add(lblPixels);
		
		JPanel panelBotoes = new JPanel();
		panelSul.add(panelBotoes, BorderLayout.EAST);
		
		JButton btnCirculo = new JButton("Círculo");
		
		btnCirculo.setMnemonic(KeyEvent.VK_C);
		panelBotoes.add(btnCirculo);
		
		JButton btnParale = new JButton("Paralelogramo");
		btnParale.setMnemonic(KeyEvent.VK_P);
		panelBotoes.add(btnParale);
		
		JButton btnLosango = new JButton("Losango");
		btnLosango.setMnemonic(KeyEvent.VK_L);
		panelBotoes.add(btnLosango);
		
		FormaGeometrica panelFormas = new FormaGeometrica();

		panelFormas.setBackground(Color.WHITE);
		getContentPane().add(panelFormas, BorderLayout.CENTER);
		
		/*
		 * A) (v)
		 * 
		 * Movimentar o ponteiro do mouse sobre o painel central da janela (área de cor branco) as
		 * coordenadas em pixels do ponteiro do mouse devem ser exibidas no canto inferior esquerdo
		 * da janela, acrescido da palavra pixels
		 * 
		 */
		
		panelFormas.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				
				//Pegando as coordenadas. (Apenas para deixar mais claro)
				//Serão variáveis de instância, pois serão usadas em outro método.
				//Inicializadas com o centro da figura.
				int xMouse  = e.getX();
				int yMouse = e.getY();
				
				lblPixels.setText(String.format("%d , %d pixels", xMouse, yMouse));
			}
		});
		
		/*
		 * B)
		 * 
		 * Clicar no botão Círculo, Paralelogramo ou Losango deve ser desenhado, respectivamente, um
		 * círculo (red), paralelogramo (green) ou losango (blue) no painel central da janela.
		 * 
		 * Usar no mínimo 100 pixels nas dimensões de cada desenho. 
		 * Crie um método separado para realizar o desenho de cada forma geométrica.
		 * 
		 * Ou seja: Deve ter um contexto gráfico para forma geométrica.
		 * E após o click feito pelo usuário chamará o contexto adequado.
		 * 
		 */
		
		//Ações dos botões associados a seu respectivo contexto.

		btnCirculo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				panelFormas.selecionarForma("Círculo");
			}
		});
		
		btnParale.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
			}
		});
		
		btnLosango.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
			}
		});
		
		
		setVisible(true);

	}//Fim do construtor principal.

	
	private class FormaGeometrica extends JPanel {
		
		private static final long serialVersionUID = 1L;

		private String nome;
		
		//x e y referentes as coordenadas. 
		//Todas as formas serão centralizadas.
		private int x;
		private int y;

		public FormaGeometrica() {
		
		}
		
		public FormaGeometrica(String nome, int x, int y) {
			this.nome = nome;
			this.x = x;
			this.y = y;
		}
		
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);

			//Sendo igual a null quer dizer que apenas instanciou a janela.
			if (nome != null) {
				//Será passado como parâmetro o contexto gráfico.
				//Que será responsável por decidir qual desenho será feito.
				
				if (nome.equals("Círculo")) {
					desenhaCirculo(g);
				} else if (nome.equals("Paralelogramo")) {
					desenhaParalelogramo(g);
				} else {
					desenhaLosango(g);
				}
			}
		
		}
		
		/**
		 * Alterar o atributo que identifica a forma selecionada.
		 * Solicitar uma nova pintura do painel.
		 * @param nome
		 */

		public void selecionarForma(String nome) {
			this.nome = nome;
			
			/*
			 * Diferentemente do arco-íris: 
			 * Será centralizado tanto horizontalmente quanto verticalmente.
			 */
			
			 x = (getWidth() - 100) / 2; 
			 y = (getHeight() - 100) / 2; 
			
			repaint();
		}

		//Vermelho.
		private void desenhaCirculo(Graphics g) {
			g.setColor(Color.RED);
			g.fillOval(x, y, 100, 100);
		}
		

		//Verde.
		private void desenhaParalelogramo(Graphics g) {
			
		}
		
		//Azul.
		private void desenhaLosango(Graphics g) {
			
		}

		
	}//class FormaGeometrica

}//class IgForma2D.
