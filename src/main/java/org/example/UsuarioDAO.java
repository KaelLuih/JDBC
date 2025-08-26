package org.example;

import org.example.Model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    public void inserir(String nome, String email) {
        String sql = "INSERT INTO usuarios (nome,email) VALUES (?,?)";


        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {


            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.executeUpdate();
            System.out.println("Usuario inserido com sucesso");

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }


    public boolean usuarioExiste(String nome) {
        String sql = "SELECT 1 FROM usuarios WHERE nome =?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException erro) {
            erro.printStackTrace();
            return false;
        }
    }

    public void uptade(String nome, String Novoemail) {
        String sql = "UPDATE usuarios set email = ? WHERE nome=?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, Novoemail);
            stmt.setString(2, nome);
            stmt.executeUpdate();
            System.out.println("Sistema foi atualizado com sucesso");
        } catch (SQLException erro) {
            erro.printStackTrace();
        }
    }

    public static List<Usuario> listar() {
        String sql = "SELECT id, nome, email FROM usuarios";
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                Usuario usuario = new Usuario(id, nome, email);
                usuarios.add(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;


    }
public static Usuario  ListarPorID(int id){
        String sql = "Select id, nome , email FROM usuarios WHERE id = ?";
        int newId = 0;
        String nome = "";
        String email = "";
        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()){
                newId = rs.getInt("id");
                nome = rs.getString("nome");
                email = rs.getString("email");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

            return new Usuario(newId , nome , email);
}
public static List<Usuario> ListarPorEmail(){
    String sql = "SELECT id, nome, email FROM usuarios where email like '%@email.com'";
    List<Usuario> usuarios = new ArrayList<>();

    try (Connection conn = Conexao.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id");
            String nome = rs.getString("nome");
            String email = rs.getString("email");

            Usuario usuario = new Usuario(id, nome, email);
            usuarios.add(usuario);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return usuarios;
        }

        public  static int ContarTotal(){
        String sql = "SELECT COUNT(*) AS total FROM usuarios";
        int total = 0;
        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                total = rs.getInt("total");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return total;
        }




}

