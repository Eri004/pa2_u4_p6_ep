package ec.edu.ec.tarea.application.service;

import ec.edu.ec.tarea.infrastructure.repository.LibroRepositoryImpl;
import ec.edu.ec.tarea.domain.model.Libro;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@Transactional
@ApplicationScoped
public class LibroService {

    @Inject
    LibroRepositoryImpl libroRepository;

    public List<Libro> buscarTodos() {
        return (List<Libro>) this.libroRepository.listAll();
    }

    public void crearLibro(Libro libro) {
        this.libroRepository.persist(libro);
    }

    public List<Libro> obtenerLibros() {
        return this.libroRepository.listAll();
    }

    public Libro obtenerLibroPorId(Integer id) {
        return this.libroRepository.findById(id);
    }

    public void actualizarLibro(Libro libro, Integer id) {
        Libro libroBase = this.libroRepository.findById(id);
        libroBase.setTitulo(libro.getTitulo());
        libroBase.setAutor(libro.getAutor());
        libroBase.setIsbn(libro.getIsbn());
        libroBase.setEstado(libro.getEstado());
        this.libroRepository.persist(libroBase);
    }

    public void eliminarLibro(Integer id) {
        Libro libro = this.libroRepository.findById(id);
        if (libro != null) {
            this.libroRepository.delete(libro);
        }
    }
}
