package globaldocs;
public class ContratoFactory extends DocumentoFactory {
    @Override
    public Documento crearDocumento(String formato) {
        return new Contrato(formato);
    }
}
