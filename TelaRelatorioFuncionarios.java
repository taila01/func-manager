package sistema_gerenciamentofun;

import javax.swing.*;
import java.awt.*;

class TelaRelatorioFuncionarios extends JFrame {
    public TelaRelatorioFuncionarios() {
        setTitle("Relatório de Funcionários");
        setSize(600, 400);
        setLocationRelativeTo(null); // Para centralizar a janela
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Definindo as colunas que queremos mostrar
        String[] colunas = {"Nome", "CPF", "Data de Nascimento", "Salário", "Ano"};

        // Dados fictícios de exemplo para os funcionários
        Object[][] dados = {
            {"João Silva", "123.456.789-00", "01/01/1980", "R$ 3.000,00", "2024"},
            {"Maria Oliveira", "234.567.890-11", "15/03/1990", "R$ 4.500,00", "2024"},
            {"Caroline", "50628671857", "15/05/2005", "R$ 2.000,00", "2024"},
            {"Taila", "49361654845", "22/12/2004", "R$ 2.000,00", "2024"}
        };

        // Criando a tabela para exibir os dados
        JTable tabelaFuncionarios = new JTable(dados, colunas);
        
        // Adicionando a tabela dentro de um JScrollPane para permitir rolagem
        JScrollPane scrollPane = new JScrollPane(tabelaFuncionarios);

        // Adicionando o JScrollPane no centro da tela
        add(scrollPane, BorderLayout.CENTER);
    }
}
