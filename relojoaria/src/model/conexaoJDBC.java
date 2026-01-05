package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexaoJDBC {
    private Connection conexao;

    public Connection getConexao() {
        return conexao;
    }

    public void conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Certifique-se de que o nome do banco 'pi' e a senha estão corretos
            conexao = DriverManager.getConnection("jdbc:mysql://localhost/pi", "root", "Adryano_2205");
            System.out.println("Conectado com sucesso ao MySQL.");
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
        }
    }

    public void desconectar() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
        } catch (SQLException se) {
            System.out.println("Erro ao desconectar: " + se.getMessage());
        }
    }
}