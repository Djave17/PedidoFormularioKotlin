package com.example.pedidoformulario.ui.pedido

data class PedidoUiState(
    val nombre: String = "",
    val telefono: String = "",
    val direccion: String = "",
    val producto: String = "",
    val cantidad: String = "",
    val notas: String = "",

    val nombreError: String? = null,
    val telefonoError: String? = null,
    val direccionError: String? = null,
    val cantidadError: String? = null,

    val isLoading: Boolean = false,
    val mensaje: String? = null,
    val enviado: Boolean = false,
    val productoError: String? = null
)
{
    val esFormularioValido: Boolean
        get() =
            nombre.isNotBlank() && telefono.isNotBlank() && direccion.isNotBlank() && producto.isNotBlank() &&
                    cantidad.isNotBlank() && nombreError == null && telefonoError == null && direccionError == null &&
                    cantidadError == null && !isLoading && productoError == null
}