import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

class Login_gui extends JFrame {

    private JTextField emailField;
    private JPasswordField senhaField;
    private JButton loginButton;

    public Login_gui() {
        setTitle("Tela de Login");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Label e campo de email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 30, 80, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(100, 30, 200, 25);
        add(emailField);

        // Label e campo de senha
        JLabel senhaLabel = new JLabel("Senha:");
        senhaLabel.setBounds(30, 70, 80, 25);
        add(senhaLabel);

        senhaField = new JPasswordField();
        senhaField.setBounds(100, 70, 200, 25);
        add(senhaField);

        // Botão de login
        loginButton = new JButton("Login");
        loginButton.setBounds(130, 110, 80, 25);
        add(loginButton);

        // Ação do botão
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                verificarLogin();
            }
        });

        setLocationRelativeTo(null); // centraliza a tela
        setVisible(true);
    }

    // Método que verifica o login
    private void verificarLogin() {
        String email = emailField.getText();
        String senha = new String(senhaField.getPassword());

        if (email.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
        }

        try (Connection con = Conexao.getConnection()) {
            if (con == null) {
                JOptionPane.showMessageDialog(this, "Erro ao conectar ao banco de dados!");
                return;
            }

            String sql = "SELECT * FROM usuarios WHERE email=? AND senha=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, email);
            pst.setString(2, senha);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login bem-sucedido!");
            } else {
                JOptionPane.showMessageDialog(this, "Email ou senha inválidos.");
            }

            rs.close();
            pst.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro no SQL: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Login_gui();
    }
}
