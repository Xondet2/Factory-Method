package globaldocs;
public class Contrato implements Documento {
    private String formato;
    public Contrato(String formato) {
        this.formato = formato;
    }
    @Override
    public void procesar() {
        System.out.println("Procesando contrato en formato: " + formato);
    }
    @Override
    public String getFormato() {
        return formato;
    }
}
