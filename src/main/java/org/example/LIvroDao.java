package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class LIvroDao {
    public void inserir (String titulo,String autor, int ano_publicacao ){
        String sql = "INSERT INTO livros (titulo,autor,ano_publicacao) VALUES (?,?,?)";
        try(Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
stmt.setString(1,titulo);
stmt.setString(2,autor);
stmt.setInt(3,ano_publicacao);
stmt.executeUpdate();
        }catch (SQLException erro){
            erro.printStackTrace();
        }

    }



public void updateAutor(String titulo, String NovoAutor){
String sql = "UPDATE livros SET autor = ? WHERE titulo = ? ";
try(Connection conn = Conexao.conectar();
PreparedStatement stmt = conn.prepareStatement(sql))
{
stmt.setString(1,NovoAutor);
stmt.setString(2,titulo);
stmt.executeUpdate();
System.out.println("Autor atualizado com sucesso");
}catch (SQLException e){
    e.printStackTrace();
}


}

public void Deletivro(String titulo){
  String sql = "DELETE FROM livros WHERE titulo = ?";
  try(Connection conn = Conexao.conectar();
  PreparedStatement stmt = conn.prepareStatement(sql)){
      stmt.setString(1,titulo);
      stmt.executeUpdate();
  }catch (SQLException e){
      e.printStackTrace();
  }
}
}
