package run;

import entities.Autor;
import entities.Categoria;
import entities.Libro;
import services.dao.MyDao;
import services.interfaces.ICRUD;

import java.util.List;

public class Main {

    public static final ICRUD dao = new MyDao();

    // =================================================================
    // MÉTODOS DE AUTOR
    // =================================================================

    public static void insertarAutor() {
        System.out.println("Insertando autores...");

        try {
            Autor a = new Autor();
            a.setNombre("Gabriel Garcia Marquez");
            a.setNacionalidad("Mexicana");
            dao.insert(a);
            System.out.println(" -> Autor insertado: Gabriel Garcia Marquez");
        } catch (Exception e) {
            System.out.println("Error insertando 'Gabriel Garcia Marquez': " + e.getMessage());
        }

        try {
            Autor r = new Autor();
            r.setNombre("Ruben Dario");
            r.setNacionalidad("Nicaraguense");
            dao.insert(r);
            System.out.println(" -> Autor insertado: Ruben Dario");
        } catch (Exception e) {
            System.out.println("Error insertando 'Ruben Dario': " + e.getMessage());
        }
    }

    public static void listarAutores() {
        System.out.println("--- Lista de Autores ---");
        List<Autor> autores = dao.getAll("Autor.All", Autor.class);
        if (autores.isEmpty()) {
            System.out.println("(No hay autores)");
            return;
        }
        autores.forEach((autor) -> System.out.println(
                "  ID " + autor.getId() + ": " + autor.getNombre() + " (" + autor.getNacionalidad() + ")"
        ));
    }

    public static void editarAutor() {
        System.out.println("Editando Autor ID 1...");
        Autor a = dao.findById(1, Autor.class);
        if (a != null) {
            a.setNacionalidad("Colombiana");
            dao.update(a);
            System.out.println(" -> Autor ID 1 actualizado a 'Colombiana'");
        } else {
            System.out.println("Autor ID 1 no encontrado para editar.");
        }
    }

    public static void eliminarAutor() {
        System.out.println("Eliminando Autor ID 2...");
        Autor a = dao.findById(2, Autor.class);
        if (a != null) {
            String nombre = a.getNombre();
            dao.delete(a);
            System.out.println(" -> Autor eliminado: " + nombre);
        } else {
            System.out.println("Autor ID 2 no encontrado para eliminar.");
        }
    }

    // =================================================================
    // MÉTODOS DE CATEGORIA
    // =================================================================

    public static void insertarCategoria() {
        System.out.println("Insertando categorías...");

        try {
            Categoria c1 = new Categoria();
            c1.setNombre("Novela");
            dao.insert(c1);
            System.out.println(" -> Categoría insertada: Novela");
        } catch (Exception e) {
            System.out.println("Error insertando 'Novela': " + e.getMessage());
        }

        try {
            Categoria c2 = new Categoria();
            c2.setNombre("Poesía");
            dao.insert(c2);
            System.out.println(" -> Categoría insertada: Poesía");
        } catch (Exception e) {
            System.out.println("Error insertando 'Poesía': " + e.getMessage());
        }
    }

    public static void listarCategorias() {
        System.out.println("--- Lista de Categorías ---");
        List<Categoria> categorias = dao.getAll("Categoria.All", Categoria.class);
        if (categorias.isEmpty()) {
            System.out.println("(No hay categorías)");
            return;
        }
        categorias.forEach((c) -> System.out.println(
                "  ID " + c.getId() + ": " + c.getNombre()
        ));
    }

    public static void editarCategoria() {
        System.out.println("Editando Categoría ID 1...");
        Categoria c = dao.findById(1, Categoria.class);
        if (c != null) {
            c.setNombre("Novela Histórica");
            dao.update(c);
            System.out.println(" -> Categoría ID 1 actualizada a 'Novela Histórica'");
        } else {
            System.out.println("Categoría ID 1 no encontrada para editar.");
        }
    }

    public static void eliminarCategoria() {
        System.out.println("Eliminando Categoría ID 2...");
        Categoria c = dao.findById(2, Categoria.class);
        if (c != null) {
            String nombre = c.getNombre();
            dao.delete(c);
            System.out.println(" -> Categoría eliminada: " + nombre);
        } else {
            System.out.println("Categoría ID 2 no encontrada para eliminar.");
        }
    }

