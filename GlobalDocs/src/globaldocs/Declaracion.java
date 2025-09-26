package globaldocs;
public class Declaracion implements Documento {
    private String formato;
    public Declaracion(String formato) {
        this.formato = formato;
    }
    @Override
    public void procesar() {
        System.out.println("Procesando declaración tributaria en formato: " + formato);
    }
    @Override
    public String getFormato() {
        return formato;
    }
}
