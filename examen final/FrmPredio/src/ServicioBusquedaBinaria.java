import java.util.ArrayList;

public class ServicioBusquedaBinaria {

    public ArrayList<Predio> buscar(ArrayList<Predio> listaPredios, String criterio, String textoBuscado) {

        ArrayList<Predio> resultados = new ArrayList<>();

        if (listaPredios == null || listaPredios.isEmpty()) {
            return resultados;
        }

        if (textoBuscado == null || textoBuscado.trim().isEmpty()) {
            return resultados;
        }

        String textoNormalizado = textoBuscado.trim().toLowerCase();

        int posicionEncontrada = buscarPosicion(listaPredios, criterio, textoNormalizado);

        if (posicionEncontrada == -1) {
            return resultados;
        }

        int posicionIzquierda = posicionEncontrada;

        while (posicionIzquierda >= 0
                && obtenerValor(listaPredios.get(posicionIzquierda), criterio)
                        .toLowerCase()
                        .contains(textoNormalizado)) {

            posicionIzquierda--;
        }

        int posicionDerecha = posicionEncontrada;

        while (posicionDerecha < listaPredios.size()
                && obtenerValor(listaPredios.get(posicionDerecha), criterio)
                        .toLowerCase()
                        .contains(textoNormalizado)) {

            posicionDerecha++;
        }

        for (int posicion = posicionIzquierda + 1; posicion < posicionDerecha; posicion++) {
            resultados.add(listaPredios.get(posicion));
        }

        return resultados;
    }

    private int buscarPosicion(ArrayList<Predio> listaPredios, String criterio, String textoBuscado) {

        int inicio = 0;
        int fin = listaPredios.size() - 1;

        while (inicio <= fin) {

            int mitad = (inicio + fin) / 2;

            String valorMedio = obtenerValor(listaPredios.get(mitad), criterio).toLowerCase();

            if (valorMedio.contains(textoBuscado)) {
                return mitad;
            }

            if (valorMedio.compareTo(textoBuscado) < 0) {
                inicio = mitad + 1;
            } else {
                fin = mitad - 1;
            }
        }

        return -1;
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