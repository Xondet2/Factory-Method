package globaldocs;
import java.util.*;
public class ProcesadorDocumentos {
    private String pais;
    public ProcesadorDocumentos(String pais) {
        this.pais = pais;
    }
    public void procesarLote(List<Documento> documentos) {
        System.out.println("Procesando lote de documentos para el país: " + pais);
        for (Documento doc : documentos) {
            try {
                validarPais();
                doc.procesar();
            } catch (Exception e) {
                System.out.println("Error procesando documento: " + e.getMessage());
            }
        }
    }
    private void validarPais() throws Exception {
        List<String> paisesValidos = Arrays.asList("Colombia", "Mexico", "Argentina", "Chile");
        if (!paisesValidos.contains(pais)) {
            throw new Exception("El país " + pais + " no está autorizado para el procesamiento.");
        }
    }
}
