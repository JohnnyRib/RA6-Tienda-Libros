/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


/**
 *
 * @author Joao Henrique
 */
public class FicheroLibros {
    
    
    private String rutaFichero;

    public FicheroLibros(String rutaFichero) {
        this.rutaFichero = rutaFichero;
    }

    public HashMap<String, Libro> cargarLibros() {
        HashMap<String, Libro> inventarioLibros = new HashMap<>();

        File fichero = new File(rutaFichero);

        if (!fichero.exists()) {
            return inventarioLibros;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");

                if (partes.length != 5) {
                    System.out.println("Línea incorrecta: " + linea);
                    continue;
                }
                
                

                String clave = partes[0];
                String titulo = partes[1];
                String textoAutores = partes[2];
                double precio = Double.parseDouble(partes[3]);
                int cantidad = Integer.parseInt(partes[4]);

                ArrayList<String> autores = new ArrayList<>();
                if (!textoAutores.trim().isEmpty()) {
                    String[] autoresSeparados = textoAutores.split(",");
                    for (String autor : autoresSeparados) {
                        autores.add(autor.trim());
                    }
                }

                Libro libro = new Libro(titulo, autores, precio, cantidad);
                inventarioLibros.put(clave, libro);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error de formato numérico en el fichero: " + e.getMessage());
        }

        return inventarioLibros;
    }

    public void guardarLibros(HashMap<String, Libro> inventarioLibros) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaFichero))) {

            for (Map.Entry<String, Libro> entry : inventarioLibros.entrySet()) {
                String clave = entry.getKey();
                Libro libro = entry.getValue();

                StringBuilder autoresTexto = new StringBuilder();
                for (int i = 0; i < libro.getAutores().size(); i++) {
                    autoresTexto.append(libro.getAutores().get(i));
                    if (i < libro.getAutores().size() - 1) {
                        autoresTexto.append(",");
                    }
                }

                String linea = clave + ";"
                        + libro.getTitulo() + ";"
                        + autoresTexto + ";"
                        + libro.getPrecio() + ";"
                        + libro.getCantidadEnInventario();

                pw.println(linea);
            }

        } catch (IOException e) {
            System.out.println("Error al guardar el fichero: " + e.getMessage());
        }
    }
}