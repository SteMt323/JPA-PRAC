package models;

import entities.Autor;
import services.dao.MyDao;
import services.interfaces.ICRUD;

import java.util.List;

public class AutorCrud {
    public static final ICRUD dao = new MyDao();

    public static void insertarAutor(String nombre){
        Autor autor = new Autor();
        autor.setNombre(nombre);
        dao.insert(autor);
    }

    public static void listarAutores(){
        System.out.println("Lista de autores");
        List<Autor> autores = dao.getAll("autores.All", Autor.class);

        autores.forEach(autor -> System.out.println(autor.getNombre()));
    }

    public static void editarAutor(int id, String nombre){
        Autor autor = new Autor();
        autor = dao.findById(id, Autor.class);
        autor.setNombre(nombre);
        dao.update(autor);
    }
    public static void eliminarAutor(int id){
        Autor autor = new Autor();
        autor = dao.findById(id, Autor.class);
        dao.delete(autor);
    }
}
