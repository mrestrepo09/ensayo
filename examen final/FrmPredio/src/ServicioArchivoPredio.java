import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

public class ServicioArchivoPredio {

    public ArrayList<Predio> cargarPredios(String rutaArchivo) {

        ArrayList<Predio> listaPredios = new ArrayList<>();

        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            archivo = new File("predios.csv");
        }

        if (!archivo.exists()) {
            archivo = new File("src/predios.csv");
        }

        try {
            BufferedReader lectorArchivo = new BufferedReader(new FileReader(archivo));

            String linea;
            boolean primeraLinea = true;

            while ((linea = lectorArchivo.readLine()) != null) {

                if (primeraLinea) {
                    primeraLinea = false;

                    if (linea.toLowerCase().contains("npn")) {
                        continue;
                    }
                }

                String[] datos = linea.split(",", -1);

                if (datos.length >= 4) {

                    Predio predio = new Predio(
                            datos[0].trim(),
                            datos[1].trim(),
                            datos[2].trim(),
                            datos[3].trim()
                    );

                    listaPredios.add(predio);
                }
            }

            lectorArchivo.close();

        } catch (Exception excepcion) {
            System.out.println("Error al cargar los predios: " + excepcion.getMessage());
        }

        return listaPredios;
    }
}