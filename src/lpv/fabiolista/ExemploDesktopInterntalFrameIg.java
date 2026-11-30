package lpv.fabiolista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import java.awt.GridLayout;
import javax.swing.JTextField;

public class ExemploDesktopInterntalFrameIg extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtClientes;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ExemploDesktopInterntalFrameIg frame = new ExemploDesktopInterntalFrameIg();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Janela principal do programa.
	 */
	public ExemploDesktopInterntalFrameIg() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JDesktopPane desktopPane = new JDesktopPane();
		
		contentPane.add(desktopPane, BorderLayout.CENTER);
		desktopPane.setLayout(new GridLayout(1, 2, 0, 0));
		
		JInternalFrame internalFrame = new JInternalFrame("New JInternalFrame", true, true);
		internalFrame.setClosable(true);
		desktopPane.add(internalFrame);
		
		JInternalFrame internalFrameCliente = new JInternalFrame(
				
				"Cadastro de Clientes",
				true, //Redimensionável.
				true, //Pode ser Fechada.
				true, //Pode ser maximizada.
				true //Pode ser minimizada.
			);
		
		desktopPane.add(internalFrameCliente);
		
		txtClientes = new JTextField();
		txtClientes.setText("Clientes");
		internalFrameCliente.getContentPane().add(txtClientes, BorderLayout.NORTH);
		txtClientes.setColumns(10);
		
		//Deixa os internal com visible.
		internalFrameCliente.setVisible(true);
		internalFrame.setVisible(true);
		
	}//Fim do construtor.
}//class ExemploDesktopInterntalFrameIg.
