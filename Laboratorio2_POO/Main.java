import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIO ===");
            System.out.println("¿Qué tipo de producto desea registrar?");
            System.out.println("1. Producto Alimenticio");
            System.out.println("2. Producto Electrónico");
            System.out.print("Seleccione una opción (1-2): ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            if (opcion == 1) {
                // REGISTRAR PRODUCTO ALIMENTICIO
                System.out.println("\n--- Registro de Producto Alimenticio ---");
                
                System.out.print("Ingrese el código del producto: ");
                String codigo = scanner.nextLine();
                
                System.out.print("Ingrese el nombre del producto: ");
                String nombre = scanner.nextLine();
                
                System.out.print("Ingrese el precio del producto: ");
                double precio = scanner.nextDouble();
                scanner.nextLine(); // Limpiar buffer
                
                System.out.print("Ingrese el stock inicial: ");
                int stock = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                
                System.out.print("Ingrese la fecha de caducidad (YYYY-MM-DD): ");
                String fechaCaducidad = scanner.nextLine();
                
                // Crear el producto alimenticio
                ProductoAlimenticio producto = new ProductoAlimenticio(codigo, nombre, precio, fechaCaducidad, stock);
                
                // Mostrar detalles del producto creado
                System.out.println("\n=== PRODUCTO ALIMENTICIO REGISTRADO EXITOSAMENTE ===");
                System.out.println("Detalles del producto:");
                System.out.println("Código: " + producto.getCodigo());
                System.out.println("Nombre: " + producto.getNombre());
                System.out.println("Precio: $" + producto.getPrecio());
                System.out.println("Stock: " + producto.getStock());
                System.out.println("Fecha de Caducidad: " + producto.getFechaCaducidad());
                System.out.println("\nInformación detallada:");
                System.out.println(producto.getInfoDetallada());
                
                // Simular venta usando el método de la clase padre Producto
                producto.simularVenta(scanner);
                
            } else if (opcion == 2) {
                // REGISTRAR PRODUCTO ELECTRÓNICO
                System.out.println("\n--- Registro de Producto Electrónico ---");
                
                System.out.print("Ingrese el código del producto: ");
                String codigo = scanner.nextLine();
                
                System.out.print("Ingrese el nombre del producto: ");
                String nombre = scanner.nextLine();
                
                System.out.print("Ingrese el precio del producto: ");
                double precio = scanner.nextDouble();
                scanner.nextLine(); // Limpiar buffer
                
                System.out.print("Ingrese el stock inicial: ");
                int stock = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                
                System.out.print("Ingrese los meses de garantía: ");
                int mesesGarantia = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                
                // Crear el producto electrónico
                ProductoElectronico producto = new ProductoElectronico(codigo, nombre, precio, mesesGarantia, stock);
                
                // Mostrar detalles del producto creado
                System.out.println("\n=== PRODUCTO ELECTRÓNICO REGISTRADO EXITOSAMENTE ===");
                System.out.println("Detalles del producto:");
                System.out.println("Código: " + producto.getCodigo());
                System.out.println("Nombre: " + producto.getNombre());
                System.out.println("Precio: $" + producto.getPrecio());
                System.out.println("Stock: " + producto.getStock());
                System.out.println("Meses de Garantía: " + producto.getMesesGarantia());
                System.out.println("\nInformación detallada:");
                System.out.println(producto.getInfoDetallada());
                
                // Simular venta usando el método de la clase padre Producto
                producto.simularVenta(scanner);
                
            } else {
                System.out.println("Opción no válida.");
            }
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace(); // Esto te mostrará más detalles del error
        } 
          scanner.close();
        
        
        // Mostrar contador total de productos
        System.out.println("\nTotal de productos creados: " + Producto.getContadorProductos());
        System.out.println("=== PROGRAMA FINALIZADO ===");
    }
}