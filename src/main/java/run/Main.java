package run;

import models.CategoriaCrud;
import models.LibroCrud;
import models.AutorCrud;

public class Main {
    public static void main(String[] args) {
        LibroCrud.insertarLibro("Hola mundo");
        LibroCrud.listarLibros();
        LibroCrud.editarLibro(1, "Hola coders");
        LibroCrud.listarLibros();
        LibroCrud.eliminarLibro(1);
        LibroCrud.listarLibros();


        // Categorias
        CategoriaCrud.insertarCategoria("Computacion");
        CategoriaCrud.listarCategorias();
        CategoriaCrud.editarCategoria(1, "Programacion");
        CategoriaCrud.listarCategorias();
        CategoriaCrud.eliminarCategoria(1);
        CategoriaCrud.listarCategorias();


        // Autores
        AutorCrud.insertarAutor("Mario");
        AutorCrud.listarAutores();
        AutorCrud.editarAutor(1, "Felipe");
        AutorCrud.listarAutores();
        AutorCrud.eliminarAutor(1);
        AutorCrud.listarAutores();

    }

}
