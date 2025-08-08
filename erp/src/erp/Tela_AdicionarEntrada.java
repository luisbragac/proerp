package erp;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela_AdicionarEntrada {

	private JFrame frmAdicionarEntrada;
	private JTextField txt_descricao;
	private JTextField txt_valor;
	private JComboBox cb_tipo;
	private JTextField txt_data;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela_AdicionarEntrada window = new Tela_AdicionarEntrada();
					window.frmAdicionarEntrada.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Tela_AdicionarEntrada() {
		initialize();
	}
	
	public void visivel() {
		Tela_AdicionarEntrada window = new Tela_AdicionarEntrada();
		window.frmAdicionarEntrada.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmAdicionarEntrada = new JFrame();
		frmAdicionarEntrada.setTitle("Adicionar Entrada");
		frmAdicionarEntrada.getContentPane().setBackground(Color.decode("#232830"));
		frmAdicionarEntrada.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Adicionar Entrada");
		lblNewLabel.setBounds(0, 11, 542, 40);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setForeground(new Color(255, 255, 255));
		frmAdicionarEntrada.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Descrição");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1.setBounds(10, 62, 98, 24);
		frmAdicionarEntrada.getContentPane().add(lblNewLabel_1);
		
		txt_descricao = new JTextField();
		txt_descricao.setBackground(new Color(255, 255, 255));
		txt_descricao.setBounds(110, 66, 422, 20);
		frmAdicionarEntrada.getContentPane().add(txt_descricao);
		txt_descricao.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Valor");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1.setBounds(86, 113, 65, 24);
		frmAdicionarEntrada.getContentPane().add(lblNewLabel_1_1);
		
		txt_valor = new JTextField();
		txt_valor.setBackground(new Color(255, 255, 255));
		txt_valor.setColumns(10);
		txt_valor.setBounds(161, 119, 79, 20);
		frmAdicionarEntrada.getContentPane().add(txt_valor);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Data");
		lblNewLabel_1_1_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1.setBounds(300, 113, 65, 24);
		frmAdicionarEntrada.getContentPane().add(lblNewLabel_1_1_1);
		
		cb_tipo = new JComboBox();
		cb_tipo.setBackground(new Color(255, 255, 255));
		cb_tipo.setModel(new DefaultComboBoxModel(new String[] {"Entrada", "Saída"}));
		cb_tipo.setBounds(375, 175, 79, 20);
		frmAdicionarEntrada.getContentPane().add(cb_tipo);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Status");
		lblNewLabel_1_1_1_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_1.setBounds(86, 163, 65, 24);
		frmAdicionarEntrada.getContentPane().add(lblNewLabel_1_1_1_1);
		
		JComboBox cb_status = new JComboBox();
		cb_status.setBackground(new Color(255, 255, 255));
		cb_status.setModel(new DefaultComboBoxModel(new String[] {"Pago", "Não pago", "Pendente"}));
		cb_status.setBounds(161, 169, 79, 20);
		frmAdicionarEntrada.getContentPane().add(cb_status);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("Tipo");
		lblNewLabel_1_1_1_1_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1_1_1_1_1.setForeground(Color.WHITE);
		lblNewLabel_1_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_1_1.setBounds(300, 169, 65, 24);
		frmAdicionarEntrada.getContentPane().add(lblNewLabel_1_1_1_1_1);
		
		txt_data = new JTextField();
		txt_data.setBackground(new Color(255, 255, 255));
		txt_data.setColumns(10);
		txt_data.setBounds(375, 119, 79, 20);
		frmAdicionarEntrada.getContentPane().add(txt_data);
		
		JButton btnNewButton = new JButton("Adicionar ");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String descrição = txt_descricao.getText();
				double valor = Double.parseDouble(txt_valor.getText());
				String data = txt_data.getText();
				String status = (String) cb_status.getSelectedItem();
				String tipo = (String) cb_tipo.getSelectedItem();
				
				bancodedados banco = new bancodedados();
				banco.conectar();
				if(banco.estaConectado()) {
					banco.cadastrarentrada(data, descrição, valor, tipo, status);
				}
				banco.desconectar();
				Tela_Financeiro tela = new Tela_Financeiro();
				tela.visivel();
				frmAdicionarEntrada.dispose();
			}
		});
		btnNewButton.setBackground(Color.decode("#40988D"));
		btnNewButton.setFocusPainted(false);
		btnNewButton.setBorderPainted(false);
		btnNewButton.setBounds(10, 337, 120, 23);
		frmAdicionarEntrada.getContentPane().add(btnNewButton);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Tela_Financeiro tela = new Tela_Financeiro();
				tela.visivel();
				frmAdicionarEntrada.dispose();
			}
		});
		btnCancelar.setBackground(Color.decode("#DF6F65"));
		btnCancelar.setBorderPainted(false);
		btnCancelar.setFocusPainted(false);
		btnCancelar.setBounds(412, 337, 120, 23);
		frmAdicionarEntrada.getContentPane().add(btnCancelar);
		frmAdicionarEntrada.setBounds(100, 100, 558, 410);
		frmAdicionarEntrada.setLocationRelativeTo(null);
		frmAdicionarEntrada.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
