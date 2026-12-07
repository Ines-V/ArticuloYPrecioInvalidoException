public class MainArticulo{
    public static void main(String[] args) {
        Articulo articulo1=new Articulo("Mesa",74.99);

        //Actualizar el precio con valor positivo
        articulo1.actualizarPrecio(69.99);
        System.out.println("Precio correcto de: " +articulo1);

        //Actualizar el precio a cero.
        articulo1.actualizarPrecio(00.00);
        System.out.println("Precio correcto de: " +articulo1);

        //Intenta actualizarlo a un valor negativo, captura la excepción y muestra su mensaje.
        try {
            articulo1.actualizarPrecio(-15.0);
        } catch (PrecioInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        /*
         ¿Por qué PrecioInvalidoException hereda de RuntimeException?
         Porque un precio negativo es un error al ejecutarse el programa (IllegalArgumentException).


         ¿Qué diferencia hay con OperacionNoValidaException?
         OperacionNoValidaException hereda de la Exception y el compilador obliga a capturarla o declararla con throws.
         PrecioInvalidoException hereda de RuntimeException y el compilador no exige tratarla.


         ¿Cuándo conviene una excepción comprobada en lugar de una no comprobada?
         Cuando es un error previsible y el llamador debe verse obligado a contemplarlo o gestionarlo negocio críticas).


         ¿Por qué validar el precio dentro de actualizarPrecio() y no solo en la clase de prueba?
         Para proteger el valor válido del objeto en si solo se validara en la clase de prueba, otras partes del código
         podrían asignar precios negativos inválidos.
         */
    }
}
