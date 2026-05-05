package Banco;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class TelaLogin extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private JTextField txtUsuario;
	private JPasswordField txtSenha;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				TelaLogin frame = new TelaLogin();
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public TelaLogin() {
		setTitle("Banco Master - Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 360, 230);

		JLabel lblTitulo = new JLabel("Banco Master");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));

		JLabel lblUsuario = new JLabel("Usuario:");
		txtUsuario = new JTextField("admin");

		JLabel lblSenha = new JLabel("Senha:");
		txtSenha = new JPasswordField("admin");

		JButton btnEntrar = new JButton("Entrar");
		btnEntrar.addActionListener(e -> autenticar());

		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(e -> System.exit(0));

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);

		// WindowBuilder GroupLayout
		javax.swing.GroupLayout contentPaneLayout = new javax.swing.GroupLayout(contentPane);
		contentPane.setLayout(contentPaneLayout);
		contentPaneLayout.setHorizontalGroup(contentPaneLayout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(contentPaneLayout.createSequentialGroup().addGap(20, 20, 20)
						.addGroup(contentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addGroup(contentPaneLayout.createSequentialGroup()
										.addGroup(contentPaneLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
												.addComponent(lblUsuario).addComponent(lblSenha))
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
										.addGroup(contentPaneLayout
												.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
												.addComponent(txtSenha).addComponent(txtUsuario,
														javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
										.addGap(0, 0, Short.MAX_VALUE))
								.addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
										contentPaneLayout.createSequentialGroup().addGap(0, 91, Short.MAX_VALUE)
												.addComponent(btnEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 95,
														javax.swing.GroupLayout.PREFERRED_SIZE)
												.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
												.addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 95,
														javax.swing.GroupLayout.PREFERRED_SIZE)))
						.addGap(20, 20, 20)));
		contentPaneLayout.setVerticalGroup(contentPaneLayout
				.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(contentPaneLayout.createSequentialGroup().addContainerGap().addComponent(lblTitulo)
						.addGap(29, 29, 29)
						.addGroup(contentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(lblUsuario).addComponent(txtUsuario,
										javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
										javax.swing.GroupLayout.PREFERRED_SIZE))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addGroup(contentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(lblSenha).addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
						.addGap(18, 18, 18)
						.addGroup(contentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(btnEntrar).addComponent(btnSair))
						.addContainerGap(33, Short.MAX_VALUE)));
	}

	private void autenticar() {
		String usuario = txtUsuario.getText() == null ? "" : txtUsuario.getText().trim();
		String senha = String.valueOf(txtSenha.getPassword());

		if ("admin".equals(usuario) && "admin".equals(senha)) {
			TelaCaixa telaCaixa = new TelaCaixa();
			telaCaixa.setLocationRelativeTo(null);
			telaCaixa.setVisible(true);
			dispose();
		} else {
			JOptionPane.showMessageDialog(this, "Usuario ou senha invalidos.");
		}
	}
}
