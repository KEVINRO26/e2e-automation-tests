Feature: Flujo de compra en SauceDemo
Como usuario registrado
Quiero completar un flujo completo de compra
Para verificar que el proceso de adquisicion funciona correctamente

Scenario: Compra exitosa con dos productos
Given que estoy en la pagina de login de SauceDemo
When inicio sesion con usuario "standard_user" y contrasena "secret_sauce"
Then debo estar en la pagina de productos
When agrego el primer producto al carrito
And agrego el segundo producto al carrito
And navego al carrito de compras
Then el carrito debe contener 2 productos
When procedo al checkout
And completo el formulario con nombre "John" apellido "Doe" y codigo postal "12345"
And continuo a la vista de resumen del pedido
And finalizo la compra
Then debo ver el mensaje de confirmacion "THANK YOU FOR YOUR ORDER"