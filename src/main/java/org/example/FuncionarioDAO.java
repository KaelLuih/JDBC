package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FuncionarioDAO {


    public void inserir(String nome, String cargo, Double salario) {
        String sql = "INSERT INTO funcionarios (nome,cargo,salario) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, cargo);
            stmt.setDouble(3, salario);
            stmt.executeUpdate();
            System.out.println("Funcionario cadastrado com sucesso");

        } catch (SQLException erro) {
            erro.printStackTrace();
        }
    }

    public void UpdateSalario(String nome, Double Novosalario) {
        String sql = "UPDATE funcionarios SET salario = ? WHERE nome = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setDouble(1, Novosalario);
            stmt.setString(2, nome);
            stmt.executeUpdate();
            System.out.println("A atualização do salario fooi atualizada com sucesso");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void deletFuncionario(String nome) {
        String sql = "DELETE FROM funcionarios WHERE nome = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}