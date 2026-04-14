package com.example.pedidoformulario.ui.pedido

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Realizamos una clase ViewModel que define y controla los cambios del formulario.
 * Se mantienen y validan los datos del formulario en tiempo real.
 * Usamos un estado mutable de tipo PedidoUiState.
 * Cada vez que cambia un input, se copia y actualiza el estado con onChange.
 * El pedido se envía usando corrutinas en el ViewModel, y la pantalla reacciona
 * al estado para mostrar carga y mensaje de confirmación.
 * - Copy():  Se utiliza para crear una nueva copia del estado actual cambiando solo
 *  las propiedades necesarias, manteniendo la inmutabilidad de PedidoUiState.
 * - viewModelScope.launch = Se utiliza para ejecutar corrutinas dentro del ViewModel,
 *  permitiendo realizar tareas asíncronas como simular el envío del pedido sin
 *  bloquear la interfaz de usuario.
 */

class PedidoViewModel : ViewModel() {

    //Definimos a view model como el que decide como cambia el formulario.
    var uiState by mutableStateOf(PedidoUiState())
        private set

    fun onNombreChange(nuevo: String){
        uiState = uiState.copy(nombre = nuevo, nombreError = validarNombre(nuevo))
    }

    fun validarNombre(nombre: String): String? {
        return if (nombre.isBlank() || nombre.length < 3) "El nombre es requerido" else null
    }


    fun onTelefonoChange(nuevo: String){
        uiState = uiState.copy(telefono = nuevo, telefonoError = validarTelefono(nuevo))
    }

    fun validarTelefono(telefono: String): String? {
        return if (telefono.isBlank() || telefono.length < 8) "El teléfono es requerido" else null
    }

    fun onDireccionChange(nuevo: String){
        uiState = uiState.copy(direccion = nuevo, direccionError = validarDireccion(nuevo))
    }

    fun validarDireccion(direccion: String): String?{
        return if (direccion.isBlank()) "La dirección es requerida" else null
    }

    fun onProductoChange(nuevo: String){
        uiState = uiState.copy(producto = nuevo, productoError = validarProducto(nuevo))
    }

    fun validarProducto(producto: String): String?{
        return if (producto.isBlank()) "El producto es requerida" else null
    }

    fun onCantidadChange(nuevo: String){
        uiState = uiState.copy(cantidad = nuevo, cantidadError = validarCantidad(nuevo))
    }

    fun validarCantidad(cantidad: String): String?{

        val numero = cantidad.toIntOrNull()
        return when {
            cantidad.isBlank() -> "La cantidad es requerida"
            numero == null -> "Ingrese un número válido"
            numero <= 0 -> "La cantidad debe ser mayor que cero"
            else -> null
        }
    }


     fun onNotasChange(nuevo: String){
        uiState = uiState.copy(notas = nuevo)
    }

    private fun revalidarFormulario() {
        uiState = uiState.copy(
            nombreError = validarNombre(uiState.nombre),
            telefonoError = validarTelefono(uiState.telefono),
            direccionError = validarDireccion(uiState.direccion),
            productoError = validarProducto(uiState.producto),
            cantidadError = validarCantidad(uiState.cantidad)
        )
    }

    fun limpiarFormulario() {
        uiState = PedidoUiState()
    }

     fun enviarPedido(){
         revalidarFormulario()

         if (!uiState.esFormularioValido) {
             uiState = uiState.copy(
                 mensaje = "Por favor, corrige los errores del formulario",
                 enviado = false
             )
             return
         }

         uiState = uiState.copy(
             isLoading = true,
             mensaje = null,
             enviado = false
         )

         viewModelScope.launch {
             delay(2000)

             uiState = uiState.copy(
                 isLoading = false,
                 mensaje = "Pedido enviado con éxito",
                 enviado = true
             )
         }

    }
    fun consumirMensaje() {
        uiState = uiState.copy(mensaje = null)
    }




}