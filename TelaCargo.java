package sistema_gerenciamentofun;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TelaCargo extends JFrame {
    private JTextField tfCodCargo, tfNomeCargo;
    private JTextArea taExibirDados;  // Área para exibir os dados
    private static List<Cargo> listaCargos = new ArrayList<>(); // Lista para armazenar cargos

    public TelaCargo() {
        setTitle("Cadastrar Cargo");
        setSize(400, 300);  // Aumentei o tamanho da janela para caber o JTextArea
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblCodCargo = new JLabel("Código do Cargo:");
        tfCodCargo = new JTextField(20);

        JLabel lblNomeCargo = new JLabel("Nome do Cargo:");
        tfNomeCargo = new JTextField(20);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnVerCargos = new JButton("Ver Cargos");

        // Área de exibição dos dados
        taExibirDados = new JTextArea(5, 30);
        taExibirDados.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taExibirDados);  // Adiciona rolagem se necessário

        setLayout(new GridLayout(5, 2));  // Aumentei para 5 linhas para adicionar o botão "Ver Cargos"
        add(lblCodCargo); add(tfCodCargo);
        add(lblNomeCargo); add(tfNomeCargo);
        add(new JLabel()); add(btnCadastrar);
        add(new JLabel()); add(btnVerCargos);
        add(new JLabel("Dados Cadastrados:")); add(scrollPane);

        // Ação do botão Cadastrar
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Cria um novo cargo e adiciona à lista
                try {
                    Cargo cargo = new Cargo();
                    cargo.setCodigoCargo(Integer.parseInt(tfCodCargo.getText()));
                    cargo.setNomeCargo(tfNomeCargo.getText());

                    // Adiciona o cargo à lista
                    listaCargos.add(cargo);

                    // Limpa os campos de texto
                    tfCodCargo.setText("");
                    tfNomeCargo.setText("");

                    JOptionPane.showMessageDialog(null, "Cargo cadastrado com sucesso!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Erro: Verifique os campos numéricos.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Ação do botão Ver Cargos
        btnVerCargos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (listaCargos.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nenhum cargo cadastrado.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Cargo cargo : listaCargos) {
                        sb.append("Código: ").append(cargo.getCodigoCargo()).append("\n");
                        sb.append("Nome: ").append(cargo.getNomeCargo()).append("\n\n");
                    }
                    taExibirDados.setText(sb.toString()); // Exibe os cargos no JTextArea
                }
            }
        });
    }

    public static void main(String[] args) {
        new TelaCargo().setVisible(true);
    }
}

// Classe exemplo de Cargo para compilar o código corretamente
class Cargo {
    private int codigoCargo;
    private String nomeCargo;

    public int getCodigoCargo() { return codigoCargo; }
    public void setCodigoCargo(int codigoCargo) { this.codigoCargo = codigoCargo; }

    public String getNomeCargo() { return nomeCargo; }
    public void setNomeCargo(String nomeCargo) { this.nomeCargo = nomeCargo; }
}