    // =================================================================
    // MÉTODOS DE LIBRO
    // =================================================================

    public static void insertarLibro() {
        System.out.println("Insertando libros...");

        Autor a1 = dao.findById(1, Autor.class);
        Categoria c1 = dao.findById(1, Categoria.class);

        if (a1 != null && c1 != null) {
            Libro l1 = new Libro();
            l1.setTitulo("Cien Años de Soledad");
            l1.setAutor(a1);
            l1.setCategoria(c1);
            dao.insert(l1);
            System.out.println(" -> Libro insertado: Cien Años de Soledad");
        } else {
            System.out.println("No se pudo insertar 'Cien Años de Soledad' (Falta Autor ID 1 o Cat ID 1)");
        }

        Autor a2 = dao.findById(2, Autor.class);
        Categoria c2 = dao.findById(2, Categoria.class);

        if (a2 != null && c2 != null) {
            Libro l2 = new Libro();
            l2.setTitulo("Azul...");
            l2.setAutor(a2);
            l2.setCategoria(c2);
            dao.insert(l2);
            System.out.println(" -> Libro insertado: Azul...");
        } else {
            System.out.println("No se pudo insertar 'Azul...' (Falta Autor ID 2 o Cat ID 2)");
        }
    }

    public static void listarLibros() {
        System.out.println("--- Lista de Libros ---");
        List<Libro> libros = dao.getAll("Libro.All", Libro.class);
        if (libros.isEmpty()) {
            System.out.println("(No hay libros)");
            return;
        }
        libros.forEach((l) -> System.out.println(
                "  ID " + l.getId() + ": " + l.getTitulo() + " (Autor: " + l.getAutor().getNombre() + ", Cat: " + l.getCategoria().getNombre() + ")"
        ));
    }

    public static void editarLibro() {
        System.out.println("Editando Libro ID 1...");
        Libro l = dao.findById(1, Libro.class);
        if (l != null) {
            l.setTitulo("Cien Años de Soledad (Edición Revisada)");
            dao.update(l);
            System.out.println(" -> Libro ID 1 actualizado.");
        } else {
            System.out.println("Libro ID 1 no encontrado para editar.");
        }
    }

    public static void eliminarLibro() {
        System.out.println("Eliminando Libro ID 2...");
        Libro l = dao.findById(2, Libro.class);
        if (l != null) {
            String titulo = l.getTitulo();
            dao.delete(l);
            System.out.println(" -> Libro eliminado: " + titulo);
        } else {
            System.out.println("Libro ID 2 no encontrado para eliminar.");
        }
    }


    // =================================================================
    // PUNTO DE ENTRADA PRINCIPAL
    // =================================================================

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("--- FASE 1: INSERTANDO DATOS ---");
        System.out.println("===================================");
        insertarAutor();
        insertarCategoria();
        insertarLibro();

        System.out.println("\n===================================");
        System.out.println("--- FASE 2: ESTADO INICIAL DB ---");
        System.out.println("===================================");
        listarAutores();
        listarCategorias();
        listarLibros();

        System.out.println("\n===================================");
        System.out.println("--- FASE 3: EDITANDO DATOS ---");
        System.out.println("===================================");
        editarAutor();
        editarCategoria();
        editarLibro();

        System.out.println("\n===================================");
        System.out.println("--- FASE 4: ESTADO POST-EDICIÓN ---");
        System.out.println("===================================");
        listarAutores();
        listarCategorias();
        listarLibros();

        System.out.println("\n===================================");
        System.out.println("--- FASE 5: ELIMINANDO DATOS ---");
        System.out.println("===================================");
        eliminarLibro();
        eliminarAutor();
        eliminarCategoria();

        System.out.println("\n===================================");
        System.out.println("--- FASE 6: ESTADO FINAL DB ---");
        System.out.println("===================================");
        listarAutores();
        listarCategorias();
        listarLibros();

        System.out.println("\n--- Proceso CRUD completado ---");
    }
}