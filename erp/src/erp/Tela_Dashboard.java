package erp;

import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.text.DecimalFormat;

public class Tela_Dashboard {

    private JFrame frmDashboard;
    private JLabel lblTotalVendasHoje;
    private JLabel lblTotal; // Para "Produtos em Estoque"
    private JLabel lblEstoqueBaixo; // Para "Produtos em Estoque Baixo"

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Tela_Dashboard window = new Tela_Dashboard();
                    window.frmDashboard.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public Tela_Dashboard() {
        initialize();
    }

    public void visivel() {
        Tela_Dashboard window = new Tela_Dashboard();
        window.frmDashboard.setVisible(true);
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {

        frmDashboard = new JFrame();
        frmDashboard.setResizable(false);
        frmDashboard.setLocationRelativeTo(null);
        frmDashboard.setTitle("Dashboard");
        frmDashboard.getContentPane().setBackground(Color.decode("#232830"));
        frmDashboard.getContentPane().setLayout(null);

        JPanel panel = new JPanel();
        panel.setBackground(Color.decode("#1A313B"));
        panel.setBounds(0, 0, 228, 615);
        frmDashboard.getContentPane().add(panel);
        panel.setLayout(null);

        JLabel lbl_nome = new JLabel("ProERP");
        lbl_nome.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/settings_62dp_FFFFFF_FILL1_wght400_GRAD0_opsz48.png")));
        lbl_nome.setFont(new Font("Tahoma", Font.PLAIN, 30));
        lbl_nome.setForeground(new Color(255, 255, 255));
        lbl_nome.setBounds(0, 38, 228, 58);
        lbl_nome.setIconTextGap(25);
        panel.add(lbl_nome);

        JButton btnDashboard = new JButton("Dashboard");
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
        btnDashboard.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/home_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
                frmDashboard.dispose();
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
        btnProdutos.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/package_2_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
                frmDashboard.dispose();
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
        btnVendas.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/attach_money_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
                frmDashboard.dispose();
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
        btnFinanceiro.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/bar_chart_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
                frmDashboard.dispose();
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
        btnRelatorio.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/assignment_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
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
                frmDashboard.dispose();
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
        btnSair.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/login_32dp_FFFFFF_FILL0_wght400_GRAD0_opsz40.png")));
        btnSair.setHorizontalAlignment(SwingConstants.LEFT);
        btnSair.setForeground(Color.WHITE);
        btnSair.setFont(new Font("Tahoma", Font.PLAIN, 20));
        btnSair.setFocusPainted(false);
        btnSair.setBorderPainted(false);
        btnSair.setBackground(new Color(26, 49, 59));
        btnSair.setBounds(0, 558, 228, 46);
        panel.add(btnSair);

        JLabel lblNewLabel = new JLabel("Dashboard");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40));
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setBounds(274, 11, 216, 45);
        frmDashboard.getContentPane().add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Bem vindo, usuário!");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
        lblNewLabel_1.setForeground(new Color(255, 255, 255));
        lblNewLabel_1.setBounds(274, 86, 759, 45);
        frmDashboard.getContentPane().add(lblNewLabel_1);

        JPanel panel_1 = new JPanel();
        panel_1.setBounds(274, 168, 349, 87);
        frmDashboard.getContentPane().add(panel_1);
        panel_1.setLayout(null);

        JLabel lblNewLabel_2 = new JLabel("Produtos em Estoque:");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_2.setBounds(91, 11, 237, 29);
        panel_1.add(lblNewLabel_2);

        lblTotal = new JLabel("0"); // Label para o total de produtos em estoque
        lblTotal.setFont(new Font("Tahoma", Font.PLAIN, 25));
        lblTotal.setBounds(91, 40, 100, 25);
        panel_1.add(lblTotal);

        JLabel lblNewLabel_4 = new JLabel("");
        lblNewLabel_4.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/package_2_64dp_2B5E73_FILL0_wght400_GRAD0_opsz48.png")));
        lblNewLabel_4.setBounds(10, 11, 71, 65);
        panel_1.add(lblNewLabel_4);


        JPanel panel_1_1 = new JPanel();
        panel_1_1.setBounds(663, 168, 349, 87);
        frmDashboard.getContentPane().add(panel_1_1);
        panel_1_1.setLayout(null);

        JLabel lblNewLabel_2_1 = new JLabel("Total em Caixa Hoje:");
        lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_2_1.setBounds(102, 11, 237, 29);
        panel_1_1.add(lblNewLabel_2_1);

        lblTotalVendasHoje = new JLabel("R$0,00"); // Label para o total de vendas do dia
        lblTotalVendasHoje.setFont(new Font("Tahoma", Font.PLAIN, 25));
        lblTotalVendasHoje.setBounds(102, 39, 237, 25);
        panel_1_1.add(lblTotalVendasHoje);

