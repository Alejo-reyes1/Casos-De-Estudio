package co.edu.uniquindio.observer.casoEstudioDos;

public class Producto implements Comparable<Producto> {

    private String codigo;
    private Double precio;
    private String categoria;

    public Producto(String categoria, String codigo, Double precio) {
        this.categoria = categoria;
        this.codigo = codigo;
        this.precio = precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public int compareTo(Producto o) {
        return this.precio.compareTo(o.precio);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "categoria='" + categoria + '\'' +
                ", codigo='" + codigo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
