package erp;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;

public class Tela_Financeiro {

	private JFrame frmFinanceiro;
	private JTable table;
	private JTextField textField;
	String valor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela_Financeiro window = new Tela_Financeiro();
					window.frmFinanceiro.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Tela_Financeiro() {
		initialize();
	}

	public void visivel() {
		Tela_Financeiro window = new Tela_Financeiro();
		window.frmFinanceiro.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmFinanceiro = new JFrame();
		frmFinanceiro.setTitle("Financeiro");
		frmFinanceiro.setResizable(false);
		frmFinanceiro.getContentPane().setBackground(Color.decode("#232830"));
		frmFinanceiro.setBounds(100, 100, 1059, 717);
		frmFinanceiro.setLocationRelativeTo(null);
		frmFinanceiro.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmFinanceiro.getContentPane().setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(Color.decode("#1A313B"));
		panel.setBounds(0, 0, 228, 678);
		frmFinanceiro.getContentPane().add(panel);
		panel.setLayout(null);

		JLabel lbl_nome = new JLabel("ProERP");
		lbl_nome.setIcon(new ImageIcon(
				Tela_Financeiro.class.getResource("/img/settings_62dp_FFFFFF_FILL1_wght400_GRAD0_opsz48.png")));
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
				frmFinanceiro.dispose();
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
		btnDashboard.setIcon(new ImageIcon(
				Tela_Financeiro.class.getResource("/img/home_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmFinanceiro.dispose();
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
				Tela_Financeiro.class.getResource("/img/package_2_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmFinanceiro.dispose();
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
		btnVendas.setIcon(new ImageIcon(
				Tela_Financeiro.class.getResource("/img/attach_money_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnVendas.setHorizontalAlignment(SwingConstants.LEFT);
		btnVendas.setForeground(Color.WHITE);
		btnVendas.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnVendas.setFocusPainted(false);
		btnVendas.setBorderPainted(false);
		btnVendas.setBackground(new Color(26, 49, 59));
		btnVendas.setBounds(0, 242, 228, 46);
		panel.add(btnVendas);

		JButton btnFinanceiro = new JButton("Financeiro");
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
				Tela_Financeiro.class.getResource("/img/bar_chart_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmFinanceiro.dispose();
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
				Tela_Financeiro.class.getResource("/img/assignment_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmFinanceiro.dispose();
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
		btnSair.setIcon(new ImageIcon(
				Tela_Financeiro.class.getResource("/img/login_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnSair.setHorizontalAlignment(SwingConstants.LEFT);
		btnSair.setForeground(Color.WHITE);
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnSair.setFocusPainted(false);
		btnSair.setBorderPainted(false);
		btnSair.setBackground(new Color(26, 49, 59));
		btnSair.setBounds(0, 621, 228, 46);
		panel.add(btnSair);

		JLabel lblNewLabel = new JLabel("Financeiro");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(238, 11, 216, 45);
		frmFinanceiro.getContentPane().add(lblNewLabel);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(238, 165, 795, 330);
		frmFinanceiro.getContentPane().add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "Data", "Descri\u00E7\u00E3o", "Valor", "Tipo", "Status" }));
		table.getTableHeader().setBackground(Color.decode("#1F4954"));
		table.getTableHeader().setForeground(Color.WHITE);
		scrollPane.setViewportView(table);

		JButton btnNewButton = new JButton("Contas a Receber");
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(Color.decode("#387086"));
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton.setFocusPainted(false);
		btnNewButton.setBorderPainted(false);
		btnNewButton.setBounds(238, 84, 216, 23);
		frmFinanceiro.getContentPane().add(btnNewButton);

		JButton btnContasAPagar = new JButton("Contas a Pagar");
		btnContasAPagar.setForeground(new Color(255, 255, 255));
		btnContasAPagar.setBackground(Color.decode("#387086"));
		btnContasAPagar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnContasAPagar.setFocusPainted(false);
		btnContasAPagar.setBorderPainted(false);
		btnContasAPagar.setBounds(464, 84, 216, 23);
		frmFinanceiro.getContentPane().add(btnContasAPagar);

		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 13));
		textField.setBounds(238, 131, 442, 20);
		frmFinanceiro.getContentPane().add(textField);
		textField.setColumns(10);

		JButton btnNewButton_1 = new JButton("Buscar");
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setBackground(Color.decode("#387086"));
		btnNewButton_1.setFocusPainted(false);
		btnNewButton_1.setBorderPainted(false);
		btnNewButton_1.setBounds(690, 130, 89, 23);
		frmFinanceiro.getContentPane().add(btnNewButton_1);

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.decode("#1A313B"));
		panel_1.setBounds(238, 526, 795, 94);
		frmFinanceiro.getContentPane().add(panel_1);
		panel_1.setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("Total a receber: ");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setBounds(10, 11, 203, 31);
		panel_1.add(lblNewLabel_1);

		JLabel lbl_valorareceber = new JLabel("R$0,00");
		lbl_valorareceber.setForeground(new Color(255, 255, 255));
		lbl_valorareceber.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lbl_valorareceber.setBounds(10, 53, 220, 30);
		panel_1.add(lbl_valorareceber);
		bancodedados banco = new bancodedados();
		banco.conectar();
		if (banco.estaConectado()) {
			String valor_total_lbl = String.valueOf(banco.ValorReceber());
			lbl_valorareceber.setText("R$" + valor_total_lbl);

			banco.desconectar();
		}

		JLabel lbl_totalapagar = new JLabel("Total a pagar: ");
		lbl_totalapagar.setForeground(Color.WHITE);
		lbl_totalapagar.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lbl_totalapagar.setBounds(295, 11, 181, 31);
		panel_1.add(lbl_totalapagar);

		JLabel lblNewLabel_2_1 = new JLabel("R$0,00");
		lblNewLabel_2_1.setForeground(Color.WHITE);
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_2_1.setBounds(295, 53, 220, 30);
		panel_1.add(lblNewLabel_2_1);
		banco.conectar();
		if (banco.estaConectado()) {
			String valor_total_lbl = String.valueOf(banco.ValorPagar());
			lblNewLabel_2_1.setText("R$" + valor_total_lbl);

			banco.desconectar();
		}

		JLabel lblNewLabel_1_1_1 = new JLabel("Saldo Atual: ");
		lblNewLabel_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_1_1_1.setBounds(580, 11, 181, 31);
		panel_1.add(lblNewLabel_1_1_1);

		JLabel lblNewLabel_2_1_1 = new JLabel("R$0,00");
		lblNewLabel_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_2_1_1.setBounds(580, 53, 205, 30);
		panel_1.add(lblNewLabel_2_1_1);
		banco.conectar();
		if (banco.estaConectado()) {
			String valor_total_lbl = String.valueOf(banco.ValorAtual());
			lblNewLabel_2_1_1.setText("R$" + valor_total_lbl);
			banco.desconectar();
		}

		JButton btnNewButton_2 = new JButton("Nova Entrada");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tela_AdicionarEntrada tela = new Tela_AdicionarEntrada();
				tela.visivel();
				frmFinanceiro.dispose();
			}
		});
		btnNewButton_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2.setBackground(Color.decode("#40988D"));
		btnNewButton_2.setFocusPainted(false);
		btnNewButton_2.setBorderPainted(false);
		btnNewButton_2.setBounds(238, 645, 114, 23);
		frmFinanceiro.getContentPane().add(btnNewButton_2);

		JButton btnNewButton_2_1 = new JButton("Excluir entrada");
		btnNewButton_2_1.setForeground(Color.WHITE);
		btnNewButton_2_1.setFocusPainted(false);
		btnNewButton_2_1.setBorderPainted(false);
		btnNewButton_2_1.setBackground(Color.decode("#D2685D"));
		btnNewButton_2_1.setBounds(905, 645, 128, 23);
		frmFinanceiro.getContentPane().add(btnNewButton_2_1);

		JButton btnNewButton_2_1_1 = new JButton("Atualizar entrada");
		btnNewButton_2_1_1.setForeground(Color.WHITE);
		btnNewButton_2_1_1.setFocusPainted(false);
		btnNewButton_2_1_1.setBorderPainted(false);
		btnNewButton_2_1_1.setBackground(Color.decode("#4E85A0"));
		btnNewButton_2_1_1.setBounds(362, 645, 157, 23);
		frmFinanceiro.getContentPane().add(btnNewButton_2_1_1);

		DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		modelo.setRowCount(0);
		banco.conectar();
		if (banco.estaConectado()) {
			try {
				ResultSet rs = banco.listarFinanceiro();
				while (rs.next()) {
					String data = rs.getString("data_fin");
					String descricao = rs.getString("descricao");
					double valor = rs.getDouble("valor");
					String tipo = rs.getString("tipo");
					String status = rs.getString("status_fin");

					modelo.addRow(new Object[] { data, descricao, String.format("R$%.2f", valor), tipo, status });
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
