/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controler;

import Model.FicheroLibros;
import Model.Libro;
import View.VentanaPrincipal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Joao Henrique
 */
public class ControladorLibros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ControladorLibros controlador = new ControladorLibros("libros.txt");
        VentanaPrincipal vp = new VentanaPrincipal(controlador);
        vp.setVisible(true);
    }

    private HashMap<String, Libro> inventarioLibros;
    private FicheroLibros ficheroLibros;

    public ControladorLibros(String rutaFichero) {
        ficheroLibros = new FicheroLibros(rutaFichero);
        inventarioLibros = ficheroLibros.cargarLibros();
    }

    public HashMap<String, Libro> getInventarioLibros() {
        return inventarioLibros;
    }

    public void guardarDatos() {
        ficheroLibros.guardarLibros(inventarioLibros);
    }

    public void cargarDatos() {
        inventarioLibros = ficheroLibros.cargarLibros();
    }

    private String normalizarTitulo(String titulo) {
        return titulo.trim().toLowerCase();
    }

    // Si luego quieres usar autores desde fichero o desde otra ventana
    public ArrayList<String> convertirAutores(String textoAutores) {
        ArrayList<String> autores = new ArrayList<>();

        if (textoAutores != null && !textoAutores.trim().isEmpty()) {
            String[] partes = textoAutores.split(",");
            for (String autor : partes) {
                autores.add(autor.trim());
            }
        }

        return autores;
    }

    // Comprueba si existe un libro usando equals()
    public boolean existeLibroPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return false;
        }

        Libro libroBuscado = new Libro(titulo.trim(), new ArrayList<>(), 0.0, 0);

        for (Libro libro : inventarioLibros.values()) {
            if (libro.equals(libroBuscado)) {
                return true;
            }
        }

        return false;
    }

    // Busca la clave interna del HashMap a partir del título
    public String buscarClavePorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return null;
        }

        Libro libroBuscado = new Libro(titulo.trim(), new ArrayList<>(), 0.0, 0);

        for (Map.Entry<String, Libro> entry : inventarioLibros.entrySet()) {
            if (entry.getValue().equals(libroBuscado)) {
                return entry.getKey();
            }
        }

        return null;
    }

    // Devuelve el libro por título
    public Libro buscarLibroPorTitulo(String titulo) {
        String clave = buscarClavePorTitulo(titulo);

        if (clave == null) {
            return null;
        }

        return inventarioLibros.get(clave);
    }

    // AGREGAR LIBRO
    // El ejercicio pide pedir título, precio y cantidad
    public String agregarLibro(String titulo, double precio, int cantidad) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return "El título no puede estar vacío";
        }

        if (precio < 0) {
            return "El precio no puede ser negativo";
        }

        if (cantidad < 0) {
            return "La cantidad no puede ser negativa";
        }

        if (existeLibroPorTitulo(titulo)) {
            return "El libro ya existe";
        }

        ArrayList<String> autores = new ArrayList<>();
        Libro nuevoLibro = new Libro(titulo.trim(), autores, precio, cantidad);

        // Usamos una clave interna basada en el título
        inventarioLibros.put(normalizarTitulo(titulo), nuevoLibro);
        return "Libro agregado correctamente";
    }

    // ACTUALIZAR LIBRO
    public String actualizarLibro(String titulo, double nuevoPrecio, int nuevaCantidad) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return "El título no puede estar vacío";
        }

        if (nuevoPrecio < 0) {
            return "El precio no puede ser negativo";
        }

        if (nuevaCantidad < 0) {
            return "La cantidad no puede ser negativa";
        }

        String clave = buscarClavePorTitulo(titulo);

        if (clave == null) {
            return "El libro no existe";
        }

        Libro libro = inventarioLibros.get(clave);
        libro.setPrecio(nuevoPrecio);
        libro.setCantidadEnInventario(nuevaCantidad);

        return "Libro actualizado correctamente";
    }

    // ELIMINAR LIBRO
    public String eliminarLibro(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return "El título no puede estar vacío";
        }

        String clave = buscarClavePorTitulo(titulo);

        if (clave == null) {
            return "El libro no existe";
        }

        inventarioLibros.remove(clave);
        return "Libro eliminado correctamente";
    }

    // MOSTRAR TODO EL INVENTARIO
    public String mostrarInventario() {
        if (inventarioLibros.isEmpty()) {
            return "No hay libros en el inventario";
        }

        StringBuilder sb = new StringBuilder();

        for (Libro libro : inventarioLibros.values()) {
            sb.append("Título: ").append(libro.getTitulo()).append("\n");
            sb.append("Autores: ").append(libro.getAutores()).append("\n");
            sb.append("Precio: ").append(libro.getPrecio()).append("\n");
            sb.append("Cantidad: ").append(libro.getCantidadEnInventario()).append("\n");
            sb.append("------------------------------\n");
        }
        
        return sb.toString();
    }
}

   
    

