package com.fca.biblioteca.presentation;

import com.fca.biblioteca.data.Libro;
import com.fca.biblioteca.domain.LibroDomain;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class LibroController {

    private final LibroDomain libroDomain;
    //Se realiza inyección de dependencias mediante el metodo constructor
    LibroController(LibroDomain libroDomain) {
        this.libroDomain = libroDomain;
    }

    @RequestMapping(value = "/libros", method = RequestMethod.GET)
    @ResponseBody
    public List<Libro> buscarLibrosPorTitulo(@RequestParam String titulo, @RequestParam String edicion) {
        return libroDomain.buscarLibroPorTitulo(titulo, edicion);
    }

    @RequestMapping(value = "/librosTodos", method = RequestMethod.GET)
    @ResponseBody
    public List<Libro> buscarLibrosPorTituloTodos(@RequestParam String titulo, @RequestParam String edicion) {
        return libroDomain.buscarLibroPorTituloTodos(titulo, edicion);
    }

    @RequestMapping(value = "/todos", method = RequestMethod.GET)
    @ResponseBody
    public List<Libro> buscarTodos() {
        return libroDomain.buscarTodos();
    }

    @RequestMapping(value = "/disponibles", method = RequestMethod.GET)
    @ResponseBody
    public List<Libro> buscarDisponibles() {
        return libroDomain.buscarLibrosDisponibles();
    }


}
