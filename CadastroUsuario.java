import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CadastroUsuario {
    public static void main(String[] args) {

        // criando o frame
        JFrame frame = new JFrame("Cadastro de usuário");
        frame.setSize(400, 400);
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
        //estilização
        painelNome.setBackground(new Color(45, 45, 45));
        labelNome.setForeground(Color.WHITE);
        // adicionando componentes ao painel e ao painel principal
        painelNome.add(labelNome);
        painelNome.add(campoNome);
        painelPrincipal.add(painelNome);
        


        // painel de email

        JPanel painelEmail = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel labelEmail = new JLabel("Email");
        JTextField campoEmail = new JTextField();
        //estilização
        painelEmail.setBackground(new Color(45, 45, 45));
        labelEmail.setForeground(Color.WHITE);
        // adicionando componentes ao painel e ao painel principal
        painelEmail.add(labelEmail);
        painelEmail.add(campoEmail);
        painelPrincipal.add(painelEmail);



        // painel idade

        JPanel painelIdade = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel labelIdade = new JLabel("Idade");
        JTextField campoIdade = new JTextField();
        //estilização
        painelIdade.setBackground(new Color(45, 45, 45));
        labelIdade.setForeground(Color.WHITE);
        // adicionando componentes ao painel e ao painel principal
        painelIdade.add(labelIdade);
        painelIdade.add(campoIdade);
        painelPrincipal.add(painelIdade);



        // painel de sexo

        JPanel painelSexo = new JPanel();
        JLabel labelSexo = new JLabel("Sexo");
        JRadioButton sexoMasculino = new JRadioButton("Masculino");
        JRadioButton sexoFeminino = new JRadioButton("Feminino");
        //estilização
        painelSexo.setBackground(new Color(45, 45, 45));
        sexoMasculino.setBackground(new Color(45, 45, 45));
        sexoFeminino.setBackground(new Color(45, 45, 45));
        sexoMasculino.setForeground(Color.WHITE);
        sexoFeminino.setForeground(Color.WHITE);
        labelSexo.setForeground(Color.WHITE);
         // agrupa os radio buttons para somente um poder ser selecionado
        ButtonGroup grupoSexo = new ButtonGroup();
        grupoSexo.add(sexoMasculino);
        grupoSexo.add(sexoFeminino);
        // adicionando componentes ao painel e ao painel principal
        painelSexo.add(labelSexo);
        painelSexo.add(sexoMasculino);
        painelSexo.add(sexoFeminino);
        painelPrincipal.add(painelSexo);


        
        // painel do botão de cadastro

        JPanel painelBotaoCadastro = new JPanel();
        JButton botaoCadastro = new JButton("Cadastrar");
        //estilização
        painelBotaoCadastro.setBackground(new Color(45, 45, 45));
        botaoCadastro.setBackground(new Color(76, 175, 80));
        botaoCadastro.setForeground(Color.WHITE);

        // evento caso o botão seja apertado
        botaoCadastro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                // verifica se todos os campos estão preenchidos
                if (campoNome.getText().trim().isEmpty() || campoEmail.getText().trim().isEmpty()|| campoIdade.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(frame, "Preencha todos os campos.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return; // interrompe a execução
                }

                // verifica se o nome é válido
                String nomeDigitado = campoNome.getText().trim(); // armazena o nome digitado em uma string
                if (!nomeDigitado.matches("^[A-Za-zÀ-ÿ ]{2,50}$")) {
                    JOptionPane.showMessageDialog(frame, "Nome inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return; // interrompe a execução
                }

                // verifica se o email é valido
                String emailDigitado = campoEmail.getText().trim(); // armazena o email digitado em uma string
                if (!emailDigitado.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                    JOptionPane.showMessageDialog(frame, "Email inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return; // interrompe a execução
                }

                // verifica se a idade é válida
                String idadeDigitada = campoIdade.getText().trim(); // armazena a idade digitada em uma string
                if (!idadeDigitada.matches("^\\d{1,2}$")) {
                    JOptionPane.showMessageDialog(frame, "Idade inválida.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return; // interrompe a exeucção
                }

                // armazena o sexo selecionado para mostrar no Option pane
                String sexoSelecionado = "";
                if (sexoMasculino.isSelected()) {
                    sexoSelecionado = "Masculino";
                } 
                else if(sexoFeminino.isSelected()) {
                    sexoSelecionado = "Feminino";
                }

                // caso todos os campos estejam preenchidos, é exibido uma mensagem mostrando os dados digitados nos Text Fields
                JOptionPane.showMessageDialog(frame, "Usuário Cadastrado: \nNome: " + campoNome.getText() + "\nEmail: " + campoEmail.getText() + "\nIdade: " + campoIdade.getText() + "\nSexo: " + sexoSelecionado);
            }
        });

        // adicionando componentes ao painel e ao painel principal
        painelBotaoCadastro.add(botaoCadastro);
        painelPrincipal.add(painelBotaoCadastro);



        // painel do botão de limpar dados

        JPanel painelBotaoLimpar = new JPanel();
        JButton botaoLimpar = new JButton("Limpar dados");
        //estilização
        botaoLimpar.setBackground(Color.WHITE);
        painelBotaoLimpar.setBackground(new Color(45,45,45));

        // evento caso o botão seja apertado
        botaoLimpar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent evento){
                // limpa o que estava digitado/selecionado
                campoNome.setText("");
                campoEmail.setText("");
                campoIdade.setText("");
                grupoSexo.clearSelection();
            }
        });

        // adicionando componentes ao painel e ao painel principal
        painelBotaoLimpar.add(botaoLimpar);
        painelPrincipal.add(painelBotaoLimpar);
        


        frame.add(painelPrincipal); // adiciona o painel principal ao frame
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}