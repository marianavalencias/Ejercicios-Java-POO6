/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ArticuloCientifico;

/**
 *
 * @author maria
 */
public class ArticuloCientifico {

    // Atributos
    String titulo;
    String autor;
    String[] palabrasClaves = new String[3];
    String publicacion;
    int anio;
    String resumen;

    // Constructor 1
    public ArticuloCientifico(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    // Constructor 2
    public ArticuloCientifico(String titulo, String autor,
                              String[] palabrasClaves,
                              String publicacion,
                              int anio) {

        this(titulo, autor); // Llama al primer constructor

        this.palabrasClaves = palabrasClaves;
        this.publicacion = publicacion;
        this.anio = anio;
    }

    // Constructor 3
    public ArticuloCientifico(String titulo, String autor,
                              String[] palabrasClaves,
                              String publicacion,
                              int anio,
                              String resumen) {

        this(titulo, autor, palabrasClaves, publicacion, anio);
        // Llama al segundo constructor

        this.resumen = resumen;
    }

    // Método para imprimir los datos
    public void imprimir() {

        System.out.println("Titulo del articulo: " + titulo);
        System.out.println("Autor: " + autor);

        System.out.println("Palabras clave:");
        for (String palabrasClave : palabrasClaves) {
            System.out.println("- " + palabrasClave);
        }

        System.out.println("Publicacion: " + publicacion);
        System.out.println("Ano: " + anio);
        System.out.println("Resumen: " + resumen);
    }

    // Método principal
    public static void main(String[] args) {

        String[] palabras = {"Fisica", "Espacio", "Tiempo"};

        ArticuloCientifico articulo = new ArticuloCientifico(
                "La teoria especial de la relatividad",
                "Albert Einstein",
                palabras,
                "Anales de Fisica",
                1913,
                "Las leyes de la fisica son las mismas en todos los sistemas de referencia inerciales."
        );

        articulo.imprimir();
    }
}