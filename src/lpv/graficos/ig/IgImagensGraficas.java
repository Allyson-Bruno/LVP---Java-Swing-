package lpv.graficos.ig;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Polygon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class IgImagensGraficas extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// Define a cor do polígono.
	private Color corPoligono = Color.BLUE;

	/**
	 * Constrói e exibe a GUI.
	 */
	public IgImagensGraficas() 
	{
		// Define o título da janela.
		super("Imagens Gráficas");
		
		// Cria um rotúlo para exibir uma mensagem de ajuda na janela. 
		JLabel msgLabel = new JLabel("Clique no contexto gráfico do painel para selecionar uma cor para o triâgulo.");
		
		// Cria um painel e configura sua cor. 
		JPanel barraStatusPanel = new JPanel();
		barraStatusPanel.setBackground(Color.BLUE);
		
		// Define a fonte e a cor do rótulo.
		msgLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
		msgLabel.setForeground(Color.WHITE);
		
		// Adiciona o rótulo no painel.
		barraStatusPanel.add(msgLabel);
		
		// Adiciona o painel na região sul da janela.
		add(barraStatusPanel, BorderLayout.SOUTH);
		
		// Cria um objeto ContextoGrafico e adiciona no centro da janela.
		ContextoGrafico contextoGrafico = new ContextoGrafico();  
		add(contextoGrafico);
	
		// Registra o tratador de eventos do mouse para o objeto ContextoGrafico (painel).
		contextoGrafico.addMouseListener(
				new MouseAdapter() { 
					/**
					 * Redesenha o conteúdo do contexto gráfico (painel) usando a cor escolhida pelo usuário.
					 */
					@Override
					public void mouseClicked(MouseEvent e) {
						Color tempColor = corPoligono; // Salva a cor atual.
						
						// Exibe um diálogo com opções de cores para o usuário escolher uma.
						corPoligono = JColorChooser.showDialog(IgImagensGraficas.this, "Selecione uma cor", corPoligono);
						
						// Verifica se o usuário clicou no botão "Cancelar" ou "Fechar", o que significa que ele não selecionou uma cor.
						if (corPoligono == null) 
							corPoligono = tempColor; // Recupera a cor anterior.
						else
						/*
						 * Faz uma chamada ao método paintComponent do painel. Esse método não pode ser invocado diretamente porque ele é dependente de implementação. 
						 * Cada implementação da classe abstrata java.awt.Graphics, fornecida pela JRE, obtém uma instância g dessa classe e usa o método repaint para passar o 
						 * objeto gráfico g como argumento para o método paintComponent.   
						 */
						repaint();
					} // mouseClicked()
				}
		); // addMouseListener()
		
		// Define propriedades da janela.
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationByPlatform(true);
		setResizable(false);
		setSize(720,620);
		setVisible(true);
	} // construtor
	
	/**
	 * Representa um contexto gráfico para desenhar no painel.
	 */
	private class ContextoGrafico extends JPanel 
	{
		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * O método paintComponent é chamado automaticamente pelo Java para desenhar o conteúdo do painel quando a janela é exibida. 
		 */
		@Override
		protected void paintComponent(Graphics g) 
		{
			int x = 15, y = 20, yLado = 100, yRetangulo = 40, larguraRetangulo = 50, comprimentoRetangulo = 150, ladoQuadrado = 100, yCirculo = 210, yArco = 320,
					xLinha = 495, verticeX12 = 170, verticeX13 = 350, verticeX21 = 360, verticeX22 = 530, verticeX23 = 695, verticeY11 = 550, verticeY12 = 450;

			/*
			 * Para exibir um componente GUI corretamente, é preciso verificar se o componente é transparente ou opaco. O código que determina isso está na
			 * implementação paintComponent da superclasse JComponent. Quando um componente for transparente, paintComponent não limpará seu fundo 
			 * para exibir o componente. Quando ele for opaco, paintComponent limpará o fundo do componente antes de exibí-lo. 
			 * Se o método abaixo for invocado por último, no fim desta implementação, os desenhos não serão exibidos no contexto gráfico.
			 */
			super.paintComponent(g);
			
			// Define o nome, o estilo e o tamanho da fonte que será usada para escrever no painel.
			g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
			
			// Escreve uma string com cor azul no painel.
			g.setColor(Color.BLUE);
			g.drawString("Contexto Gráfico do Painel", x, y);
			
			// Desenha 6 linhas no painel alternando as cores se a linha for par (azul) ou ímpar (vermelho).
			for (int lin = 8; lin <= 13; lin++) {
  				   g.setColor((lin % 2 == 0) ? Color.BLUE : Color.RED);
  				   g.drawLine(x, y + lin, xLinha, y + lin);
			}
			
			// Desenha 3 retângulos com a cor vermelho no painel.
			g.setColor(Color.RED);
			g.drawRect(x, yRetangulo, comprimentoRetangulo, larguraRetangulo);
			g.fillRect(2 * x + comprimentoRetangulo, yRetangulo, comprimentoRetangulo, larguraRetangulo);
			
			g.setColor(new Color(180, 0, 0)); 
			g.fill3DRect(3 * x + 2 * comprimentoRetangulo, yRetangulo, comprimentoRetangulo, larguraRetangulo, true);
			
			// Desenha 3 quadrados com a cor verde no painel.
			g.setColor(Color.GREEN);
			g.drawRect(x, yLado, ladoQuadrado, ladoQuadrado);
			g.fillRect(2 * x + ladoQuadrado, yLado, ladoQuadrado, ladoQuadrado);
			
			g.setColor(new Color(0, 121, 0));
			g.fill3DRect(3 * x + 2 * ladoQuadrado, yLado, ladoQuadrado, ladoQuadrado, false);
			
			// Desenha 2 círculos com a cor amarelo no painel.
			g.setColor(Color.YELLOW);
			g.drawOval(x, yCirculo, ladoQuadrado, ladoQuadrado);
			g.fillOval(2 * x + ladoQuadrado, yCirculo, ladoQuadrado, ladoQuadrado);
			
			// Desenha 3 quadrados com a cor cinza claro para realizar o desenho dos 3 arcos, que são exibidos com a cor preto dentro dos quadrados.
			g.setColor(Color.LIGHT_GRAY);
			g.drawRect(x, yArco, ladoQuadrado, ladoQuadrado);
			g.drawRect(2 * x + ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado);
			g.drawRect(3 * x + 2 * ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado);
			g.setColor(Color.BLACK);
			
			// Desenha um arco de 90 graus positivo.
			g.fillArc(x, yArco, ladoQuadrado, ladoQuadrado, 0, 90);
			
			// Desenha um arco de 180 graus positivo.
			g.fillArc(2 * x + ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado, 0, 180); 
			
			// Desenha um arco de 270 graus negativo.
			g.fillArc(3 * x + 2 * ladoQuadrado, yArco, ladoQuadrado, ladoQuadrado, 0, -270);
			
			// Cria 3 vetores de coordenadas para desenhar 2 polígonos de 3 lados, ou seja, 2 triângulos.  
			int x1[] = {x, verticeX12, verticeX13}, y1[] = {verticeY11, verticeY12, verticeY11}, x2[] = {verticeX21, verticeX22, verticeX23};
			
			// Define a cor do polígono.
			g.setColor(corPoligono);
			
			// Desenha um polígono fechado com a cor selecionada pelo usuário e usando as coordenadas especificadas ( x1, y1) e o número de pontos (3). 
			g.drawPolygon(x1, y1, 3);

			// Cria um objeto java.awt.Polygon usando as coordenadas especificadas (x2,y1) e o número de pontos (3).
			Polygon triangulo = new Polygon(x2, y1, 3);

			 // Desenha um polígono fechado e sólido com a cor selecionada pelo usuário e usando os atributos do objeto do tipo Polygon.
			g.fillPolygon(triangulo);
		} // paintComponent()
	} // inner class ContextoGrafico
	
	
}
