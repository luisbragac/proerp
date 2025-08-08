package erp;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JTextField;
import javax.swing.JSeparator;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class Tela_Vendas {

	private JFrame frmVendas;
	private JTextField txtcliente;
	private JTextField txtdata;
	private JTextField txtcodedpro;
	private JTextField txtnome;
	private JTextField txtpreço;
	private JTextField txtqtde = null;
	private JTable table;
	private JTextField txtotal;
	private JTextField txtdescon;
	private JTextField txtf;
	private JComboBox txtfdp;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela_Vendas window = new Tela_Vendas();
					window.frmVendas.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Tela_Vendas() {
		initialize();
	}

	public void visivel() {
		Tela_Vendas window = new Tela_Vendas();
		window.frmVendas.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmVendas = new JFrame();
		frmVendas.setResizable(false);
		frmVendas.getContentPane().setBackground(Color.decode("#232830"));
		frmVendas.getContentPane().setLayout(null);
		frmVendas.setTitle("Vendas");
		frmVendas.setBounds(100, 100, 1059, 705);
		frmVendas.setLocationRelativeTo(null);
		frmVendas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 228, 666);
		panel.setBackground(Color.decode("#1A313B"));
		frmVendas.getContentPane().add(panel);
		panel.setLayout(null);

		JLabel lbl_nome = new JLabel("ProERP");
		lbl_nome.setIcon(new ImageIcon(
				Tela_Vendas.class.getResource("/img/settings_62dp_FFFFFF_FILL1_wght400_GRAD0_opsz48.png")));
		lbl_nome.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lbl_nome.setForeground(new Color(255, 255, 255));
		lbl_nome.setBounds(0, 38, 228, 58);
		lbl_nome.setIconTextGap(25);
		panel.add(lbl_nome);

		JButton btnDashboard = new JButton("Dashboard");
		btnDashboard.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tela_Dashboard tela = new Tela_Dashboard();
				tela.visivel();
				frmVendas.dispose();
			}
		});
		btnDashboard.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnDashboard.setBackground(Color.decode("#01434F"));
				btnDashboard.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnDashboard.setBackground(Color.decode("#1A313B"));
				btnDashboard.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnDashboard.setHorizontalAlignment(SwingConstants.LEFT);
		btnDashboard.setIcon(
				new ImageIcon(Tela_Vendas.class.getResource("/img/home_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnDashboard.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnDashboard.setForeground(new Color(255, 255, 255));
		btnDashboard.setBackground(Color.decode("#1A313B"));
		btnDashboard.setIconTextGap(20);
		btnDashboard.setBounds(0, 128, 228, 46);
		btnDashboard.setFocusPainted(false);
		btnDashboard.setBorderPainted(false);
		panel.add(btnDashboard);

		JButton btnProdutos = new JButton("Produtos");
		btnProdutos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tela_Produtos tela = new Tela_Produtos();
				tela.visivel();
				frmVendas.dispose();
			}
		});
		btnProdutos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnProdutos.setBackground(Color.decode("#01434F"));
				btnProdutos.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnProdutos.setBackground(Color.decode("#1A313B"));
				btnProdutos.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnProdutos.setIconTextGap(20);
		btnProdutos.setIcon(new ImageIcon(
				Tela_Vendas.class.getResource("/img/package_2_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnProdutos.setHorizontalAlignment(SwingConstants.LEFT);
		btnProdutos.setForeground(Color.WHITE);
		btnProdutos.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnProdutos.setFocusPainted(false);
		btnProdutos.setBorderPainted(false);
		btnProdutos.setBackground(new Color(26, 49, 59));
		btnProdutos.setBounds(0, 185, 228, 46);
		panel.add(btnProdutos);

		JButton btnVendas = new JButton("Vendas");
		btnVendas.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnVendas.setBackground(Color.decode("#01434F"));
				btnVendas.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnVendas.setBackground(Color.decode("#1A313B"));
				btnVendas.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnVendas.setIconTextGap(20);
		btnVendas.setIcon(new ImageIcon(
				Tela_Vendas.class.getResource("/img/attach_money_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnVendas.setHorizontalAlignment(SwingConstants.LEFT);
		btnVendas.setForeground(Color.WHITE);
		btnVendas.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnVendas.setFocusPainted(false);
		btnVendas.setBorderPainted(false);
		btnVendas.setBackground(new Color(26, 49, 59));
		btnVendas.setBounds(0, 242, 228, 46);
		panel.add(btnVendas);

		JButton btnFinanceiro = new JButton("Financeiro");
		btnFinanceiro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tela_Financeiro tela = new Tela_Financeiro();
				tela.visivel();
				frmVendas.dispose();
			}
		});
		btnFinanceiro.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnFinanceiro.setBackground(Color.decode("#01434F"));
				btnFinanceiro.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnFinanceiro.setBackground(Color.decode("#1A313B"));
				btnFinanceiro.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnFinanceiro.setIconTextGap(20);
		btnFinanceiro.setIcon(new ImageIcon(
				Tela_Vendas.class.getResource("/img/bar_chart_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnFinanceiro.setHorizontalAlignment(SwingConstants.LEFT);
		btnFinanceiro.setForeground(Color.WHITE);
		btnFinanceiro.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnFinanceiro.setFocusPainted(false);
		btnFinanceiro.setBorderPainted(false);
		btnFinanceiro.setBackground(new Color(26, 49, 59));
		btnFinanceiro.setBounds(0, 299, 228, 46);
		panel.add(btnFinanceiro);

		JButton btnRelatorio = new JButton("Relatórios");
		btnRelatorio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tela_Relatorios tela = new Tela_Relatorios();
				tela.visivel();
				frmVendas.dispose();
			}
		});
		btnRelatorio.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRelatorio.setBackground(Color.decode("#01434F"));
				btnRelatorio.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRelatorio.setBackground(Color.decode("#1A313B"));
				btnRelatorio.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnRelatorio.setIconTextGap(20);
		btnRelatorio.setIcon(new ImageIcon(
				Tela_Vendas.class.getResource("/img/assignment_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnRelatorio.setHorizontalAlignment(SwingConstants.LEFT);
		btnRelatorio.setForeground(Color.WHITE);
		btnRelatorio.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnRelatorio.setFocusPainted(false);
		btnRelatorio.setBorderPainted(false);
		btnRelatorio.setBackground(new Color(26, 49, 59));
		btnRelatorio.setBounds(0, 356, 228, 46);
		panel.add(btnRelatorio);

		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmVendas.dispose();
			}
		});
		btnSair.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnSair.setCursor(new Cursor(Cursor.HAND_CURSOR));
				btnSair.setBackground(Color.decode("#01434F"));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnSair.setBackground(Color.decode("#1A313B"));
				btnSair.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
			}
		});
		btnSair.setIconTextGap(20);
		btnSair.setIcon(
				new ImageIcon(Tela_Vendas.class.getResource("/img/login_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnSair.setHorizontalAlignment(SwingConstants.LEFT);
		btnSair.setForeground(Color.WHITE);
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnSair.setFocusPainted(false);
		btnSair.setBorderPainted(false);
		btnSair.setBackground(new Color(26, 49, 59));
		btnSair.setBounds(0, 609, 228, 46);
		panel.add(btnSair);

		JLabel lblNewLabel = new JLabel("Venda");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(274, 11, 216, 45);
		frmVendas.getContentPane().add(lblNewLabel);

		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setForeground(new Color(255, 255, 255));
		lblCliente.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCliente.setBounds(274, 91, 83, 25);
		frmVendas.getContentPane().add(lblCliente);

		txtcliente = new JTextField();
		txtcliente.setBounds(375, 95, 247, 20);
		frmVendas.getContentPane().add(txtcliente);
		txtcliente.setColumns(10);

		JLabel lblData = new JLabel("Data");
		lblData.setForeground(Color.WHITE);
		lblData.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblData.setBounds(676, 91, 83, 25);
		frmVendas.getContentPane().add(lblData);

		txtdata = new JTextField();
		txtdata.setColumns(10);
		txtdata.setBounds(742, 95, 150, 20);
		frmVendas.getContentPane().add(txtdata);

		JLabel lblCdigoDoProduto = new JLabel("Cód. do Produto");
		lblCdigoDoProduto.setForeground(Color.WHITE);
		lblCdigoDoProduto.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCdigoDoProduto.setBounds(274, 159, 159, 25);
		frmVendas.getContentPane().add(lblCdigoDoProduto);

		txtcodedpro = new JTextField();
		txtcodedpro.setColumns(10);
		txtcodedpro.setBounds(434, 163, 188, 20);
		frmVendas.getContentPane().add(txtcodedpro);

		JButton btnNewButton = new JButton("Buscar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String codigo = txtcodedpro.getText();
					int codigo_prod = Integer.parseInt(codigo);
					bancodedados banco = new bancodedados();
					banco.conectar();

					if (banco.estaConectado()) {
						if (banco.verifica_produto(codigo_prod)) {
							ArrayList<String> dadosDoProduto = banco.informacoes_produto(codigo_prod);
							txtnome.setText(dadosDoProduto.get(0));
							txtpreço.setText(dadosDoProduto.get(1));

							String strQtde = txtqtde.getText().trim();
							if (strQtde.isEmpty()) {
								JOptionPane.showMessageDialog(null, "Digite a quantidade.");
								return;
							}

							int novaQtde = Integer.parseInt(strQtde);
							double preco = Double.parseDouble(txtpreço.getText());
							double subtotal = preco * novaQtde;
							txtotal.setText(String.format("%.2f", subtotal));

							DefaultTableModel modelo = (DefaultTableModel) table.getModel();
							boolean produtoJaExiste = false;

							for (int i = 0; i < modelo.getRowCount(); i++) {
								String codigoTabela = modelo.getValueAt(i, 0).toString();
								if (codigoTabela.equals(codigo)) {
									// Produto já está na tabela, atualiza a quantidade e subtotal
									int qtdeExistente = Integer.parseInt(modelo.getValueAt(i, 2).toString());
									int novaQuantidade = qtdeExistente + novaQtde-1;
									double novoSubtotal = novaQuantidade * preco;

									modelo.setValueAt(String.valueOf(novaQuantidade), i, 2);
									modelo.setValueAt(String.format("R$%.2f", preco), i, 3);
									modelo.setValueAt(String.format("R$%.2f", novoSubtotal), i, 4);

									produtoJaExiste = true;
									break;
								}
							}

							if (!produtoJaExiste) {
								modelo.addRow(new Object[] { codigo, txtnome.getText(), String.valueOf(novaQtde),
										String.format("R$%.2f", preco), String.format("R$%.2f", subtotal) });
								atualizarTotal();
							}
							
							banco.desconectar();
						} else {
							JOptionPane.showMessageDialog(null, "Erro! Produto não existe", "Erro", 0);
						}
					}
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Erro de formato numérico. Verifique os campos.", "Erro", 0);
				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(null, "Erro inesperado: " + ex.getMessage(), "Erro", 0);
				}
			}
		});

		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.setBounds(632, 162, 89, 23);
		frmVendas.getContentPane().add(btnNewButton);

		JLabel lblNome = new JLabel("Nome");
		lblNome.setForeground(Color.WHITE);
		lblNome.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNome.setBounds(274, 195, 70, 25);
		frmVendas.getContentPane().add(lblNome);

		txtnome = new JTextField();
		txtnome.setColumns(10);
		txtnome.setBounds(354, 199, 188, 20);
		frmVendas.getContentPane().add(txtnome);

		JLabel lblPreo = new JLabel("Preço");
		lblPreo.setForeground(Color.WHITE);
		lblPreo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPreo.setBounds(465, 231, 62, 25);
		frmVendas.getContentPane().add(lblPreo);

		txtpreço = new JTextField();
		txtpreço.setColumns(10);
		txtpreço.setBounds(537, 235, 113, 20);
		frmVendas.getContentPane().add(txtpreço);

		JLabel lblQtde = new JLabel("Qtde.");
		lblQtde.setForeground(Color.WHITE);
		lblQtde.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblQtde.setBounds(274, 231, 70, 25);
		frmVendas.getContentPane().add(lblQtde);

		txtqtde = new JTextField();
		txtqtde.setColumns(10);
		txtqtde.setBounds(354, 235, 54, 20);
		frmVendas.getContentPane().add(txtqtde);
		txtqtde.setText("1"); // ← Coloque isso para já começar com "1"


		JSeparator separator = new JSeparator();
		separator.setBounds(227, 136, 816, 12);
		frmVendas.getContentPane().add(separator);

		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(227, 279, 816, 12);
		frmVendas.getContentPane().add(separator_1);

		JLabel lblItensNaVenda = new JLabel("Itens na Venda");
		lblItensNaVenda.setForeground(Color.WHITE);
		lblItensNaVenda.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblItensNaVenda.setBounds(274, 302, 197, 25);
		frmVendas.getContentPane().add(lblItensNaVenda);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(274, 338, 689, 178);
		frmVendas.getContentPane().add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "C\u00F3digo", "Nome", "Qtde.", "Unit\u00E1rio", "Subtotal" }));
		table.getTableHeader().setBackground(Color.decode("#1F4954"));
		table.getTableHeader().setForeground(Color.WHITE);
		scrollPane.setViewportView(table);

		JLabel lblTotal = new JLabel("Total:");
		lblTotal.setForeground(Color.WHITE);
		lblTotal.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTotal.setBounds(274, 527, 70, 25);
		frmVendas.getContentPane().add(lblTotal);

		txtotal = new JTextField();
		txtotal.setColumns(10);
		txtotal.setBounds(375, 530, 54, 20);
		frmVendas.getContentPane().add(txtotal);

		JLabel lblDesconto = new JLabel("Desconto:");
		lblDesconto.setForeground(Color.WHITE);
		lblDesconto.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblDesconto.setBounds(274, 557, 97, 25);
		frmVendas.getContentPane().add(lblDesconto);

		txtdescon = new JTextField();
		txtdescon.setColumns(10);
		txtdescon.setBounds(375, 561, 54, 20);
		frmVendas.getContentPane().add(txtdescon);

		JLabel lblTotalFinal = new JLabel("Total Final:");
		lblTotalFinal.setForeground(Color.WHITE);
		lblTotalFinal.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTotalFinal.setBounds(658, 557, 113, 25);
		frmVendas.getContentPane().add(lblTotalFinal);

		txtf = new JTextField();
		txtf.setColumns(10);
		txtf.setBounds(880, 561, 54, 20);
		frmVendas.getContentPane().add(txtf);

		JLabel lblFormaDePagamento = new JLabel("Forma de Pagamento:");
		lblFormaDePagamento.setForeground(Color.WHITE);
		lblFormaDePagamento.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblFormaDePagamento.setBounds(658, 527, 216, 25);
		frmVendas.getContentPane().add(lblFormaDePagamento);

		txtfdp = new JComboBox();
		txtfdp.setModel(new DefaultComboBoxModel(
				new String[] { "Cartão de Crédito", "Cartão de Débito", "Pix", "Paypal", "Picpay" }));
		txtfdp.setBounds(880, 530, 142, 20);
		frmVendas.getContentPane().add(txtfdp);

		JButton btnNewButton_1 = new JButton("Finalizar Venda");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Coleta dos dados do formulário
				String clientet = txtcliente.getText();
				String data = txtdata.getText();

				int codigodoprodutoo = Integer.parseInt(txtcodedpro.getText());
				String nomepd = txtnome.getText();
				int quantidadep = Integer.parseInt(txtqtde.getText());
				double preços = Double.parseDouble(txtpreço.getText());
				double totall = Double.parseDouble(txtotal.getText());
				double descont = Double.parseDouble(txtdescon.getText());
				String formadepagamento = (String) txtfdp.getSelectedItem();
				double totalfinal = Double.parseDouble(txtf.getText());

				bancodedados banc = new bancodedados();
				banc.conectar();

				if (banc.estaConectado()) {
					// 1. Verificar estoque antes de qualquer operação de venda
					int estoquedoproduto = Integer.parseInt(banc.pesquisar_estoque(codigodoprodutoo));

					if (quantidadep > estoquedoproduto) {
						JOptionPane.showMessageDialog(null, "Estoque insuficiente para realizar a venda!", "Erro", 0);
						banc.desconectar(); // Fechar a conexão em caso de erro
						return; // Aborta a operação de venda
					}

					// 2. Atualizar o estoque
					int estoqueatual = estoquedoproduto - quantidadep;
					banc.atualizarestoque(codigodoprodutoo, estoqueatual);

					// 3. Finalizar a venda e cadastrar a entrada financeira
					banc.finaliza_venda(codigodoprodutoo, data, totall, descont, totalfinal, clientet, quantidadep,
							preços, nomepd, formadepagamento);
					banc.cadastrarentrada(data, "Venda " + nomepd, totalfinal, "Entrada", "Pago");

					JOptionPane.showMessageDialog(null, "Venda feita com sucesso", "Venda", -1);

					banc.desconectar(); // Fechar a conexão após todas as operações

					// Redirecionar para a tela de Financeiro
					Tela_Financeiro tela = new Tela_Financeiro();
					tela.visivel();
					frmVendas.dispose();
				} else {
					JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados!", "Erro", 0);
				}
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setFocusPainted(false);
		btnNewButton_1.setBorderPainted(false);
		btnNewButton_1.setBackground(Color.decode("#40988D"));
		btnNewButton_1.setBounds(274, 632, 247, 23);
		frmVendas.getContentPane().add(btnNewButton_1);

		JButton btnNewButton_1_1 = new JButton("Cancelar Venda");
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_1_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1_1.setFocusPainted(false);
		btnNewButton_1_1.setBorderPainted(false);
		btnNewButton_1_1.setBackground(Color.decode("#D2685D"));
		btnNewButton_1_1.setBounds(687, 632, 247, 23);
		frmVendas.getContentPane().add(btnNewButton_1_1);

		// DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		// modelo.setRowCount(0);
		// String codigo_do_produto = txtcodedpro.getText();
		// String nome = txtnome.getText();
		// String quantidade = txtqtde.getText();
		// String unitario = txtpreço.getText();
		// int qtde = Integer.parseInt(txtqtde.getText());
		// double preco = Double.parseDouble(txtpreço.getText());
		// double preco_total = preco * qtde;
		// String prc_total = String.valueOf(preco_total);
		// modelo.addRow(new Object[] { codigo_do_produto, nome , quantidade,
		// String.format("R$%.2f", unitario), prc_total });
	}
	private void atualizarTotal() {
	    double total = 0.0;
	    DefaultTableModel modelo = (DefaultTableModel) table.getModel();
	    
	    for (int i = 0; i < modelo.getRowCount(); i++) {
	        String subtotalStr = modelo.getValueAt(i, 4).toString().replace("R$", "").replace(",", ".").trim();
	        double subtotal = Double.parseDouble(subtotalStr);
	        total += subtotal;
	    }
	    
	    txtotal.setText(String.format("%.2f", total));
	}

}