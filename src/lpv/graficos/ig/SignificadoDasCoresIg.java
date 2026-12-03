package lpv.graficos.ig;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;

import javax.swing.JDialog;
import javax.swing.JPanel;

public class SignificadoDasCoresIg extends JDialog {

	private static final long serialVersionUID = 1L;

	/**
	 * Construtor da janela principal.
	 */
	public SignificadoDasCoresIg() {

		setTitle("Significado das cores");
		setSize(422, 547);
		
		getContentPane().setLayout(new GridLayout(8, 1, 0, 0));
		setLocationRelativeTo(null);
		
		//Criando os 8 painéis.
		CoresPanel panelPaz = 
				new CoresPanel("Paz", new Color(255, 255, 255));
		

		CoresPanel panelEnergia = 
				new CoresPanel("Energia", new Color(249, 206, 137));
		

		CoresPanel panelCriatividade = 
				new CoresPanel("Criatividade", new Color(255, 128, 0));
		

		CoresPanel panelPaixao = 
				new CoresPanel("Paixão", new Color(255, 0, 0));
		

		CoresPanel panelTernura = 
				new CoresPanel("Ternura", new Color(244, 102, 174));
		

		CoresPanel panelTranquilidade = 
				new CoresPanel("Tranquilidade", new Color(5, 120, 203));
		

		CoresPanel panelHarmonia = 
				new CoresPanel("Harmonia", new Color(116, 186, 160));
		

		CoresPanel panelElegancia = 
				new CoresPanel("Elegância", new Color(0, 0, 0));
		
		//Adicionando os painéis.
		add(panelPaz);
		add(panelEnergia);
		add(panelCriatividade);
		add(panelPaixao);
		add(panelTernura);
		add(panelTranquilidade);
		add(panelHarmonia);
		add(panelElegancia);
		
		//Fecha a janela junto de seus recursos.	
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		
		//Caso contrário não irá aparecer na janela de teste.
		setVisible(true);
		
	}//Fim do construtor principal.
	
	private class CoresPanel extends JPanel {
		
		private static final long serialVersionUID = 1L;
		
		private String significado;
		private Color color;
		
		public CoresPanel(String significado, Color color) {
			this.significado = significado;
			this.color = color;
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			
			g.setColor(color);

			//Largura e altura responsabilidade do grid.
			g.fillRect(0, 0, getWidth(), getHeight());
			
			g.setFont(new Font("Georgia", Font.PLAIN, 20));
			
			if (color.equals(Color.WHITE)) {
				
				g.setColor(Color.BLACK);
			
			} else {
				g.setColor(Color.WHITE);
			}
			
			g.drawString(significado, 10, 30);
		}
		
	}//class CoresPanel.

}//class SignificadoCores
