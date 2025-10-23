package entities;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import entities.Categoria;

@Entity
@Table(name = "categorias")
@Getter
@Setter
@NamedQueries({
        @NamedQuery(name = "categorias",
                query= "select c from Categoria c")
})

public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name="nombre", length = 100, nullable = false)
    private String nombre;

}
