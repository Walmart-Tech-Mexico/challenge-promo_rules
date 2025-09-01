public class Main {
    public static void main(String[] args) {
        // Reto para el desarrollador:
        // 1. Implementar las clases Promocion y Producto.
        // 2. Implementar la lógica en AplicadorPromociones para aplicar las promociones
        //    correctamente, teniendo en cuenta las fechas y la categoría del producto.
        // 3. Implementar la resolución de conflictos entre promociones.
        // 4. Crear casos de prueba para verificar que las promociones se aplican correctamente.

        System.out.println("Reto: Implementación de Reglas de Promoción");

        // Ejemplo de uso (debe ser completado por el desarrollador)
        // Crear promociones
        // Crear productos
        // Aplicar promociones y mostrar el precio final
        // Crear promociones de ejemplo
        Date hoy = new Date(); // Fecha actual para pruebas
        Date inicioPromo1 = new Date(hoy.getTime() - 86400000); // Ayer
        Date finPromo1 = new Date(hoy.getTime() + 86400000); // Mañana
        Promocion promo1 = new Promocion("Descuento Electronica 10%", "Electronica", 0.10, inicioPromo1, finPromo1);

        Date inicioPromo2 = new Date(hoy.getTime() - 86400000 * 2); // Anteayer
        Date finPromo2 = new Date(hoy.getTime()); // Hoy
        Promocion promo2 = new Promocion("Descuento Electronica 15%", "Electronica", 0.15, inicioPromo2, finPromo2);

        Date inicioPromo3 = new Date(hoy.getTime()); // Hoy
        Date finPromo3 = new Date(hoy.getTime() + 86400000 * 2); // Pasado mañana
        Promocion promo3 = new Promocion("Descuento Ropa 20%", "Ropa", 0.20, inicioPromo3, finPromo3);

        List<Promocion> promociones = List.of(promo1, promo2, promo3);

        // Crear productos
        Producto producto1 = new Producto("Laptop", "Electronica", 1000.0);
        Producto producto2 = new Producto("Camisa", "Ropa", 50.0);

        // Aplicar promociones y mostrar precios finales (casos de prueba)
        System.out.println("Precio final para " + producto1.getNombre() + ": " +
                AplicadorPromociones.aplicarPromociones(producto1, promociones, hoy));
        // Esperado: 850.0 (max de 10% y 15%, pero promo2 termina hoy, assuming inclusive; max es 15%)

        System.out.println("Precio final para " + producto2.getNombre() + ": " +
                AplicadorPromociones.aplicarPromociones(producto2, promociones, hoy));
        // Esperado: 40.0 (20%)
    }
}

// TODO: Implementar la clase Promocion
class Promocion {
    private String nombre;
    private String categoria;
    private double descuento;
    private Date fechaInicio;
    private Date fechaFin;

    public Promocion(String nombre, String categoria, double descuento, Date fechaInicio, Date fechaFin) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.descuento = descuento;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getDescuento() {
        return descuento;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public boolean esValidaEnFecha(Date fecha) {
        return !fecha.before(fechaInicio) && !fecha.after(fechaFin);
    }
    // TODO: Implementar los métodos y atributos necesarios
}

// TODO: Implementar la clase Producto
class Producto {
    private String nombre;
    private String categoria;
    private double precio;

    public Producto(String nombre, String categoria, double precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }
    // TODO: Implementar los métodos y atributos necesarios
}

class AplicadorPromociones {
    // TODO: Implementar este método para aplicar las promociones a un producto
    //       teniendo en cuenta la fecha y la categoría.
    //       También debe resolver los conflictos entre promociones.
    public static double aplicarPromociones(Producto producto, List<Promocion> promociones, Date fecha) {
        double precioFinal = producto.getPrecio();
        double descuentoMaximo = 0.0;

        for (Promocion promocion : promociones) {
            if (producto.getCategoria().equals(promocion.getCategoria()) && promocion.esValidaEnFecha(fecha)) {
                descuentoMaximo = Math.max(descuentoMaximo, promocion.getDescuento());
            }
        }

        precioFinal = precioFinal * (1 - descuentoMaximo);
        return precioFinal;
    }
}