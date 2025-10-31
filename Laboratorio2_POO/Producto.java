import java.util.Scanner;
import java.util.InputMismatchException;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private static int contadorProductos = 0;
    
    /**
     * Constructor de la clase Producto.
     * 
     * @param codigo El código identificador del producto
     * @param nombre El nombre del producto
     * @param precio El precio del producto
     * @param stock El stock inicial del producto
     * @throws IllegalArgumentException Si el código, nombre o precio son inválidos
     */
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo=codigo;
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
        contadorProductos++;
    }
    
    /**
     * Método para vender una cantidad del producto.
     * Este método pertenece a la clase padre Producto y aplica a todos los tipos de productos
     * 
     * @param cantidad La cantidad a vender
     * @throws StockInsuficienteException Si no hay suficiente stock
     * @throws IllegalArgumentException Si la cantidad es inválida
     */
    public void vender(int cantidad) throws StockInsuficienteException, IllegalArgumentException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a vender debe ser positiva.");
        }
        if (cantidad > this.stock) {
            throw new StockInsuficienteException("Stock insuficiente para " + this.nombre + ". Disponibles: " + this.stock);
        }
        this.stock -= cantidad;
    }
    
    /**
     * Simula el proceso de venta de un producto
     * Este método pertenece a la clase Producto y maneja la interacción con el usuario
     * 
     * @param scanner El scanner para entrada de datos
     */
    public void simularVenta(Scanner scanner) {
        try {
            System.out.println("\n--- SIMULACIÓN DE VENTA ---");
            System.out.print("¿Cuántas unidades desea comprar? ");
            int cantidad = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            // Llama al método vender() que está en esta misma clase
            this.vender(cantidad);
            System.out.println("✓ Venta exitosa. Nuevo stock: " + this.getStock());
            
        } catch (StockInsuficienteException e) {
            System.err.println("✗ Error de stock: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("✗ Error de validación: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("✗ Error: Debe ingresar un número válido");
            scanner.nextLine(); // Limpiar buffer
        }
    }
    
    /**
     * Obtiene el contador estático de productos creados.
     * 
     * @return El número total de productos instanciados
     */
    public static int getContadorProductos() {
        return contadorProductos;
    }
    
    // Getters
    public String getCodigo() {
        return codigo;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public int getStock() {
        return stock;
    }
    
    // Setters
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código es requerido.");
        }
        this.codigo = codigo;
    }
    
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es requerido.");
        }
        this.nombre = nombre;
    }
    
    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }
    
    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }
    
    /**
     * Método protegido que devuelve los detalles base del producto.
     * 
     * @return String con la información básica del producto
     */
    protected String getDetailsBase() {
        return "Código: " + codigo + ", Nombre: " + nombre + ", Precio: $" + precio + ", Stock: " + stock;
    }
    
    /**
     * @return Representación en String del producto
     */
    public String mostrarInfo() {
        return getDetailsBase();
    }
    
    /**
     * MÉTODO HEREDADO PARA REFACTORIZAR - VERSIÓN ORIGINAL
     */
    public void mostrarInfoCompleja() {
        System.out.println("***********");
        System.out.println("--- DETALLE PRODUCTO ---");
        System.out.println("ID: " + this.codigo);
        System.out.println("Nombre: " + this.nombre);
        if(this.precio > 100.00) {
            System.out.println("PRECIO (ALTO): " + this.precio);
        } else if (this.precio > 50.00 && this.precio <= 100.00) {
            System.out.println("PRECIO (MEDIO): " + this.precio);
        } else {
            System.out.println("PRECIO (BAJO): " + this.precio);
        }
        System.out.println("***********");
    }
    
    /**
     * MÉTODO REFACTORIZADO
     * Retorna información detallada del producto en formato String
     * 
     * @return String con información detallada del producto
     */
    public String getInfoDetallada() {
        String categoriaPrecio = getCategoriaPrecio();
        return "=== DETALLE PRODUCTO ===\n" +
               "ID: " + this.codigo + "\n" +
               "Nombre: " + this.nombre + "\n" +
               "Precio: $" + this.precio + " (" + categoriaPrecio + ")\n" +
               "Stock: " + this.stock + " unidades\n" +
               "========================";
    }
    
    /**
     * Determina la categoría del precio según rangos predefinidos
     * 
     * @return String con la categoría del precio
     */
    private String getCategoriaPrecio() {
        final double PRECIO_ALTO = 100.0;
        final double PRECIO_MEDIO = 50.0;
        
        if (this.precio > PRECIO_ALTO) {
            return "ALTO";
        } else if (this.precio > PRECIO_MEDIO) {
            return "MEDIO";
        } else {
            return "BAJO";
        }
    }
}