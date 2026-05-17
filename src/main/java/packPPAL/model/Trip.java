package packPPAL.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "trip")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    private String descripcion;

    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private Date fecha;

    private Double costo;

    private Integer destacado;

    private Integer calificacion;

    private String imagen = "no-image.png";

    private String detalles;

    // CAMPO QUE FALTABA EN LA TABLA
    private String estatus;

    // RELACION CON CATEGORIA
    
    @ManyToOne
    @JoinColumn(name="idCategoria")
    private Categoria categoria;

    // =========================
    // TO STRING
    // =========================

    @Override
    public String toString() {
        return "Trip ["
                + "id=" + id
                + ", nombre=" + nombre
                + ", descripcion=" + descripcion
                + ", fecha=" + fecha
                + ", costo=" + costo
                + ", destacado=" + destacado
                + ", calificacion=" + calificacion
                + ", imagen=" + imagen
                + ", categoria=" + categoria
                + ", estatus=" + estatus
                + ", detalles=" + detalles
                + "]";
    }

    // =========================
    // GETTERS Y SETTERS
    // =========================

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public Integer getDestacado() {
        return destacado;
    }

    public void setDestacado(Integer destacado) {
        this.destacado = destacado;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

}