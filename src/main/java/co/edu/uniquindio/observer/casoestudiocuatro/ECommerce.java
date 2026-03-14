package co.edu.uniquindio.observer.casoestudiocuatro;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class ECommerce {

    private Map<String,Producto> buscarProductoCodigo=new HashMap<>();
    private Map<String,Producto> mostrarOrdenProucto=new TreeMap<>();
    private Map<String,Producto> insertarProductos=new LinkedHashMap<>();

    public ECommerce() {
    }

    public Map<String, Producto> getBuscarProductoCodigo() {
        return buscarProductoCodigo;
    }

    public void setBuscarProductoCodigo(Map<String, Producto> buscarProductoCodigo) {
        this.buscarProductoCodigo = buscarProductoCodigo;
    }

    public Map<String, Producto> getInsertarProductos() {
        return insertarProductos;
    }

    public void setInsertarProductos(Map<String, Producto> insertarProductos) {
        this.insertarProductos = insertarProductos;
    }

    public Map<String, Producto> getMostrarOrdenProucto() {
        return mostrarOrdenProucto;
    }

    public void setMostrarOrdenProucto(Map<String, Producto> mostrarOrdenProucto) {
        this.mostrarOrdenProucto = mostrarOrdenProucto;
    }

    public void agregarProducto(Producto producto,String codigo) {
        buscarProductoCodigo.put(codigo,producto);
        mostrarOrdenProucto.put(codigo,producto);
    }

    public Producto buscarProductoCodigo(String codigo) {
        return buscarProductoCodigo.get(codigo);
    }

    public String mostrarOrdenProucto() {
        String orden="";
        for(Map.Entry<String,Producto> producto:mostrarOrdenProucto.entrySet()){
            orden+=producto.getKey()+" "+producto.getValue().toString()+" ";
        }
        return orden;
    }

    public void agregarProductoLinked(Producto producto,String codigo) {
        insertarProductos.put(codigo,producto);
    }
}
