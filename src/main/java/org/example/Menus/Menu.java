package org.example.Menus;

import org.example.*;
import org.example.Model.Usuario;

import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Menu {
    String nome;
    Scanner input = new Scanner(System.in);

    public int MenuInserir() {
        System.out.println("em qual tabeça deseja inserir valor??  \n" +
                "1-Usuario \n" +
                "2-Aluno \n" +
                "3-Produto \n" +
                "4-Pedido \n" +
                "5-Livros \n" +
                "6-Funcionarios \n");
        int Escolha = input.nextInt();
        input.nextLine();

        switch (Escolha) {

            case 1:

                System.out.println("Digite seu nome");
                nome = input.nextLine();
                System.out.println("Digite seu email");
                String email = input.nextLine();

                UsuarioDAO dao = new UsuarioDAO();

                dao.inserir(nome, email);
                break;

            case 2:
                System.out.println("Digite o seu nome");
                nome = input.nextLine();
                System.out.println("Digite sua matricula");
                String matricula = input.nextLine();
                System.out.println("Digite seu curso");
                String curso = input.nextLine();

                alunoDAO alu = new alunoDAO();

                alu.inserir(nome, matricula, curso);
                break;

            case 3:
                System.out.println("Digite o nome");
                nome = input.nextLine();
                System.out.println("Digite o preco");
                double preco = input.nextDouble();
                System.out.println("digite a quantidade do produto ");
                int quantidade = input.nextInt();

                ProdutoDAO prod = new ProdutoDAO();

                prod.inserir(nome, preco, quantidade);
    break;
            case 4:
                System.out.println("Digite o nome do cliente");
                String cliente = input.nextLine();

                System.out.println("Digite a data da compra dd/MM/yyyy");
                String data_pedido = input.nextLine();

                System.out.println("Digite a quantidade do produto");
                Double total = input.nextDouble();
                input.nextLine();

                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                java.util.Date dataUtil = null;

                try {
                    dataUtil = format.parse(data_pedido);
                    System.out.println("Data definida com sucesso");
                } catch (ParseException erro) {
                    System.out.println("Formato de data inválido");

                }

                java.sql.Date dataSQL = new java.sql.Date(dataUtil.getTime());

                PedidosDAO ped = new PedidosDAO();
                ped.inserir(cliente, dataSQL, total);
                break;
            case 5:
                System.out.println("Digite o titulo do livro");
                String titulo = input.nextLine();
                System.out.println("Digite o Autor do livro");
                String autor = input.nextLine();
                System.out.println("Digite o ano de publicão");
                int ano_publicacao = input.nextInt();

                LIvroDao liv = new LIvroDao();
                liv.inserir(titulo, autor, ano_publicacao);
        break;

            case 6:
                System.out.println("Digite o nome do funcionario");
                nome = input.nextLine();
                System.out.println("Digite o cargo");
                String cargo = input.nextLine();
                System.out.println("Digite o salario");
                double salario = input.nextDouble();

                FuncionarioDAO fun = new FuncionarioDAO();
                fun.inserir(nome, cargo, salario);

    break;
        }

        return Escolha;

    }

    public int menuAtualizar(){
        System.out.println("Qual deseja atualizar \n" +
                "1-Usuarios \n" +
                "2-Produtos \n" +
                "3-Pedidos  \n" +
                "4-Livros   \n" +
                "5-Funcionarios");
        int escolha = input.nextInt();
        input.nextLine();
        switch (escolha){
            case 1:
                System.out.println("Digite o nome do usuário que deseja atualizar:");
                nome = input.nextLine();

                System.out.println("Digite o novo email:");
                String novoEmail = input.nextLine();

                UsuarioDAO usuarioDAO = new UsuarioDAO();
                usuarioDAO.uptade(nome, novoEmail);
                break;

            case 2:
                System.out.println("Digite o nome do produto que deseja atualizar:");
                nome = input.nextLine();

                System.out.println("Digite o novo preço:");
                double novoPreco = input.nextDouble();

                ProdutoDAO produtoDAO = new ProdutoDAO();
                produtoDAO.update(nome,novoPreco);
                break;
            case 3:
                System.out.println("Digite o id do produto que deseja atuslizar:");
                int id = input.nextInt();

                System.out.println("Digite o novo preço total:");
                double Novototal = input.nextDouble();

                PedidosDAO pedidosDAO = new PedidosDAO();
                pedidosDAO.updatePrecoTota(id,Novototal);
               break;

            case 4:
                System.out.println("Digite o titulo do livro que deseja mudar o autor");
                String autor =  input.nextLine();

                System.out.println("Digite o novo autor");
                String Novoautor = input.nextLine();

                LIvroDao lIvroDao = new LIvroDao();
                lIvroDao.updateAutor(autor, Novoautor);
                break;

            case 5:
                System.out.println("Digite o nome do funcionario que deseja atualizar");
                nome = input.nextLine();

                System.out.println("Digite o novo salario");
                double Novosalario = input.nextDouble();

                FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
                funcionarioDAO.UpdateSalario(nome,Novosalario);
        }
        return escolha;
    }
    public int MenuDelet(){
        System.out.println("Dgite o que deseja deletar \n" +
                "1-Aluno \n" +
                "2-Produto \n" +
                "3-Pedido \n" +
                "4-Livro \n" +
                "5-Funcionario");
        int escolha = input.nextInt();
        input.nextLine();

        switch (escolha){
            case 1:
        System.out.println("Digite a matricula do aluno que deseja excluir");
        String matricula = input.nextLine();

                alunoDAO alu = new alunoDAO();
                alu.DeletAluno(matricula);
                break;
            case 2:
    System.out.println("Digite o nome do produto que deseja excluir");
    nome = input.nextLine();

    ProdutoDAO produtoDAO = new ProdutoDAO();
    produtoDAO.deletProdut(nome);
    break;
            case 3:
    System.out.println("Digite o id do pedido que deseja excluir");
    int id = input.nextInt();

    PedidosDAO pedidosDAO = new PedidosDAO();
    pedidosDAO.deletPedidos(id);
    break;
            case 4:
    System.out.println("Digite o titulo do livro que deseja excluir");
        String titulo = input.nextLine();

        LIvroDao lIvroDao = new LIvroDao();
        lIvroDao.Deletivro(titulo);
        break;

            case 5:
                System.out.println("Digite o nome do funcionario que deseja excluir");
                nome = input.nextLine();

                FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
                funcionarioDAO.deletFuncionario(nome);
                break;
        }
        return escolha;
    }


    public int MenuListas(){
        System.out.println("Digite Qual opção deseja escolher:\n" +
                "1-Listar todos\n" +
                "2-Listar pelo id\n" +
                "3-listar pelo email especifico (@email.com)\n" +
                "4-Mostrar quantidade total de usuarios");
     int escolha = input.nextInt();

        switch (escolha){
            case 1:
                List<Usuario> lista = UsuarioDAO.listar();
                for (Usuario u : lista){
                    System.out.println(u);
                }
                break;
            case 2:
                System.out.println("Digite o id que deseja visualizar");
                int escolhaid = input.nextInt();
                Usuario user = UsuarioDAO.ListarPorID(escolhaid);
    System.out.println(user);
break;
            case 3:
                List<Usuario> ListaEspecfica = UsuarioDAO.ListarPorEmail();
                for (Usuario u: ListaEspecfica){
                    System.out.println(u);
                }
                break;
            case 4:
                int total = UsuarioDAO.ContarTotal();
                System.out.println("O numero total de usuarios cadastrados são:" + total);
        }
    return escolha;
    }
}

