public class Temperatura {
    private String ciudad;
    private java.time.LocalDate fecha;
    private Double valor;

    public Temperatura(String ciudad, java.time.LocalDate fecha, Double valor) {
        this.ciudad = ciudad; 
        this.fecha = fecha;
        this.valor = valor;
    }

    public String getCiudad() { return ciudad; }
    public java.time.LocalDate getFecha() { return fecha; }
    public Double getValor() { return valor; }
}
