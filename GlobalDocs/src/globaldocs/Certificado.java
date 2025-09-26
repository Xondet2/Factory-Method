package globaldocs;
public class Certificado implements Documento {
    private String formato;
    public Certificado(String formato) {
        this.formato = formato;
    }
    @Override
    public void procesar() {
        System.out.println("Procesando certificado digital en formato: " + formato);
    }
    @Override
    public String getFormato() {
        return formato;
    }
}
