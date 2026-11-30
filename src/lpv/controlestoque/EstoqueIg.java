package lpv.controlestoque;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EstoqueIg extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_1;
	private JTextField textEstoque;
	private JTextField textQuantidade;
	private JTextField textPreco;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EstoqueIg frame = new EstoqueIg();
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
	public EstoqueIg() {
		
		setTitle("Cadastrar Produto");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setSize(372, 206);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelBotoes = new JPanel();
		FlowLayout flowLayout = (FlowLayout) panelBotoes.getLayout();
		flowLayout.setAlignment(FlowLayout.RIGHT);
		contentPane.add(panelBotoes, BorderLayout.SOUTH);
		
		JButton btnCancelar = new JButton("Cancelar");
		panelBotoes.add(btnCancelar);
		
		JButton btnGravar = new JButton("Gravar");
		btnGravar.setMnemonic(KeyEvent.VK_G);
		panelBotoes.add(btnGravar);
		
		JPanel panelNorte = new JPanel();
		panelNorte.setBorder(new EmptyBorder(10, 8, 0, 5));
		contentPane.add(panelNorte, BorderLayout.NORTH);
		panelNorte.setLayout(new BorderLayout(5, 0));
		
		JPanel panelLabel = new JPanel();
		panelNorte.add(panelLabel, BorderLayout.WEST);
		panelLabel.setLayout(new GridLayout(4, 1, 0, 5));
		
		JLabel lblEstoque = new JLabel("Estoque:");
		lblEstoque.setDisplayedMnemonic('E');
		panelLabel.add(lblEstoque);
		
		JLabel lblNome = new JLabel("Nome:");
		lblNome.setDisplayedMnemonic('N');
		panelLabel.add(lblNome);
		
		JLabel lblQuantidade = new JLabel("Quantidade:");
		lblQuantidade.setDisplayedMnemonic('Q');
		panelLabel.add(lblQuantidade);
		
		JLabel lblPreco = new JLabel("Preço:");
		lblPreco.setDisplayedMnemonic('P');
		panelLabel.add(lblPreco);
		
		JPanel panelTextField = new JPanel();
		panelTextField.setBorder(new EmptyBorder(0, 0, 0, 10));
		panelNorte.add(panelTextField, BorderLayout.CENTER);
		panelTextField.setLayout(new GridLayout(4, 1, 0, 5));
		
		textEstoque = new JTextField();
		textEstoque.setHorizontalAlignment(SwingConstants.LEFT);
		panelTextField.add(textEstoque);
		textEstoque.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setHorizontalAlignment(SwingConstants.LEFT);
		panelTextField.add(textField_1);
		textField_1.setColumns(10);
		
		JPanel panelQuantidade = new JPanel();
		panelTextField.add(panelQuantidade);
		panelQuantidade.setLayout(new BorderLayout(0, 0));
		
		textQuantidade = new JTextField();
		textQuantidade.setHorizontalAlignment(SwingConstants.LEFT);
		panelQuantidade.add(textQuantidade, BorderLayout.WEST);
		textQuantidade.setColumns(12);
		
		JPanel panelPreco = new JPanel();
		panelTextField.add(panelPreco);
		panelPreco.setLayout(new BorderLayout(0, 0));
		
		textPreco = new JTextField();
		textPreco.setHorizontalAlignment(SwingConstants.LEFT);
		textPreco.setColumns(12);
		panelPreco.add(textPreco, BorderLayout.WEST);
		
		//Ações dos botões.
		
		
		/**
		 * Fecha a operação de cadastro.
		 */
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});

	}//Construtor principal da classe.

}//class EstoqueIg
