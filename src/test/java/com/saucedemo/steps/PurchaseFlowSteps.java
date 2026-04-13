package com.saucedemo.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;

public class PurchaseFlowSteps {

    @Steps
    PurchaseStepLibrary steps;

    @Given("que estoy en la pagina de login de SauceDemo")
    public void queEstoyEnLaPaginaDeLoginDeSauceDemo() {
        steps.abrirPaginaDeLogin();
    }

    @When("inicio sesion con usuario {string} y contrasena {string}")
    public void inicioSesionConUsuarioYContrasena(String usuario, String contrasena) {
        steps.iniciarSesion(usuario, contrasena);
    }

    @Then("debo estar en la pagina de productos")
    public void deboEstarEnLaPaginaDeProductos() {
        Assert.assertTrue(
                "No se redireccionó a la página de productos",
                steps.verificarEnPaginaDeProductos()
        );
    }

    @When("agrego el primer producto al carrito")
    public void agregoElPrimerProductoAlCarrito() {
        steps.agregarPrimerProductoAlCarrito();
    }

    @And("agrego el segundo producto al carrito")
    public void agregoElSegundoProductoAlCarrito() {
        steps.agregarSegundoProductoAlCarrito();
    }

    @And("navego al carrito de compras")
    public void navegoAlCarritoDeCompras() {
        steps.irAlCarrito();
    }

    @Then("el carrito debe contener {int} productos")
    public void elCarritoDebeContener(int cantidadEsperada) {
        int cantidadReal = steps.obtenerCantidadProductosEnCarrito();
        Assert.assertEquals(
                "El carrito no contiene la cantidad esperada de productos",
                cantidadEsperada,
                cantidadReal
        );
    }

    @When("procedo al checkout")
    public void procedoAlCheckout() {
        steps.procederAlCheckout();
    }

    @And("completo el formulario con nombre {string} apellido {string} y codigo postal {string}")
    public void completoElFormulario(String nombre, String apellido, String codigoPostal) {
        steps.completarFormularioDeCheckout(nombre, apellido, codigoPostal);
    }

    @And("continuo a la vista de resumen del pedido")
    public void continuoALaVistaDeResumenDelPedido() {
        steps.continuarAlResumen();
    }

    @And("finalizo la compra")
    public void finalizoLaCompra() {
        steps.finalizarCompra();
    }

    @Then("debo ver el mensaje de confirmacion {string}")
    public void deboVerElMensajeDeConfirmacion(String mensajeEsperado) {
        String mensajeReal = steps.obtenerMensajeConfirmacion();
        // SauceDemo usa CSS text-transform: comparar en uppercase para coincidir
        Assert.assertTrue(
                "Mensaje de confirmacion esperado: '" + mensajeEsperado + "' pero fue: '" + mensajeReal + "'",
                mensajeReal.toUpperCase().contains(mensajeEsperado.toUpperCase())
        );
    }
}