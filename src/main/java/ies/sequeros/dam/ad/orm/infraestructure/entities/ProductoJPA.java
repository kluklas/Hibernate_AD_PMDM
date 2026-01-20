package ies.sequeros.dam.ad.orm.infraestructure.entities;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "producto")
public class ProductoJPA {
    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "activo")
    private Boolean activo;

    @Column(name = "precio")
    private BigDecimal precio;

    @Column(name = "categoria_id")
    private UUID categoriaId;

    public UUID getId() {return id;}

    public void setId(UUID id) {this.id = id;}

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public String getDescripcion() {return descripcion;}

    public void setDescripcion(String descripcion) {this.descripcion = descripcion;}

    public Boolean getActivo() {return activo;}

    public void setActivo(Boolean activo) {this.activo = activo;}

    public BigDecimal getPrecio() {return precio;}

    public void setPrecio(BigDecimal precio) {this.precio = precio;}

    public UUID getCategoriaId() {return categoriaId;}

    public void setCategoriaId(UUID categoriaId) {this.categoriaId = categoriaId;}
}
