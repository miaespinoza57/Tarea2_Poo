package com.example.collectionmelodias;

import java.util.*;
import java.util.stream.Collectors;

public class Coleccion {
    ArrayList <Melodia> misMelodias;

    public Coleccion(){
        misMelodias=new ArrayList<>();
    }
    public boolean agregarMelodia(Melodia melodia){
        boolean existe = misMelodias.stream()
                .anyMatch(x -> x.equals(melodia));
        if (!existe) {
            misMelodias.add(melodia);
            return true;
        }
        System.out.println("Melodia ya existente\nMelodia no agregada el catalogo");
        return false;
    }
    public String mostrarMelodia(){
        String melodias="";
        for(Melodia melodia:misMelodias){
            melodias+=melodia+"\n";
        }
        return melodias;
    }
    // Eliminar por nombre exacto
    public boolean eliminarMelodia(String nombre) {
        return misMelodias.removeIf(m -> m.getName().equalsIgnoreCase(nombre));
    }

    // Buscar una melodía
    public Optional<Melodia> buscarMelodia(String nombre) {
        return misMelodias.stream()
                .filter(m -> m.getName().equalsIgnoreCase(nombre))
                .findFirst();
    }

    public double getPrecio(){
        double precio=0;
        for (Melodia melodias: misMelodias){
            precio=melodias.getPrecio();
        }
        return precio;
    }
    double precioMelodias(){
        double precio=misMelodias.stream().mapToDouble(m->m.getPrecio()).sum();
        return precio;
    }
    // Lista de cantantes distintos
    public Set<String> cantantes() {
        return misMelodias.stream()
                .map(Melodia::getCantante)
                .collect(Collectors.toSet());
    }

    // Lista de géneros distintos
    public Set<String> generos() {
        return misMelodias.stream()
                .map(Melodia::getGenero)
                .collect(Collectors.toSet());
    }

    // Melodías agrupadas por género
    public Map<String, List<Melodia>> melodiasPorGenero() {
        return misMelodias.stream()
                .collect(Collectors.groupingBy(Melodia::getGenero));
    }
}
