package org.example.Model;

import java.sql.*;

public class ConexaoBD {
    // variável para criar as requisições do banco de dados
    private static String query;

    public static Connection getConexao() {
        try {
            final String url = "jdbc:mysql://localhost/alunos";
            final String user = "root";
            final String senha = "P@$$w0rd";

            // h2 (exemplo, não usado atualmente)
            final String urlH2 = "jdbc:h2:~/alunos";
            final String userH2 = "";
            final String senhaH2 = "";

            return DriverManager.getConnection(url, user, senha);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void createTable() {
        query = "CREATE TABLE IF NOT EXISTS pessoas (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "nome VARCHAR(255))";

        try (Connection conn = getConexao();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.execute();
            System.out.println("Tabela criada com sucesso");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Falha em criar a tabela");
        }
    }

    public static boolean inserirDados(String nome) {
        query = "INSERT INTO pessoas (nome) VALUES (?)";
        try (Connection conn = getConexao();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, nome);
            stmt.executeUpdate();
            System.out.println("Dado salvo com sucesso");
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Nenhum dado foi inserido");
            return false;
        }
    }

    public static ResultSet buscarDB() throws SQLException {
        query = "SELECT * FROM pessoas";
        Connection conn = getConexao();
        if (conn == null) {
            throw new SQLException("Falha na conexão com o banco");
        }
        Statement stmt = conn.createStatement();
        // Observação: quem chamar este método deve fechar o ResultSet, Statement e Connection
        return stmt.executeQuery(query);
    }
}
