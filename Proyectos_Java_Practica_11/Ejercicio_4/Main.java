import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;

interface Observador {
    void actualizar(String mensaje);
}

class Cliente implements Observador {
    private final String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public void actualizar(String mensaje) {
        System.out.println(nombre + " recibió: " + mensaje);
    }
}

interface Estrategia {
    double aplicar(double total);
}

class SinDescuento implements Estrategia {
    public double aplicar(double total) {
        return total;
    }
}

class DescuentoPorcentaje implements Estrategia {
    private final double porcentaje;

    public DescuentoPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public double aplicar(double total) {
        return total * (1 - porcentaje / 100);
    }
}

class Tienda {
    private final List<Observador> clientes = new ArrayList<>();
    private Estrategia estrategia = new SinDescuento();
    private double total = 0;

    public void suscribir(Observador o) {
        clientes.add(o);
    }

    private void notificar(String mensaje) {
        for (Observador o : clientes) {
            o.actualizar(mensaje);
        }
    }

    public Estrategia getEstrategia() {
        return estrategia;
    }

    public void cambiarEstrategia(Estrategia nueva, String anuncio) {
        estrategia = nueva;
        notificar(anuncio);
    }

    public void agregar(double monto) {
        total += monto;
    }

    public void quitar(double monto) {
        total -= monto;
    }

    public double cobrar() {
        return estrategia.aplicar(total);
    }
}

interface Comando {
    void ejecutar();

    void deshacer();
}

class RegistrarCompra implements Comando {
    private final Tienda tienda;
    private final double monto;

    public RegistrarCompra(Tienda tienda, double monto) {
        this.tienda = tienda;
        this.monto = monto;
    }

    public void ejecutar() {
        tienda.agregar(monto);
    }

    public void deshacer() {
        tienda.quitar(monto);
    }
}

class ActivarPromocion implements Comando {
    private final Tienda tienda;
    private final Estrategia nueva;
    private final String anuncio;
    private Estrategia anterior;

    public ActivarPromocion(Tienda tienda, Estrategia nueva, String anuncio) {
        this.tienda = tienda;
        this.nueva = nueva;
        this.anuncio = anuncio;
    }

    public void ejecutar() {
        anterior = tienda.getEstrategia();
        tienda.cambiarEstrategia(nueva, anuncio);
    }

    public void deshacer() {
        tienda.cambiarEstrategia(anterior, "La promoción terminó");
    }
}

class Panel {
    private final Deque<Comando> historial = new ArrayDeque<>();

    public void ejecutar(Comando c) {
        c.ejecutar();
        historial.push(c);
    }

    public void deshacer() {
        if (!historial.isEmpty()) {
            historial.pop().deshacer();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda();
        tienda.suscribir(new Cliente("Ana"));
        tienda.suscribir(new Cliente("Luis"));
        Panel panel = new Panel();

        panel.ejecutar(new RegistrarCompra(tienda, 200));
        panel.ejecutar(new RegistrarCompra(tienda, 100));
        System.out.printf(Locale.US, "Total: S/ %.2f%n", tienda.cobrar());

        String anuncio = "¡Promoción! 20% de descuento en toda la tienda";
        panel.ejecutar(new ActivarPromocion(tienda, new DescuentoPorcentaje(20), anuncio));
        System.out.printf(Locale.US, "Total: S/ %.2f%n", tienda.cobrar());

        panel.deshacer();
        System.out.printf(Locale.US, "Total: S/ %.2f%n", tienda.cobrar());
    }
}
