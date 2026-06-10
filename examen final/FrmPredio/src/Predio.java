public class Predio {

    private String numeroPredialNacional;
    private String municipio;
    private String direccion;
    private String numeroFicha;

    public Predio(String numeroPredialNacional, String municipio, String direccion, String numeroFicha) {
        this.numeroPredialNacional = numeroPredialNacional;
        this.municipio = municipio;
        this.direccion = direccion;
        this.numeroFicha = numeroFicha;
    }

    public String getNumeroPredialNacional() {
        return numeroPredialNacional;
    }

    public void setNumeroPredialNacional(String numeroPredialNacional) {
        this.numeroPredialNacional = numeroPredialNacional;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumeroFicha() {
        return numeroFicha;
    }

    public void setNumeroFicha(String numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    @Override
    public String toString() {
        return numeroPredialNacional + " - "
                + municipio + " - "
                + direccion + " - "
                + numeroFicha;
    }
}