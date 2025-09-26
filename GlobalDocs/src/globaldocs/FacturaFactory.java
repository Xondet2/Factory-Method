package globaldocs;
public class FacturaFactory extends DocumentoFactory {
    @Override
    public Documento crearDocumento(String formato) {
        return new Factura(formato);
    }
}
