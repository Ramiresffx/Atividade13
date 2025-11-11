package banco_certo;

import java.sql.*;

public class Banco_Certo {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/meubanco";
        String usuario = "root";
        String senha = "";

        String sql = "INSERT INTO produtos (nome, preco) VALUES (?, ?)";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, "Teclado");
            ps.setDouble(2, 150.00);
            ps.executeUpdate();

            ps.setString(1, "Mouse");
            ps.setDouble(2, 80.00);
            ps.executeUpdate();

            ps.setString(1, "Monitor");
            ps.setDouble(2, 600.00);
            ps.executeUpdate();

            System.out.println("Registros inseridos com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao acessar o banco: " + e.getMessage());
        }
    }
    
}
