package globaldocs;
public class DeclaracionFactory extends DocumentoFactory {
    @Override
    public Documento crearDocumento(String formato) {
        return new Declaracion(formato);
    }
}
