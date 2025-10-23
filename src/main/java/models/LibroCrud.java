package models;

import entities.Libro;
import services.dao.MyDao;
import services.interfaces.ICRUD;

import java.util.List;

public class LibroCrud {
    public static final ICRUD dao = new MyDao();

    public static void insertarLibro(String titulo){
        Libro libro = new Libro();
        libro.setTitulo(titulo);
        dao.insert(libro);
    }

    public static void listarLibros(){
        System.out.println("Lista de libros");
        List<Libro> libros = dao.getAll("libros.All", Libro.class);

        libros.forEach(categoria -> System.out.println(categoria.getTitulo()));
    }

    public static void editarLibro(int id, String titulo){
        Libro libro = new Libro();
        libro = dao.findById(id, Libro.class);
        libro.setTitulo(titulo);
        dao.update(libro);
    }
    public static void eliminarLibro(int id){
        Libro libro = new Libro();
        libro = dao.findById(id, Libro.class);
        dao.delete(libro);
    }
}
