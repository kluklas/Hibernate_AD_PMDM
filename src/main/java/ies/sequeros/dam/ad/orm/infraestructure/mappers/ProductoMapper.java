package ies.sequeros.dam.ad.orm.infraestructure.mappers;

import ies.sequeros.dam.ad.orm.domain.Producto;
import ies.sequeros.dam.ad.orm.infraestructure.entities.ProductoJPA;

public class ProductoMapper {
    private ProductoMapper() {}

    public static Producto toProducto(ProductoJPA jpa) {
        Producto item =  new Producto(
                jpa.getId(),
                jpa.getNombre(),
                jpa.getDescripcion(),
                jpa.getCategoriaId(),
                jpa.getPrecio(),
                jpa.getActivo()
        );
        return item;
    }
    public static ProductoJPA toJpa(Producto domain) {
        ProductoJPA jpa = new ProductoJPA();
        jpa.setId(domain.getId());
        jpa.setNombre(domain.getNombre());
        jpa.setDescripcion(domain.getDescripcion());
        jpa.setActivo(domain.getActivo());
        jpa.setPrecio(domain.getPrecio());
        jpa.setCategoriaId(domain.getCategoriaId());
        return jpa;
    }
}
