import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CadastroUsuario {
    public static void main(String[] args) {

        // criando o frame
        JFrame frame = new JFrame("Cadastro de usuário");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // painel principal
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(new BoxLayout(painelPrincipal, BoxLayout.Y_AXIS));
        painelPrincipal.setBackground(new Color(45, 45, 45));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        // painel de nome
        JPanel painelNome = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel labelNome = new JLabel("Nome");
        JTextField campoNome = new JTextField();
        painelNome.setBackground(new Color(45, 45, 45));
        labelNome.setForeground(Color.WHITE);

        painelNome.add(labelNome);
        painelNome.add(campoNome);
        painelPrincipal.add(painelNome); // adicionando painel ao painel principal
        
        // painel de email
        JPanel painelEmail = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel labelEmail = new JLabel("Email");
        JTextField campoEmail = new JTextField();
        painelEmail.setBackground(new Color(45, 45, 45));
        labelEmail.setForeground(Color.WHITE);

        painelEmail.add(labelEmail);
        painelEmail.add(campoEmail);
        painelPrincipal.add(painelEmail); // adicionando painel ao painel principal

        // painel idade
        JPanel painelIdade = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel labelIdade = new JLabel("Idade");
        JTextField campoIdade = new JTextField();
        painelIdade.setBackground(new Color(45, 45, 45));
        labelIdade.setForeground(Color.WHITE);

        painelIdade.add(labelIdade);
        painelIdade.add(campoIdade);
        painelPrincipal.add(painelIdade); // adicionando painel ao painel principal

        // painel do botão
        JPanel painelBotao = new JPanel();
        JButton botaoCadastro = new JButton("Cadastrar");
        botaoCadastro.setBackground(Color.WHITE);
        botaoCadastro.setFocusPainted(false);
        painelBotao.setBackground(new Color(45, 45, 45));

        // caso o botão seja apertado, é exibido uma mensagem mostrando os dados digitados nos Text Fields
        botaoCadastro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                JOptionPane.showMessageDialog(frame, "Usuário Cadastrado: \nNome: " + campoNome.getText() + "\nEmail: " + campoEmail.getText() + "\nIdade: " + campoIdade.getText());
            }
        });

        painelBotao.add(botaoCadastro);
        painelPrincipal.add(painelBotao); // adicionando painel ao painel principal


        frame.add(painelPrincipal);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}