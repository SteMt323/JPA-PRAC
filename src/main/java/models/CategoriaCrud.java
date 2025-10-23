package models;

import entities.Categoria;
import services.dao.MyDao;
import services.interfaces.ICRUD;

import java.util.List;

public class CategoriaCrud {
    public static final ICRUD dao = new MyDao();

    public static void insertarCategoria(String nombre){
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        dao.insert(categoria);
    }

    public static void listarCategorias(){
        System.out.println("Lista de categorias");
        List<Categoria> categorias = dao.getAll("categorias.All", Categoria.class);

        categorias.forEach(categoria -> System.out.println(categoria.getNombre()));
    }

    public static void editarCategoria(int id, String nombre){
        Categoria categoria = new Categoria();
        categoria = dao.findById(id, Categoria.class);
        categoria.setNombre(nombre);
        dao.update(categoria);
    }

    public static void eliminarCategoria(int id){
        Categoria categoria = new Categoria();
        categoria = dao.findById(id, Categoria.class);
        dao.delete(categoria);
    }
}
