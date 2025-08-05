package com.stackjab.libros.model;

import com.stackjab.libros.api.AutorDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer nacimiento;
    private Integer fallecimiento;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Libro> libros = new ArrayList<>();

    public Autor(AutorDTO autorDTO) {
        this.nombre = String.valueOf(autorDTO.getNombre());
        this.nacimiento = Integer.valueOf(autorDTO.getFechaNacimiento());
        this.fallecimiento = Integer.valueOf(autorDTO.getFechaFallecimiento());
    }

    @Override
    public String toString() {
        return
                " nombre='" + nombre + '\'' +
                        ", nacimiento=" + nacimiento +
                        ", fallecimiento=" + fallecimiento;
    }
}