public class ProductoElectronico extends Producto {
    private int mesesGarantia;
    
    /**
     * Constructor de la clase ProductoElectronico.
     * 
     * @param codigo El codigo identificador del producto
     * @param nombre El nombre del producto
     * @param precio El precio del producto
     * @param mesesGarantia Los meses de garantia del producto electronico
     * @throws IllegalArgumentException Si los meses de garantia son invalidos
     */
     public ProductoElectronico(String codigo, String nombre, double precio, int mesesGarantia, int stock) {
        super(codigo, nombre, precio, stock);
        setMesesGarantia(mesesGarantia);
    }
    
    /**
     * @return Los meses de garantia del producto electronico
     */
    public int getMesesGarantia(){
        return mesesGarantia;
    }
    
    /**
     * Establece los meses de garantia del producto electronico.
     * 
     * @param mesesGarantia Los nuevos meses de garantia
     * @throws IllegalArgumentException Si los meses de garantia son menores a 0
     */
    public void setMesesGarantia(int mesesGarantia){
        if(mesesGarantia < 0){
            throw new IllegalArgumentException("Los meses de garantía no pueden ser negativos");
        }
        this.mesesGarantia = mesesGarantia;
    }
    
    /**
     * @return Representación en String del producto electrónico
     */
    public String mostrarInfo(){
        return getDetailsBase() + ", Meses de Garantía: " + mesesGarantia;
    }
    
    /**
     * @return Representación detallada del producto electrónico
     */
    public String getInfoDetallada() {
        return super.getInfoDetallada() + "\nMeses de Garantía: " + mesesGarantia;
    }
}