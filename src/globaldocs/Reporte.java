package globaldocs;
public class Reporte implements Documento {
    private String formato;
    public Reporte(String formato) {
        this.formato = formato;
    }
    @Override
    public void procesar() {
        System.out.println("Procesando reporte financiero en formato: " + formato);
    }
    @Override
    public String getFormato() {
        return formato;
    }
}
