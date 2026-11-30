package lpv.revisaoprova;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTabbedPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ClienteIg extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	private JTabbedPane tabbedPane;
	private JPanel panelCadastro;
	private JPanel listarClientes;
	private JPanel panelBotoes;
	private JButton btnNewButton;
	private JScrollPane scrollPane;
	
	private JTable tabelaClientes;
	//Modelo responsável por guardar os registros da tabela.
	private DefaultTableModel modeloTabela;
	private JPanel panelVisualizarCliente;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ClienteIg frame = new ClienteIg();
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
	public ClienteIg() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
		contentPane.add(tabbedPane, BorderLayout.NORTH);
		
		panelCadastro = new JPanel();
		tabbedPane.addTab("Cadastro", null, panelCadastro, null);
		panelCadastro.setLayout(new BorderLayout(0, 0));
		
		panelBotoes = new JPanel();
		panelCadastro.add(panelBotoes, BorderLayout.SOUTH);
		
		btnNewButton = new JButton("Cadastrar cliente");
		panelBotoes.add(btnNewButton);
		
		listarClientes = new JPanel();
		tabbedPane.addTab("Visualizar Clientes", null, listarClientes, null);
		listarClientes.setLayout(new BorderLayout(0, 0));
		
		scrollPane = new JScrollPane();
		listarClientes.add(scrollPane);
		
		panelVisualizarCliente = new JPanel();
		listarClientes.add(panelVisualizarCliente, BorderLayout.SOUTH);
		
		btnNewButton_1 = new JButton("New button");
		panelVisualizarCliente.add(btnNewButton_1);
		
		//Criação do modelo mais bloqueio da edição das células da tabela.
		modeloTabela = new DefaultTableModel(new Object[][] {},
				new String[] {"Nome", "Email", "Cpf"}) {
			
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		
		tabelaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		
		//Importante ser adicionado ao scrollPane após a criação do modelo
		tabelaClientes = new JTable(modeloTabela);
		scrollPane.setViewportView(tabelaClientes);
		
		//Ação dos botões.
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			
			}
		});

	}

}//class ClienteIg.
