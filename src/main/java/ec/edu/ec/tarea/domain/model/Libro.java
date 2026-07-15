package ec.edu.ec.tarea.domain.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "libro")
public class Libro extends PanacheEntityBase {

    @Id
    @Column(name = "libro_id")
    @SequenceGenerator(name = "libro_seq", sequenceName = "libro_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "libro_seq")
    private Integer id;

    @Column(name = "libro_titulo")
    private String titulo;

    @Column(name = "libro_autor")
    private String autor;

    @Column(name = "libro_isbn")
    private String isbn;

    @Column(name = "libro_estado")
    private String estado;
}
