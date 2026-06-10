import java.util.ArrayList;

public class ServicioOrdenamientoMezcla {

    public void ordenar(ArrayList<Predio> listaPredios, String criterio) {

        if (listaPredios == null || listaPredios.size() <= 1) {
            return;
        }

        ordenarMezcla(listaPredios, 0, listaPredios.size() - 1, criterio);
    }

    private void ordenarMezcla(ArrayList<Predio> listaPredios,
            int inicio,
            int fin,
            String criterio) {

        if (inicio < fin) {

            int mitad = (inicio + fin) / 2;

            ordenarMezcla(listaPredios, inicio, mitad, criterio);
            ordenarMezcla(listaPredios, mitad + 1, fin, criterio);

            mezclar(listaPredios, inicio, mitad, fin, criterio);
        }
    }

    private void mezclar(ArrayList<Predio> listaPredios,
            int inicio,
            int mitad,
            int fin,
            String criterio) {

        ArrayList<Predio> listaTemporal = new ArrayList<>();

        int izquierda = inicio;
        int derecha = mitad + 1;

        while (izquierda <= mitad && derecha <= fin) {

            if (obtenerValor(listaPredios.get(izquierda), criterio)
                    .compareToIgnoreCase(
                            obtenerValor(listaPredios.get(derecha), criterio)) <= 0) {

                listaTemporal.add(listaPredios.get(izquierda));
                izquierda++;

            } else {

                listaTemporal.add(listaPredios.get(derecha));
                derecha++;
            }
        }

        while (izquierda <= mitad) {
            listaTemporal.add(listaPredios.get(izquierda));
            izquierda++;
        }

        while (derecha <= fin) {
            listaTemporal.add(listaPredios.get(derecha));
            derecha++;
        }

        for (int i = 0; i < listaTemporal.size(); i++) {
            listaPredios.set(inicio + i, listaTemporal.get(i));
        }
    }

    private String obtenerValor(Predio predio, String criterio) {

        switch (criterio.toLowerCase()) {

            case "npn":
                return predio.getNumeroPredialNacional();

            case "municipio":
                return predio.getMunicipio();

            case "direccion":
                return predio.getDireccion();

            case "ficha":
                return predio.getNumeroFicha();

            default:
                return "";
        }
    }
}