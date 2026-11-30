package lpv.cadastrocliente;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JSlider;
import javax.swing.JProgressBar;

public class AnaliseCreditoDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Janela principal.
	 */
	public AnaliseCreditoDialog(ClienteIg proprietario, DefaultTableModel modeloTabela) {
		
		super(proprietario, "Análise de Perfil de Crédito");
		
		setBounds(100, 100, 450, 300);
		
		
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			JPanel panelNorte = new JPanel();
			contentPanel.add(panelNorte, BorderLayout.NORTH);
			panelNorte.setLayout(new GridLayout(2, 2, 0, 8));
			{
				JPanel panelLabelCliente = new JPanel();
				panelNorte.add(panelLabelCliente);
				panelLabelCliente.setLayout(new BorderLayout(40, 0));
				{
					JLabel lblCliente = new JLabel("Cliente:");
					lblCliente.setHorizontalAlignment(SwingConstants.LEFT);
					panelLabelCliente.add(lblCliente, BorderLayout.WEST);
				}
				{
				}
			}
			{
				JPanel panelLabelSalario = new JPanel();
				panelNorte.add(panelLabelSalario);
				panelLabelSalario.setLayout(new FlowLayout(FlowLayout.LEADING, 5, 5));
				{
					JLabel lblSalario = new JLabel("Salário:");
					lblSalario.setHorizontalAlignment(SwingConstants.LEFT);
					panelLabelSalario.add(lblSalario);
				}
				{
					JSpinner spinnerSalario = new JSpinner();
					panelLabelSalario.add(spinnerSalario);
				}
			}
		}
		{
			JPanel panelCentro = new JPanel();
			contentPanel.add(panelCentro, BorderLayout.CENTER);
			panelCentro.setLayout(new BorderLayout(0, 0));
			{
				JPanel panelRenda = new JPanel();
				panelCentro.add(panelRenda, BorderLayout.NORTH);
				panelRenda.setLayout(new BorderLayout(8, 0));
				{
					JLabel lblCompRenda = new JLabel("Comprometimento da renda:");
					panelRenda.add(lblCompRenda, BorderLayout.WEST);
				}
				{
					JSlider slider = new JSlider();
					slider.setPaintLabels(true);
					slider.setMinorTickSpacing(5);
					slider.setMajorTickSpacing(25);
					slider.setPaintTicks(true);
					panelRenda.add(slider, BorderLayout.CENTER);
				}
				{
					JPanel panel = new JPanel();
					panelRenda.add(panel, BorderLayout.EAST);
					{
						textField = new JTextField();
						panel.add(textField);
						textField.setColumns(5);
					}
				}
			}
			{
				JPanel panelMensalPercentual = new JPanel();
				panelCentro.add(panelMensalPercentual, BorderLayout.WEST);
				panelMensalPercentual.setLayout(new GridLayout(2, 1, 0, 0));
				{
					JPanel panel = new JPanel();
					FlowLayout flowLayout = (FlowLayout) panel.getLayout();
					flowLayout.setAlignment(FlowLayout.LEFT);
					panelMensalPercentual.add(panel);
					{
						JLabel lblNewLabel = new JLabel("New label");
						panel.add(lblNewLabel);
					}
					{
						textField_1 = new JTextField();
						panel.add(textField_1);
						textField_1.setColumns(10);
					}
				}
				{
					JPanel panel = new JPanel();
					panelMensalPercentual.add(panel);
					panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
					{
						JLabel lblNewLabel_1 = new JLabel("New label");
						panel.add(lblNewLabel_1);
					}
					{
						JProgressBar progressBar = new JProgressBar();
						panel.add(progressBar);
					}
				}
			}
		}
		{
			JPanel paneBotoes = new JPanel();
			paneBotoes.setLayout(new FlowLayout(FlowLayout.CENTER));
			getContentPane().add(paneBotoes, BorderLayout.SOUTH);
			{
				JButton btnSalvar = new JButton("Salvar");
				btnSalvar.setFont(new Font("Segoe UI", Font.BOLD, 12));
				paneBotoes.add(btnSalvar);
			}
			{
				JButton btnLimpar = new JButton("Limpar");
				btnLimpar.setFont(new Font("Segoe UI", Font.BOLD, 12));
				paneBotoes.add(btnLimpar);
			}
			{
				JButton btnNewButton_2 = new JButton("Fechar");
				btnNewButton_2.setFont(new Font("Segoe UI", Font.BOLD, 12));
				paneBotoes.add(btnNewButton_2);
			}
		}
	}

}
