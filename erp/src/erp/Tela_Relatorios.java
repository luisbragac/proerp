package erp;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JComboBox;

public class Tela_Relatorios {

	private JFrame frmRelatrios;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela_Relatorios window = new Tela_Relatorios();
					window.frmRelatrios.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Tela_Relatorios() {
		initialize();
	}
	public void visivel() {
		Tela_Relatorios window = new Tela_Relatorios();
		window.frmRelatrios.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmRelatrios = new JFrame();
		frmRelatrios.getContentPane().setBackground(Color.decode("#232830"));
		frmRelatrios.setResizable(false);
		frmRelatrios.setTitle("Relatórios");
		frmRelatrios.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.decode("#1A313B"));
		panel.setBounds(0, 0, 228, 615);
		frmRelatrios.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lbl_nome = new JLabel("ProERP");
		lbl_nome.setIcon(new ImageIcon(Tela_Relatorios.class.getResource("/img/settings_62dp_FFFFFF_FILL1_wght400_GRAD0_opsz48.png")));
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
				frmRelatrios.dispose();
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
		btnDashboard.setIcon(new ImageIcon(Tela_Relatorios.class.getResource("/img/home_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmRelatrios.dispose();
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
		btnProdutos.setIcon(new ImageIcon(Tela_Relatorios.class.getResource("/img/package_2_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmRelatrios.dispose();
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
		btnVendas.setIcon(new ImageIcon(Tela_Relatorios.class.getResource("/img/attach_money_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmRelatrios.dispose();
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
		btnFinanceiro.setIcon(new ImageIcon(Tela_Relatorios.class.getResource("/img/bar_chart_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnFinanceiro.setHorizontalAlignment(SwingConstants.LEFT);
		btnFinanceiro.setForeground(Color.WHITE);
		btnFinanceiro.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnFinanceiro.setFocusPainted(false);
		btnFinanceiro.setBorderPainted(false);
		btnFinanceiro.setBackground(new Color(26, 49, 59));
		btnFinanceiro.setBounds(0, 299, 228, 46);
		panel.add(btnFinanceiro);
		
		JButton btnRelatorio = new JButton("Relatórios");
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
		btnRelatorio.setIcon(new ImageIcon(Tela_Relatorios.class.getResource("/img/assignment_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
				frmRelatrios.dispose();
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
		btnSair.setIcon(new ImageIcon(Tela_Relatorios.class.getResource("/img/login_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
		btnSair.setHorizontalAlignment(SwingConstants.LEFT);
		btnSair.setForeground(Color.WHITE);
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnSair.setFocusPainted(false);
		btnSair.setBorderPainted(false);
		btnSair.setBackground(new Color(26, 49, 59));
		btnSair.setBounds(0, 558, 228, 46);
		panel.add(btnSair);
		
		JLabel lblNewLabel = new JLabel("Relatórios");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(274, 11, 216, 45);
		frmRelatrios.getContentPane().add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.decode("#1F4954"));
		panel_1.setBounds(262, 78, 248, 78);
		frmRelatrios.getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Tipo de Relatório");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setBounds(10, 11, 151, 23);
		panel_1.add(lblNewLabel_1);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(10, 45, 196, 22);
		panel_1.add(comboBox);
		
		JPanel panel_1_1 = new JPanel();
		panel_1_1.setLayout(null);
		panel_1_1.setBackground(new Color(31, 73, 84));
		panel_1_1.setBounds(581, 78, 381, 78);
		frmRelatrios.getContentPane().add(panel_1_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Período");
		lblNewLabel_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(10, 11, 151, 23);
		panel_1_1.add(lblNewLabel_1_1);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setBounds(10, 45, 151, 22);
		panel_1_1.add(comboBox_1);
		
		JButton btnNewButton = new JButton("Gerar Relatório");
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.setBounds(228, 45, 143, 23);
		btnNewButton.setFocusPainted(false);
		btnNewButton.setBorderPainted(false);
		panel_1_1.add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("AQUI VAI FICAR UM GRÁFICO (O RELATÓRIO)");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 34));
		lblNewLabel_2.setBounds(274, 265, 743, 208);
		frmRelatrios.getContentPane().add(lblNewLabel_2);
		
		JButton btnNewButton_1 = new JButton("Exportar pdf ");
		btnNewButton_1.setBounds(274, 549, 148, 23);
		frmRelatrios.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Exportar csv");
		btnNewButton_1_1.setBounds(492, 549, 148, 23);
		frmRelatrios.getContentPane().add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("Imprimir");
		btnNewButton_1_1_1.setBounds(721, 549, 148, 23);
		frmRelatrios.getContentPane().add(btnNewButton_1_1_1);
		
		frmRelatrios.setBounds(100, 100, 1059, 654);
		frmRelatrios.setLocationRelativeTo(null);
		frmRelatrios.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
	}
}
