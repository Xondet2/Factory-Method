package globaldocs;
public class CertificadoFactory extends DocumentoFactory {
    @Override
    public Documento crearDocumento(String formato) {
        return new Certificado(formato);
    }
}
