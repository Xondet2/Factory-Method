package globaldocs;
public class ReporteFactory extends DocumentoFactory {
    @Override
    public Documento crearDocumento(String formato) {
        return new Reporte(formato);
    }
}