        JLabel lblNewLabel_4_1 = new JLabel("");
        lblNewLabel_4_1.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/money_bag_64dp_2B5E73_FILL0_wght400_GRAD0_opsz48.png")));
        lblNewLabel_4_1.setBounds(10, 11, 71, 65);
        panel_1_1.add(lblNewLabel_4_1);

        JPanel panel_1_2 = new JPanel();
        panel_1_2.setBounds(274, 320, 349, 87);
        frmDashboard.getContentPane().add(panel_1_2);
        panel_1_2.setLayout(null);

        JLabel lblNewLabel_2_2 = new JLabel("Vendas do Mês:");
        lblNewLabel_2_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_2_2.setBounds(102, 11, 237, 29);
        panel_1_2.add(lblNewLabel_2_2);

        JLabel lblNewLabel_3_2 = new JLabel("500"); // Exemplo para vendas do mês
        lblNewLabel_3_2.setFont(new Font("Tahoma", Font.PLAIN, 25));
        lblNewLabel_3_2.setBounds(102, 37, 100, 25);
        panel_1_2.add(lblNewLabel_3_2);

        JLabel lblNewLabel_4_1_1 = new JLabel("");
        lblNewLabel_4_1_1.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/finance_mode_64dp_2B5E73_FILL0_wght400_GRAD0_opsz48.png")));
        lblNewLabel_4_1_1.setBounds(10, 11, 71, 65);
        panel_1_2.add(lblNewLabel_4_1_1);

        JPanel panel_1_3 = new JPanel();
        panel_1_3.setBounds(663, 320, 349, 87);
        frmDashboard.getContentPane().add(panel_1_3);
        panel_1_3.setLayout(null);

        JLabel lblNewLabel_2_2_1 = new JLabel("Produtos em Estoque Baixo:");
        lblNewLabel_2_2_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel_2_2_1.setBounds(91, 10, 267, 29);
        panel_1_3.add(lblNewLabel_2_2_1);

        // AQUI: Label para a quantidade de produtos com estoque baixo
        lblEstoqueBaixo = new JLabel("0"); // Inicialize com 0
        lblEstoqueBaixo.setFont(new Font("Tahoma", Font.PLAIN, 25));
        lblEstoqueBaixo.setBounds(91, 37, 237, 25);
        panel_1_3.add(lblEstoqueBaixo);

        JLabel lblNewLabel_4_1_1_1 = new JLabel("");
        lblNewLabel_4_1_1_1.setIcon(new ImageIcon(Tela_Dashboard.class.getResource("/img/warning_64dp_ECB576_FILL0_wght400_GRAD0_opsz48.png")));
        lblNewLabel_4_1_1_1.setBounds(10, 10, 71, 65);
        panel_1_3.add(lblNewLabel_4_1_1_1);

        JLabel lblNewLabel_1_1 = new JLabel("Gráfico de vendas mensais");
        lblNewLabel_1_1.setForeground(Color.WHITE);
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
        lblNewLabel_1_1.setBounds(274, 436, 759, 45);
        frmDashboard.getContentPane().add(lblNewLabel_1_1);
        frmDashboard.setBounds(100, 100, 1059, 654);
        frmDashboard.setLocationRelativeTo(null);
        frmDashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- Lógica para buscar e exibir dados ---
        bancodedados bd = new bancodedados();
        bd.conectar(); // Conecta ao banco de dados

        // 1. Atualizar Produtos em Estoque Total
        int totalEstoque = bd.pesquisar_estoque2();
        System.out.println("Produtos em estoque (total): " + totalEstoque);
        lblTotal.setText(String.valueOf(totalEstoque));

        // 2. Atualizar Total em Caixa Hoje
        LocalDate dataAtual = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Ajuste para o formato da sua coluna 'data_venda'
        String dataFormatada = dataAtual.format(formatter);

        double totalVendasHoje = bd.somarVendasDoDia(dataFormatada);
        DecimalFormat df = new DecimalFormat("R$ #,##0.00");
        lblTotalVendasHoje.setText(df.format(totalVendasHoje));
        System.out.println("Total de vendas hoje (" + dataFormatada + "): " + df.format(totalVendasHoje));

        // 3. Atualizar Produtos em Estoque Baixo
        int limiteEstoqueBaixo = 10; // Defina seu limite aqui
        int produtosComEstoqueBaixo = bd.contarProdutosEstoqueBaixo(limiteEstoqueBaixo);
        lblEstoqueBaixo.setText(String.valueOf(produtosComEstoqueBaixo));
        System.out.println("Produtos com estoque abaixo de " + limiteEstoqueBaixo + ": " + produtosComEstoqueBaixo);
        // 

        bd.desconectar(); // Desconecta do banco de dados ao finalizar as operações
    }
}