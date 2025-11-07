package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {
    private Usuario usuario;
    private MaterialBibliografico material;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private double multa;

    public Prestamo(Usuario usuario, MaterialBibliografico material) {
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucionEsperada = fechaPrestamo.plusDays(7); // 7 días de préstamo
        this.fechaDevolucionReal = null;
        this.multa = 0.0;
    }

    public Usuario getUsuario() { return usuario; }
    public MaterialBibliografico getMaterial() { return material; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public double getMulta() { return multa; }

    public void devolver() {
        this.fechaDevolucionReal = LocalDate.now();
        if (fechaDevolucionReal.isAfter(fechaDevolucionEsperada)) {
            long diasRetraso = ChronoUnit.DAYS.between(fechaDevolucionEsperada, fechaDevolucionReal);
            this.multa = diasRetraso * 1.0; // 1 unidad por día de retraso
        }
        material.setDisponible(true);
    }

    @Override
    public String toString() {
        String estado = (fechaDevolucionReal == null) ? "Pendiente" : "Devuelto";
        return "Usuario: " + usuario.getNombre() + ", Material: " + material.getTitulo() + ", Fecha Préstamo: " + fechaPrestamo + ", Fecha Esperada: " + fechaDevolucionEsperada + ", Estado: " + estado + ", Multa: " + multa;
    }
}