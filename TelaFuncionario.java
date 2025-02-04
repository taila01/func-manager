package sistema_gerenciamentofun;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TelaFuncionario extends JFrame {
    private JTextField tfNome, tfCpf, tfDtNascimento, tfSalario, tfAno;
    private static List<Funcionarios> listaFuncionarios = new ArrayList<>(); // Lista para armazenar funcionários

    public TelaFuncionario() {
        setTitle("Cadastrar Funcionário");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha a tela sem sair do programa

        // Criando os campos de texto e labels
        JLabel lblNome = new JLabel("Nome:");
        tfNome = new JTextField(20);

        JLabel lblCpf = new JLabel("CPF:");
        tfCpf = new JTextField(20);

        JLabel lblDtNascimento = new JLabel("Data Nascimento:");
        tfDtNascimento = new JTextField(20);

        JLabel lblSalario = new JLabel("Salário:");
        tfSalario = new JTextField(20);

        JLabel lblAno = new JLabel("Ano:");
        tfAno = new JTextField(20);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnVerFuncionarios = new JButton("Ver Funcionários");

        // Definindo layout
        setLayout(new GridLayout(7, 2));
        add(lblNome); add(tfNome);
        add(lblCpf); add(tfCpf);
        add(lblDtNascimento); add(tfDtNascimento);
        add(lblSalario); add(tfSalario);
        add(lblAno); add(tfAno);
        add(new JLabel()); add(btnCadastrar);
        add(new JLabel()); add(btnVerFuncionarios);

        // Ação do botão de cadastrar
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Funcionarios funcionario = new Funcionarios();
                    funcionario.setNome(tfNome.getText());
                    funcionario.setCpf(Integer.parseInt(tfCpf.getText()));
                    funcionario.setDtNascimento(tfDtNascimento.getText());
                    funcionario.setSalario(Double.parseDouble(tfSalario.getText()));
                    funcionario.setAno(Integer.parseInt(tfAno.getText()));

                    // Adiciona o funcionário à lista
                    listaFuncionarios.add(funcionario);

                    // Exibe mensagem de sucesso
                    JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");

                    // Limpa os campos de texto
                    tfNome.setText("");
                    tfCpf.setText("");
                    tfDtNascimento.setText("");
                    tfSalario.setText("");
                    tfAno.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Erro: Verifique os campos numéricos.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Ação do botão para ver os funcionários cadastrados
        btnVerFuncionarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (listaFuncionarios.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nenhum funcionário cadastrado.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Funcionarios func : listaFuncionarios) {
                        sb.append("Nome: ").append(func.getNome()).append("\n");
                        sb.append("CPF: ").append(func.getCpf()).append("\n");
                        sb.append("Data de Nascimento: ").append(func.getDtNascimento()).append("\n");
                        sb.append("Salário: ").append(func.getSalario()).append("\n");
                        sb.append("Ano: ").append(func.getAno()).append("\n\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString(), "Funcionários Cadastrados", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
    }
}
