package org.example;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class PedidosDAO {
    public void inserir(String cliente, Date data_pedido, double total){
        String sql = "INSERT INTO pedidos (cliente, data_pedido , total)  VALUES(?,?,?)";
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1,cliente);
            stmt.setString(2, String.valueOf(data_pedido));
            stmt.setDouble(3,total);
            stmt.executeUpdate();

            System.out.println("Pedido cadastrado com sucesso");
        }catch (SQLException erro ){
            erro.printStackTrace();
        }

    }

public void updatePrecoTota(int id , double Novototal){
String sql = "UPDATE pedidos SET total = ? WHERE id = ?" ;

try(Connection conn = Conexao.conectar();
PreparedStatement stmt = conn.prepareStatement(sql)){


    stmt.setDouble(1, Novototal);
    stmt.setInt(2,id);
    stmt.executeUpdate();
    System.out.println("Novo preço total atualizado");
}catch (Exception e ){
    e.printStackTrace();
}

}
public  void  deletPedidos(int id){
        String sql = "DELETE FROM pedidos where id = ? ";
        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1,id);
            stmt.executeUpdate();
            System.out.println("Pedido deletado com sucesso");
        }catch (SQLException e){
            e.printStackTrace();
        }
}



}
