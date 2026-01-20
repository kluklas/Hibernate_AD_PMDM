@file:UseContextualSerialization(UUID::class, BigDecimal::class)

package ies.sequeros.dam.ad.orm.application.productos.commands

import kotlinx.serialization.UseContextualSerialization
import java.util.UUID
import java.math.BigDecimal
import kotlinx.serialization.Serializable

@Serializable
data class AddProductoCommand(
    val nombre: String,
    val descripcion: String,
    val activo: Boolean,
    val precio: BigDecimal,
    val categoriaId: String
)