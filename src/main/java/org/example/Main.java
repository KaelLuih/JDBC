package org.example;

import org.example.Menus.Menu;

import java.sql.Connection;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import org.example.Menus.Menu;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nome;
        Menu menu = new Menu();

        while (true) {

            System.out.println("Oque deseja fazer editar ou autualizar \n" +
                    "1-Inserir\n" +
                    "2-Atualizar\n" +
                    "3-Deletar\n" +
                    "4-Listar");
            int PrimeriaEscolha = input.nextInt();
            switch (PrimeriaEscolha) {
                case 1:
                    menu.MenuInserir();
                    break;
                case 2:
                    menu.menuAtualizar();
                    break;
                case 3:
                    menu.MenuDelet();
                    break;
                case 4:
                    menu.MenuListas();
            }
        }
    }


}
