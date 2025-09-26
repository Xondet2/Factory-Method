package globaldocs;
public class Factura implements Documento {
    private String formato;
    public Factura(String formato) {
        this.formato = formato;
    }
    @Override
    public void procesar() {
        System.out.println("Procesando factura en formato: " + formato);
    }
    @Override
    public String getFormato() {
        return formato;
    }
}
