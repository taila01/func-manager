package sistema_gerenciamentofun;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TelaDepartamento extends JFrame {
    private JTextField tfCdDepartamento, tfNomeDepartamento;
    private static List<Departamento> listaDepartamentos = new ArrayList<>(); // Lista para armazenar departamentos

    public TelaDepartamento() {
        setTitle("Cadastrar Departamento");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha a tela sem sair do programa

        // Criando os campos de texto e labels
        JLabel lblCdDepartamento = new JLabel("Código do Departamento:");
        tfCdDepartamento = new JTextField(20);

        JLabel lblNomeDepartamento = new JLabel("Nome do Departamento:");
        tfNomeDepartamento = new JTextField(20);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnVerDepartamentos = new JButton("Ver Departamentos");

        // Definindo layout
        setLayout(new GridLayout(4, 2));
        add(lblCdDepartamento); add(tfCdDepartamento);
        add(lblNomeDepartamento); add(tfNomeDepartamento);
        add(new JLabel()); add(btnCadastrar);
        add(new JLabel()); add(btnVerDepartamentos);

        // Ação do botão de cadastrar
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Departamento departamento = new Departamento();
                    departamento.setCodigoDepartamento(Integer.parseInt(tfCdDepartamento.getText()));
                    departamento.setNomeDepartamento(tfNomeDepartamento.getText());

                    // Adiciona o departamento à lista
                    listaDepartamentos.add(departamento);
                    
                    JOptionPane.showMessageDialog(null, "Departamento cadastrado com sucesso!");


                    // Exibe mensagem de sucesso
                    JOptionPane.showMessageDialog(null, "Departamento cadastrado com sucesso!");

                    // Limpa os campos de texto
                    tfCdDepartamento.setText("");
                    tfNomeDepartamento.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Erro: Verifique os campos numéricos.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Ação do botão para ver os departamentos cadastrados
        btnVerDepartamentos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (listaDepartamentos.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nenhum departamento cadastrado.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Departamento dep : listaDepartamentos) {
                        sb.append("Código: ").append(dep.getCodigoDepartamento()).append("\n");
                        sb.append("Nome: ").append(dep.getNomeDepartamento()).append("\n\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString(), "Departamentos Cadastrados", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
    }
}

// Classe exemplo de Departamento para compilar o código corretamente
class Departamento {
    private int codigoDepartamento;
    private String nomeDepartamento;

    public int getCodigoDepartamento() { return codigoDepartamento; }
    public void setCodigoDepartamento(int codigoDepartamento) { this.codigoDepartamento = codigoDepartamento; }

    public String getNomeDepartamento() { return nomeDepartamento; }
    public void setNomeDepartamento(String nomeDepartamento) { this.nomeDepartamento = nomeDepartamento; }
}
