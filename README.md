24.	Articulo y PrecioInvalidoException 

Crea la excepción PrecioInvalidoException, no comprobada (hereda de RuntimeException), y la clase Articulo con los atributos privados nombre y precio. 

•	actualizarPrecio(double nuevoPrecio) lanza PrecioInvalidoException si el precio es negativo. 

•	El precio cero está permitido. 

•	Si el precio es correcto, actualiza el atributo. 

Clase de prueba: MainArticulo. Realiza estas pruebas: 

•	Actualiza el precio a un valor positivo. 

•	Actualiza el precio a cero. 

•	Intenta actualizarlo a un valor negativo, captura la excepción y muestra su mensaje. 

•	Comprueba que el compilador no obliga a usar try-catch ni throws. 

Anota en comentarios las respuestas a estas preguntas: 

•	¿Por qué PrecioInvalidoException hereda de RuntimeException? 

•	¿Qué diferencia hay con OperacionNoValidaException? 

•	¿Cuándo conviene una excepción comprobada en lugar de una no comprobada? 

•	¿Por qué validar el precio dentro de actualizarPrecio() y no solo en la clase de prueba? 
