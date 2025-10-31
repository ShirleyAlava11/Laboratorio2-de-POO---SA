public class StockInsuficienteException extends Exception {
    /**
     * Constructor que recibe un mensaje de error.
     * 
     * @param mensaje El mensaje que describe el error ocurrido
     */
    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}