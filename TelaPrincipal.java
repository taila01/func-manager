package sistema_gerenciamentofun;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal() {
        setTitle("Sistema de Gestão de Funcionários");
        setSize(400, 300);
        setLocationRelativeTo(null); // Para centralizar a janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Criação de botões
        JButton btnCadastrarFuncionario = new JButton("Cadastrar Funcionário");
        JButton btnCadastrarDepartamento = new JButton("Cadastrar Departamento");
        JButton btnCadastrarCargo = new JButton("Cadastrar Cargo");
        JButton btnRelatorio = new JButton("Relatório");  // Botão de Relatório

        // Painel para os botões
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1));  // Alterei para 4 linhas para incluir o botão de relatório
        panel.add(btnCadastrarFuncionario);
        panel.add(btnCadastrarDepartamento);
        panel.add(btnCadastrarCargo);
        panel.add(btnRelatorio);  // Adicionando o botão de relatório

        // Ação dos botões
        btnCadastrarFuncionario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaFuncionario().setVisible(true);
            }
        });

        btnCadastrarDepartamento.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaDepartamento().setVisible(true);
            }
        });

        btnCadastrarCargo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaCargo().setVisible(true);
            }
        });

        // Ação do botão de relatório
        btnRelatorio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaRelatorioFuncionarios().setVisible(true);  // Abre a tela de relatório de funcionários
            }
        });

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
