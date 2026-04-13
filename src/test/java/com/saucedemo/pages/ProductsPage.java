package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductsPage extends PageObject {

    public boolean estaEnPaginaDeProductos() {
        return getDriver().getCurrentUrl().contains("inventory.html");
    }

    public void agregarPrimerProductoAlCarrito() {
        // Sauce Labs Backpack: primer producto en orden alfabetico
        getDriver().findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();
    }

    public void agregarSegundoProductoAlCarrito() {
        // Sauce Labs Bike Light: segundo producto en orden alfabetico
        getDriver().findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-bike-light']")).click();
    }

    public void irAlCarrito() {
        // Navegar directamente a la pagina del carrito (mas confiable que click en el icono)
        getDriver().get("https://www.saucedemo.com/cart.html");
    }
}