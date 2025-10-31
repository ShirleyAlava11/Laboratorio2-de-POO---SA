public class ProductoAlimenticio extends Producto {
    private String fechaCaducidad;
    
    /**
     * Constructor de la clase ProductoAlimenticio.
     */
    public ProductoAlimenticio(String codigo, String nombre, double precio, String fechaCaducidad, int stock) {
        super(codigo, nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }
    
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }
    
    public void setFechaCaducidad(String fechaCaducidad) throws InventarioException {
        if (fechaCaducidad != null && fechaCaducidad.compareTo("2024-06-01") < 0) {
            throw new InventarioException("El producto está caducado.");
        } else {
            this.fechaCaducidad = fechaCaducidad;
        }
    }
    
    /**
     * @return Representación en String del producto alimenticio
     */
    public String mostrarInfo() {
        return getDetailsBase() + ", Fecha de Caducidad: " + fechaCaducidad;
    }
    
    /**
     * @return Representación detallada del producto alimenticio
     */
    public String getInfoDetallada() {
        return super.getInfoDetallada() + "\nFecha de Caducidad: " + fechaCaducidad;
    }
}