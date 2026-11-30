package lpv.cadastrocliente;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class OrganizacaoIg extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					OrganizacaoIg frame = new OrganizacaoIg();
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
	public OrganizacaoIg() {
		
		setTitle("Exemplo: JTabbedPane");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JTabbedPane abas = new JTabbedPane();
		JPanel panelCliente = new JPanel();
		
		JTextField textCliente = new JTextField();
		
		textCliente.setText("Está é a aba dos clientes");
		panelCliente.add(textCliente);
		
		abas.add(panelCliente, "Cliente");
		
		//Adiciona a janela principal que é o contentPane.
		getContentPane().add(abas);
		JPanel panelProduto = new JPanel();
		
		JTextField textProduto = new JTextField();
		
		textProduto.setText("Está é a aba dos produtos");
		panelProduto.add(textProduto);
		abas.add(panelProduto, "Produto");
		
		//Faz a janela sempre abrir na aba selecionada.
		abas.setSelectedIndex(1);
		
		//Opções: TOP, BOTTOM, LEFT, RIGHT. Sendo padrão TOP.
		abas.setTabPlacement(JTabbedPane.TOP);
		
		//Eventos de seleção de abas.
		abas.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				
				int abaSelecionada = abas.getSelectedIndex();
				
				if (abaSelecionada == 0) {
					System.out.println("Você selecionou a aba dos clientes.");
					System.out.println("Título da aba selecionada: " + abas.getTitleAt(abaSelecionada));
				}
			}
		});
		


	}//Fim do construtor.

}//class OrganizacaoIg.
