package co.edu.uniquindio.observer.casoEstudioDos;

import java.util.*;

public class PlataformaVentas {

    private Map<String, Producto> buscarPorCodigo= new HashMap<>();
    private Set<Producto> mostrarOrden= new TreeSet<>();
    private List<Producto> insercionRapida=new LinkedList<>();
    private Map<String,Producto> filtrarCategoria=new HashMap<>();

    public Map<String, Producto> getBuscarPorCodigo() {
        return buscarPorCodigo;
    }

    public void setBuscarPorCodigo(Map<String, Producto> buscarPorCodigo) {
        this.buscarPorCodigo = buscarPorCodigo;
    }

    public Map<String, Producto> getFiltrarCategoria() {
        return filtrarCategoria;
    }

    public void setFiltrarCategoria(Map<String, Producto> filtrarCategoria) {
        this.filtrarCategoria = filtrarCategoria;
    }

    public List<Producto> getInsercionRapida() {
        return insercionRapida;
    }

    public void setInsercionRapida(List<Producto> insercionRapida) {
        this.insercionRapida = insercionRapida;
    }

    public Set<Producto> getMostrarOrden() {
        return mostrarOrden;
    }

    public void setMostrarOrden(Set<Producto> mostrarOrden) {
        this.mostrarOrden = mostrarOrden;
    }

    public void agregarProducto(Producto producto) {
        insercionRapida.addFirst(producto);
    }

    public void agregarProductoCodigo( Producto producto) {
        buscarPorCodigo.put(producto.getCodigo(), producto);
    }

    public Producto buscarProductoCodigo(String codigo) {
        return buscarPorCodigo.get(codigo);
    }

    public void agregarProductoOrden(Producto producto) {
        mostrarOrden.add(producto);
    }

    public void agregarProductoCategoria(Producto producto) {
        filtrarCategoria.put(producto.getCategoria(), producto);
    }
    public List<Producto> productosPorCategoria(String categoria) {
        List<Producto> productos=new ArrayList<>();
        Iterator<Map.Entry<String, Producto>> iterator= filtrarCategoria.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Producto> entry = iterator.next();
            if (entry.getKey().equals(categoria)) {
                productos.add(entry.getValue());
            }
        }
        return productos;
    }

    public void mostrarProductos() {
        for (Producto p : mostrarOrden) {
            System.out.println(
                    "Codigo: " + p.getCodigo() +
                            " Precio: " + p.getPrecio() +
                            " Categoria: " + p.getCategoria()
            );
        }
    }
}
