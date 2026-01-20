@file:UseContextualSerialization(UUID::class, BigDecimal::class)

package ies.sequeros.dam.ad.orm.application.productos.commands

import kotlinx.serialization.UseContextualSerialization
import kotlinx.serialization.Serializable
import java.math.BigDecimal
import java.util.UUID

@Serializable
data class UpdateProductoCommand(
    val id: UUID,
    val nombre: String,
    val descripcion: String,
    val activo: Boolean,
    val precio: BigDecimal,
    val categoriaId: String
)