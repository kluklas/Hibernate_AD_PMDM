package ies.sequeros.dam.ad.orm.application.productos

import ies.sequeros.dam.ad.orm.application.productos.commands.AddProductoCommand
import ies.sequeros.dam.ad.orm.application.productos.dtos.ProductoDto
import ies.sequeros.dam.ad.orm.domain.IProductoRepository
import ies.sequeros.dam.ad.orm.domain.Producto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class AddProductoUseCase(private val repository: IProductoRepository) {
    suspend operator fun invoke(command: AddProductoCommand): ProductoDto = withContext(Dispatchers.IO) {
        val item = Producto.fromComand(command)
        repository.create(item)
        ProductoDto.fromDomain(item)
    }

    fun Producto.Companion.fromComand(command: AddProductoCommand): Producto {
        return Producto(UUID.randomUUID(),command.nombre, command.descripcion, command.categoriaId, command.precio, command.activo)
    }
}