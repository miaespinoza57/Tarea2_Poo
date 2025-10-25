package com.example.collectionmelodias;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Comparacion com=new Comparacion();
        int op;

        do{
            System.out.println("===== CATALOGO DE MELODIAS =====");
            System.out.println("1. Ingresar Melodía");
            System.out.println("2. Mostrar catálogo");
            System.out.println("3. Mostrar precio de la colección");
            System.out.println("4. Buscar una melodía");
            System.out.println("5. Eliminar melodía");
            System.out.println("6. Mostrar artistas");
            System.out.println("7. Mostrar géneros");
            System.out.println("8. Melodías por género");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");
            op = sc.nextInt();

            switch(op){
                case 1: com.capturarMelodias(); break;
                case 2: com.mostrarMelodias(); break;
                case 3: com.mostrarPrecio(); break;
                case 4: com.buscarMelodia(); break;
                case 5: com.eliminarMelodia(); break;
                case 6: com.mostrarArtistas(); break;
                case 7: com.mostrarGeneros(); break;
                case 8: com.melodiasPorGenero(); break;
                case 9: System.out.println("Catálogo cerrado."); break;
                default: System.out.println("Opción inválida."); break;
            }
        }while(op!=9);
    }
}
