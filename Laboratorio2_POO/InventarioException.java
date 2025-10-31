public class InventarioException extends Exception {
    
    /**
     * Constructor que recibe un mensaje de error.
     * 
     * @param mensaje El mensaje que describe el error ocurrido
     */
    public InventarioException(String mensaje) {
        super(mensaje);
    }
}