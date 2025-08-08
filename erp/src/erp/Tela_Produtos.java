package erp;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JSeparator;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class Tela_Produtos {

	private JFrame frmProdutos;
	private JTextField textCodigo;
	private JTextField textnome;
	private JTextField textprecovenda;
	private JTextField textestoqueminimo;
	private JTextField textdescricao;
	private JTextField textcategoria;
	private JTextField textprecocusto;
	private JTextField textquantidadeestoque;
	private JTextField textfornecedor;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela_Produtos window = new Tela_Produtos();
					window.frmProdutos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Tela_Produtos() {
		initialize();
	}
	
	public void visivel() {
		Tela_Produtos window = new Tela_Produtos();
		window.frmProdutos.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmProdutos = new JFrame();
		frmProdutos.setResizable(false);
		frmProdutos.setTitle("Produtos");
		frmProdutos.getContentPane().setBackground(Color.decode("#232830"));
		frmProdutos.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 228, 651);
		panel.setBackground(Color.decode("#1A313B"));
		frmProdutos.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lbl_nome = new JLabel("ProERP");
		lbl_nome.setIcon(new ImageIcon(Tela_Produtos.class.getResource("/img/settings_62dp_FFFFFF_FILL1_wght400_GRAD0_opsz48.png")));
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
				frmProdutos.dispose();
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
		btnDashboard.setIcon(new ImageIcon(Tela_Produtos.class.getResource("/img/home_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnDashboard.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnDashboard.setForeground(new Color(255, 255, 255));
		btnDashboard.setBackground(Color.decode("#1A313B"));
		btnDashboard.setIconTextGap(20);
		btnDashboard.setBounds(0, 128, 228, 46);
		btnDashboard.setFocusPainted(false);
		btnDashboard.setBorderPainted(false); 
		panel.add(btnDashboard);
		
		JButton btnProdutos = new JButton("Produtos");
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
		btnProdutos.setIcon(new ImageIcon(Tela_Produtos.class.getResource("/img/package_2_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnProdutos.setHorizontalAlignment(SwingConstants.LEFT);
		btnProdutos.setForeground(Color.WHITE);
		btnProdutos.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnProdutos.setFocusPainted(false);
		btnProdutos.setBorderPainted(false);
		btnProdutos.setBackground(new Color(26, 49, 59));
		btnProdutos.setBounds(0, 185, 228, 46);
		panel.add(btnProdutos);
		
		JButton btnVendas = new JButton("Vendas");
		btnVendas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tela_Vendas tela = new Tela_Vendas();
				tela.visivel();
				frmProdutos.dispose();
			}
		});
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
		btnVendas.setIcon(new ImageIcon(Tela_Produtos.class.getResource("/img/attach_money_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmProdutos.dispose();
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
		btnFinanceiro.setIcon(new ImageIcon(Tela_Produtos.class.getResource("/img/bar_chart_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmProdutos.dispose();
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
		btnRelatorio.setIcon(new ImageIcon(Tela_Produtos.class.getResource("/img/assignment_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmProdutos.dispose();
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
		btnSair.setIcon(new ImageIcon(Tela_Produtos.class.getResource("/img/login_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnSair.setHorizontalAlignment(SwingConstants.LEFT);
		btnSair.setForeground(Color.WHITE);
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnSair.setFocusPainted(false);
		btnSair.setBorderPainted(false);
		btnSair.setBackground(new Color(26, 49, 59));
		btnSair.setBounds(0, 594, 228, 46);
		panel.add(btnSair);
		
		JLabel lblNewLabel = new JLabel("Cadastro de Produtos");
		lblNewLabel.setBounds(253, 11, 759, 45);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		frmProdutos.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Código do Produto");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setBounds(253, 90, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1);
		
		textCodigo = new JTextField();
		textCodigo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textCodigo.setBounds(451, 94, 140, 20);
		frmProdutos.getContentPane().add(textCodigo);
		textCodigo.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Nome");
		lblNewLabel_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1.setBounds(253, 126, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1);
		
		textnome = new JTextField();
		textnome.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textnome.setColumns(10);
		textnome.setBounds(451, 132, 140, 20);
		frmProdutos.getContentPane().add(textnome);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Preço de Venda");
		lblNewLabel_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1.setBounds(253, 164, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1_1);
		
		textprecovenda = new JTextField();
		textprecovenda.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textprecovenda.setColumns(10);
		textprecovenda.setBounds(451, 170, 140, 20);
		frmProdutos.getContentPane().add(textprecovenda);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Estoque mínimo");
		lblNewLabel_1_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_1.setBounds(253, 200, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1_1_1);
		
		textestoqueminimo = new JTextField();
		textestoqueminimo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textestoqueminimo.setColumns(10);
		textestoqueminimo.setBounds(451, 206, 140, 20);
		frmProdutos.getContentPane().add(textestoqueminimo);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("Descrição");
		lblNewLabel_1_1_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_1_1.setBounds(253, 247, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1_1_1_1);
		
		textdescricao = new JTextField();
		textdescricao.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textdescricao.setColumns(10);
		textdescricao.setBounds(451, 245, 536, 30);
		frmProdutos.getContentPane().add(textdescricao);
		
		JLabel lblNewLabel_1_1_1_2 = new JLabel("Categoria");
		lblNewLabel_1_1_1_2.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2.setBounds(615, 90, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1_1_2);
		
		textcategoria = new JTextField();
		textcategoria.setBackground(new Color(255, 255, 255));
		textcategoria.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textcategoria.setBounds(847, 96, 140, 20);
		frmProdutos.getContentPane().add(textcategoria);
		
		JLabel lblNewLabel_1_1_1_2_1 = new JLabel("Preço de Custo");
		lblNewLabel_1_1_1_2_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_2_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2_1.setBounds(615, 126, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1_1_2_1);
		
		textprecocusto = new JTextField();
		textprecocusto.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textprecocusto.setColumns(10);
		textprecocusto.setBounds(847, 132, 140, 20);
		frmProdutos.getContentPane().add(textprecocusto);
		
		JLabel lblNewLabel_1_1_1_2_1_1 = new JLabel("Quantidade em Estoque");
		lblNewLabel_1_1_1_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2_1_1.setBounds(615, 164, 222, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1_1_2_1_1);
		
		JLabel lblNewLabel_1_1_1_2_1_1_1 = new JLabel("Fornecedor");
		lblNewLabel_1_1_1_2_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_2_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2_1_1_1.setBounds(615, 200, 197, 25);
		frmProdutos.getContentPane().add(lblNewLabel_1_1_1_2_1_1_1);
		
		textquantidadeestoque = new JTextField();
		textquantidadeestoque.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textquantidadeestoque.setColumns(10);
		textquantidadeestoque.setBounds(847, 170, 140, 20);
		frmProdutos.getContentPane().add(textquantidadeestoque);
		
		textfornecedor = new JTextField();
		textfornecedor.setBackground(new Color(255, 255, 255));
		textfornecedor.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textfornecedor.setBounds(847, 204, 140, 20);
		frmProdutos.getContentPane().add(textfornecedor);
		
		JButton btnsalvar = new JButton("Salvar");
		btnsalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String codigo = textCodigo.getText();
				String nome = textnome.getText();
				String precoVenda =textprecovenda.getText();
				String estoqueminimo=textestoqueminimo.getText();
				String descricao= textdescricao.getText();
				String categoria = textcategoria.getText();
				String precocusto = textprecocusto.getText();
				String quantidadeEstoque = textquantidadeestoque.getText();
				String fornecedor = textfornecedor.getText();
				bancodedados banc = new bancodedados();
				banc.conectar();
				if (banc.estaConectado()) {
					banc.inserirContato(codigo, nome,precoVenda,estoqueminimo,descricao,categoria, quantidadeEstoque, precocusto,fornecedor);
				}
				}
				
				
			
		});
		btnsalvar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnsalvar.setBackground(Color.decode("#40988D"));
		btnsalvar.setFocusPainted(false);
		btnsalvar.setBorderPainted(false);
		btnsalvar.setForeground(new Color(255, 255, 255));
		btnsalvar.setBounds(451, 302, 107, 30);
		frmProdutos.getContentPane().add(btnsalvar);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textCodigo.setText("");
				textnome.setText("");
				textprecovenda.setText("");
				textestoqueminimo.setText("");
				textcategoria.setText("");
				textprecocusto.setText("");
				textquantidadeestoque.setText("");
				textfornecedor.setText("");
				textdescricao.setText("");
				
			}
		});
		btnLimpar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnLimpar.setForeground(new Color(128, 128, 128));
		btnLimpar.setFocusPainted(false);
		btnLimpar.setBorderPainted(false);
		btnLimpar.setBackground(Color.decode("#F1F1F1"));
		btnLimpar.setBounds(568, 302, 107, 30);
		frmProdutos.getContentPane().add(btnLimpar);
		
		JButton btnExcluir = new JButton("Excluir");
		btnExcluir.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnExcluir.setForeground(Color.WHITE);
		btnExcluir.setFocusPainted(false);
		btnExcluir.setBorderPainted(false);
		btnExcluir.setBackground(Color.decode("#DF6F65"));
		btnExcluir.setBounds(685, 302, 107, 30);
		frmProdutos.getContentPane().add(btnExcluir);
		
		JButton btnAtualizar = new JButton("Atualizar");
		btnAtualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel modelo = (DefaultTableModel) table.getModel();
				modelo.setRowCount(0);
				bancodedados banco = new bancodedados();
				banco.conectar();
				if (banco.estaConectado()) {
					try {
						ResultSet rs = banco.listarProdutos();
						while (rs.next()) {
							String codigo_do_produto = rs.getString("codigo_do_produto");
							String nome = rs.getString("nome_produto");
							String categoria = rs.getString("categoria");
							double preco = rs.getDouble("preco_de_venda");
							String estoque = rs.getString("qtde_estoque");
							String fornecedor = rs.getString("fornecedor");

							modelo.addRow(new Object[] { codigo_do_produto, nome , categoria, String.format("R$%.2f", preco), estoque, fornecedor });
						}
					} catch (Exception ea) {
						ea.printStackTrace();
					}
					banco.desconectar();
				} else {
					JOptionPane.showMessageDialog(null, "Erro ao conectar com o banco de dados");
				}
				
			}
		});
		btnAtualizar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAtualizar.setForeground(Color.WHITE);
		btnAtualizar.setFocusPainted(false);
		btnAtualizar.setBorderPainted(false);
		btnAtualizar.setBackground(Color.decode("#4E85A0"));
		btnAtualizar.setBounds(802, 302, 107, 30);
		frmProdutos.getContentPane().add(btnAtualizar);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(227, 348, 816, 20);
		frmProdutos.getContentPane().add(separator);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(238, 415, 795, 225);
		frmProdutos.getContentPane().add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"C\u00F3digo", "Nome", "Categoria", "Pre\u00E7o", "Qtde Estoque", "Fornecedor"
			}
		));
		table.getTableHeader().setBackground(Color.decode("#1F4954"));
		table.getTableHeader().setForeground(Color.WHITE);
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel_2 = new JLabel("Buscar: ");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(238, 367, 89, 25);
		frmProdutos.getContentPane().add(lblNewLabel_2);
		
		JTextField textbuscar = new JTextField();
		textbuscar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		textbuscar.setColumns(10);
		textbuscar.setBounds(316, 372, 140, 20);
		frmProdutos.getContentPane().add(textbuscar);
		
		frmProdutos.setBounds(100, 100, 1059, 690);
		frmProdutos.setLocationRelativeTo(null);
		frmProdutos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		modelo.setRowCount(0);
		bancodedados banco = new bancodedados();
		banco.conectar();
		if (banco.estaConectado()) {
			try {
				ResultSet rs = banco.listarProdutos();
				while (rs.next()) {
					String codigo_do_produto = rs.getString("codigo_do_produto");
					String nome = rs.getString("nome_produto");
					String categoria = rs.getString("categoria");
					double preco = rs.getDouble("preco_de_venda");
					String estoque = rs.getString("qtde_estoque");
					String fornecedor = rs.getString("fornecedor");

					modelo.addRow(new Object[] { codigo_do_produto, nome , categoria, String.format("R$%.2f", preco), estoque, fornecedor });
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			banco.desconectar();
		} else {
			JOptionPane.showMessageDialog(null, "Erro ao conectar com o banco de dados");
		}
	}
		
	}


