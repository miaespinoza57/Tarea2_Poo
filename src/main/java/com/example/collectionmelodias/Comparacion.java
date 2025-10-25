package com.example.collectionmelodias;

import java.util.Scanner;

public class Comparacion {
    public static String genero[]={"cumbia","rock","metal","pop","rancheras","infantil","romantico","disco","clasica","electronica"};
    Scanner leerNumeros=new Scanner(System.in);
    Scanner leerCadenas=new Scanner(System.in);
    Coleccion catalogo=new Coleccion();
    public void capturarMelodias() {
        String name, compositor, cantante, formato, genSeleccionado;
        int año = 0, indice = -1;
        float precio = -1;

        // Nombre
        do {
            System.out.println("Ingrese el nombre de la melodía:");
            name = leerCadenas.nextLine().trim();
            if (name.isEmpty()) System.out.println("Nombre inválido, intente de nuevo.");
        } while (name.isEmpty());

        // Compositor
        do {
            System.out.println("Ingrese el compositor:");
            compositor = leerCadenas.nextLine().trim();
            if (compositor.isEmpty()) System.out.println("Compositor inválido, intente de nuevo.");
        } while (compositor.isEmpty());

        // Género
        do {
            System.out.println("Seleccione el género:");
            for(int i = 0; i < genero.length; i++) {
                System.out.println((i+1) + ". " + genero[i]);
            }
            try {
                indice = leerNumeros.nextInt() - 1;
                if (indice < 0 || indice >= genero.length) {
                    System.out.println("Selección inválida, intente de nuevo.");
                    indice = -1;
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida, intente de nuevo.");
                leerNumeros.nextLine(); // limpiar buffer
            }
        } while (indice == -1);
        genSeleccionado = genero[indice];
        leerNumeros.nextLine(); // limpiar buffer

        // Cantante
        do {
            System.out.println("Ingrese el nombre del cantante:");
            cantante = leerCadenas.nextLine().trim();
            if (cantante.isEmpty()) System.out.println("Nombre inválido, intente de nuevo.");
        } while (cantante.isEmpty());

        do {
            System.out.println("Ingrese el año (mayor a 0):");
            try {
                año = leerNumeros.nextInt();
                if (año < 1) {
                    System.out.println("Año fuera de rango, intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida, ingrese un número.");
                leerNumeros.nextLine(); // limpiar buffer
                año = 0;
            }
        } while (año < 1);

        // Precio
        do {
            System.out.println("Ingrese el precio (mayor a 0):");
            try {
                precio = leerNumeros.nextFloat();
                if (precio <= 0) System.out.println("Precio inválido, intente de nuevo.");
            } catch (Exception e) {
                System.out.println("Entrada inválida, ingrese un número.");
                leerNumeros.nextLine();
                precio = -1;
            }
        } while (precio <= 0);
        leerNumeros.nextLine(); // limpiar buffer

        // Formato
        do {
            System.out.println("Ingrese el formato:");
            formato = leerCadenas.nextLine().trim();
            if (formato.isEmpty()) System.out.println("Formato inválido, intente de nuevo.");
        } while (formato.isEmpty());

        // Crear y agregar la melodía
        Melodia melodia = new Melodia(name, compositor, genSeleccionado, cantante, año, precio, formato);
        if(catalogo.agregarMelodia(melodia)){
            System.out.println("Melodía agregada correctamente.");
        }
    }
    public void mostrarMelodias(){
        System.out.println("------------------------------------------------");
        System.out.println(" Catalogo de Melodias");
        System.out.println("------------------------------------------------");
        System.out.println(catalogo.mostrarMelodia());
        System.out.println("------------------------------------------------");
    }
    public void eliminarMelodia(){
        System.out.print("Ingrese el nombre de la melodía a eliminar: ");
        String nombre = leerCadenas.nextLine();
        if(catalogo.eliminarMelodia(nombre))
            System.out.println("Melodía eliminada.");
        else
            System.out.println("No se encontró la melodía.");
    }
    public void buscarMelodia(){
        System.out.print("Ingrese el nombre a buscar: ");
        String nombre = leerCadenas.nextLine();
        catalogo.buscarMelodia(nombre)
                .ifPresentOrElse(
                        m -> System.out.println("Melodía encontrada\n" + m),
                        () -> System.out.println("No existe esa melodía")
                );
    }
    public void mostrarPrecio(){
        System.out.println("------PRECIO DEL CATALOGO------");
        System.out.println("$"+catalogo.precioMelodias()+"\n");
        System.out.println("-------------------------------");
    }
    public void mostrarArtistas(){
        System.out.println("Artistas:");
        catalogo.cantantes().forEach(System.out::println);

    }
    public void mostrarGeneros(){
        System.out.println("Géneros:");
        catalogo.generos().forEach(System.out::println);
    }
    public void melodiasPorGenero(){
        System.out.println("Melodías por género:");
        catalogo.melodiasPorGenero()
                .forEach((g, lista) -> {
                    System.out.println("Género: " + g);
                    lista.forEach(m -> System.out.println(" - " + m.getName()));
                });
    }
}
