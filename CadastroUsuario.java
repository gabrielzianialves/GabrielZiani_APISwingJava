import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

public class CadastroUsuario {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cadastro de usuário");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelNome = new JLabel("Nome");
        JTextField campoNome = new JTextField(40);
        frame.add(labelNome);
        frame.add(campoNome);

        JLabel labelEmail = new JLabel("Email");
        JTextField campoEmail = new JTextField(40);
        frame.add(labelEmail);
        frame.add(campoEmail);

        JLabel labelSenha = new JLabel("Senha");
        JTextField campoIdade = new JTextField(2);
        frame.add(labelSenha);
        frame.add(campoIdade);

        JButton botao = new JButton("Cadastrar");
        frame.add(botao);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}