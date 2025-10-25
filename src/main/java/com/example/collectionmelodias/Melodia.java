package com.example.collectionmelodias;

import java.util.Objects;

public class Melodia {
    private String compositor;
    private String name;
    private String cantante;
    private String genero;
    private String formato;
    private float precio;
    private int año;
    public Melodia()
    {
        this.name="tya";
        this.cantante="daj";
        this.año=564;
    }
    public Melodia(String name, String compositor, String genero, String cantante, int año, float precio, String formato) {
       this.compositor=compositor;
        this.cantante=cantante;
        this.name=name;
        this.genero=genero;
        this.precio=precio;
        this.año=año;
        this.formato=formato;
    }
    public String getCompositor(){
        return compositor;
    }
    public void setCompositor(String compositor){
        this.compositor=compositor;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getCantante(){
        return cantante;
    }
    public void setCantante(String cantante){
        this.cantante=cantante;
    }
    public String getGenero(){return genero;}
    public void setGenero(String genero){
        this.genero=genero;
    }
    public int getAño(){
        return año;}
    public void setAño(int año){
        this.año=año;
    }
    public float getPrecio(){
        return precio;}
    public void setPrecio(float precio){
        this.precio=precio;}
    public String getFormato(){
        return formato;
    }
    public void setFormato(String formato){
        this.formato=formato;
    }
    @Override
    public String toString(){
        return "Nombre:"+name+" Compositor:"+compositor+" Genero:"+genero+"\nCantante:"+cantante+" Año:"+año+" Precio:"+precio+" formato:"+formato;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Melodia melodia = (Melodia) o;
        // Igualdad solo si coinciden nombre, cantante y año
        return this.name.equalsIgnoreCase(melodia.name) &&
                this.cantante.equalsIgnoreCase(melodia.cantante) &&
                this.año == melodia.año;
    }

    @Override
    public int hashCode() {
        // Combinar los tres campos para que hashCode sea consistente con equals
        return Objects.hash(name.toLowerCase(), cantante.toLowerCase(), año);
    }

}
