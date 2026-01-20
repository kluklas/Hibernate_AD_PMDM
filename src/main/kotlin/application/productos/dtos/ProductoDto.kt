@file:UseContextualSerialization(UUID::class, BigDecimal::class)

package ies.sequeros.dam.ad.orm.application.productos.dtos

import ies.sequeros.dam.ad.orm.domain.Producto
import kotlinx.serialization.Serializable
import kotlinx.serialization.UseContextualSerialization
import java.math.BigDecimal
import java.util.UUID

@Serializable
data class ProductoDto (
    val id: UUID,
    val nombre: String,
    val descripcion: String,
    val activo: Boolean,
    val precio: BigDecimal,
    val categoriaId: String
) {
    companion object {
        public fun fromDomain(item: Producto): ProductoDto {
            return ProductoDto(item.id!!,item.nombre,item.descripcion, item.activo,item.precio, item.categoriaId)
        }
    }
}