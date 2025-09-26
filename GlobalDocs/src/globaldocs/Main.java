package globaldocs;
import java.util.*;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean ejecutar = true;

        // Lista de paises validos
        List<String> paisesValidos = Arrays.asList("Colombia", "Mexico", "Argentina", "Chile");

        while (ejecutar) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Ingresar documentos");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");

            String opcionMenu = scanner.nextLine().trim();

            switch (opcionMenu) {
                case "1":
                    List<DocumentoConPais> documentos = new ArrayList<>();
                    boolean continuar = true;

                    while (continuar) {
                        try {
                            // Ingreso y validacion del pais
                            String pais = "";
                            while (true) {
                                System.out.print("Ingrese el pais (Colombia, Mexico, Argentina, Chile): ");
                                pais = scanner.nextLine().trim();

                                if (pais.isEmpty() || pais.matches(".*\\d.*")) {
                                    System.out.println("Error: el pais no puede estar vacio ni contener numeros.");
                                    continue;
                                }

                                if (!paisesValidos.contains(pais)) {
                                    System.out.println("Pais no valido. Intente nuevamente.");
                                    continue;
                                }
                                break;
                            }

                            // Elegir tipo de documento
                            System.out.println("\nSeleccione el tipo de documento:");
                            System.out.println("1. Factura");
                            System.out.println("2. Contrato");
                            System.out.println("3. Reporte financiero");
                            System.out.println("4. Certificado digital");
                            System.out.println("5. Declaracion tributaria");
                            System.out.print("Opcion: ");

                            int opcionDoc = Integer.parseInt(scanner.nextLine().trim());

                            DocumentoFactory factory = null;
                            switch (opcionDoc) {
                                case 1: factory = new FacturaFactory(); break;
                                case 2: factory = new ContratoFactory(); break;
                                case 3: factory = new ReporteFactory(); break;
                                case 4: factory = new CertificadoFactory(); break;
                                case 5: factory = new DeclaracionFactory(); break;
                                default:
                                    System.out.println("Opcion no valida. Intente nuevamente.");
                                    continue;
                            }

                            // Subir archivo y validar formato
                            File archivo = null;
                            String formato = "";
                            while (true) {
                                System.out.print("Ingrese la ruta del archivo a subir: ");
                                String ruta = scanner.nextLine().trim();
                                archivo = new File(ruta);

                                if (archivo.exists() && archivo.isFile()) {
                                    int i = archivo.getName().lastIndexOf('.');
                                    if (i > 0) {
                                        formato = archivo.getName().substring(i + 1).toLowerCase();
                                        System.out.println("Archivo encontrado: " + archivo.getName() + " (formato: " + formato + ")");
                                    } else {
                                        System.out.println("El archivo no tiene una extension valida. Intente nuevamente.");
                                        continue;
                                    }
                                    break;
                                } else {
                                    System.out.println("El archivo no existe o la ruta es incorrecta. Intente nuevamente.");
                                }
                            }

                            Documento doc = factory.crearDocumento(formato);
                            documentos.add(new DocumentoConPais(doc, pais));

                            // Preguntar si desea continuar
                            System.out.print("Desea anadir otro documento? (s/n): ");
                            String resp = scanner.nextLine().trim().toLowerCase();
                            if (!resp.equals("s")) {
                                continuar = false;
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Error: debe ingresar un numero valido.");
                        } catch (Exception e) {
                            System.out.println("Error inesperado: " + e.getMessage());
                        }
                    }

                    // Procesar documentos por pais
                    Map<String, List<Documento>> documentosPorPais = new HashMap<>();
                    for (DocumentoConPais dp : documentos) {
                        documentosPorPais
                            .computeIfAbsent(dp.getPais(), k -> new ArrayList<>())
                            .add(dp.getDocumento());
                    }

                    for (String pais : documentosPorPais.keySet()) {
                        ProcesadorDocumentos procesador = new ProcesadorDocumentos(pais);
                        procesador.procesarLote(documentosPorPais.get(pais));
                    }

                    System.out.println("\n=== Fin de lote. Volviendo al menu principal... ===");
                    break;

                case "2":
                    ejecutar = false;
                    System.out.println("Saliendo del sistema. Hasta luego!");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }
        }

        scanner.close();
    }
}

// Clase auxiliar para asociar documento y pais
class DocumentoConPais {
    private Documento documento;
    private String pais;

    public DocumentoConPais(Documento documento, String pais) {
        this.documento = documento;
        this.pais = pais;
    }

    public Documento getDocumento() {
        return documento;
    }

    public String getPais() {
        return pais;
    }
}
