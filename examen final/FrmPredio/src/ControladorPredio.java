import java.util.ArrayList;

public class ControladorPredio {

    private ArrayList<Predio> listaPredios;
    private ServicioArchivoPredio servicioArchivoPredio;
    private ServicioOrdenamientoMezcla servicioOrdenamientoMezcla;
    private ServicioBusquedaBinaria servicioBusquedaBinaria;
    private long tiempoBusqueda;

    public ControladorPredio() {

        listaPredios = new ArrayList<>();
        servicioArchivoPredio = new ServicioArchivoPredio();
        servicioOrdenamientoMezcla = new ServicioOrdenamientoMezcla();
        servicioBusquedaBinaria = new ServicioBusquedaBinaria();
        tiempoBusqueda = 0;
    }

    public void cargarPredios(String rutaArchivo) {

        listaPredios = servicioArchivoPredio.cargarPredios(rutaArchivo);
    }

    public ArrayList<Predio> buscarPredios(String criterio, String textoBuscado) {

        long tiempoInicial = System.nanoTime();

        servicioOrdenamientoMezcla.ordenar(listaPredios, criterio);

        ArrayList<Predio> resultados = servicioBusquedaBinaria.buscar(
                listaPredios,
                criterio,
                textoBuscado
        );

        long tiempoFinal = System.nanoTime();

        tiempoBusqueda = tiempoFinal - tiempoInicial;

        return resultados;
    }

    public long getTiempoBusqueda() {
        return tiempoBusqueda;
    }

    public ArrayList<Predio> getListaPredios() {
        return listaPredios;
    }
}