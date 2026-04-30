/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.Objects;

/**
 *
 * @author Joao Henrique
 */
public class Libro {
   
    
    
    private String titulo;
    private ArrayList<String> autores;
    private double precio;
    private int cantidadEnInventario;

    public Libro(String titulo, ArrayList<String> autores, double precio, int cantidadEnInventario) {
        this.titulo = titulo;
        this.autores = autores;
        this.precio = precio;
        this.cantidadEnInventario = cantidadEnInventario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public ArrayList<String> getAutores() {
        return autores;
    }

    public void setAutores(ArrayList<String> autores) {
        this.autores = autores;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadEnInventario() {
        return cantidadEnInventario;
    }

    public void setCantidadEnInventario(int cantidadEnInventario) {
        this.cantidadEnInventario = cantidadEnInventario;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Libro other = (Libro) obj;
        return Objects.equals(this.titulo, other.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo);
    }

    @Override
    public String toString() {
        return "Título: " + titulo +
               ", Autores: " + autores +
               ", Precio: " + precio +
               ", Stock: " + cantidadEnInventario;
    }
}
