package lpv.graficos.ig;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.KeyEvent;
import java.awt.Color;

public class IgForma2D extends JFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					IgForma2D frame = new IgForma2D();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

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
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		getContentPane().add(panel, BorderLayout.CENTER);

	}

}//class IgForma2D.
