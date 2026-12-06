import java.util.Locale;

interface Bebida {
    String descripcion();

    double precio();
}

class Cafe implements Bebida {
    public String descripcion() {
        return "Café";
    }

    public double precio() {
        return 5.0;
    }
}

class Te implements Bebida {
    public String descripcion() {
        return "Té";
    }

    public double precio() {
        return 3.5;
    }
}

abstract class AdicionalDecorator implements Bebida {
    protected final Bebida bebida;

    protected AdicionalDecorator(Bebida bebida) {
        this.bebida = bebida;
    }
}

class Leche extends AdicionalDecorator {
    public Leche(Bebida bebida) {
        super(bebida);
    }

    public String descripcion() {
        return bebida.descripcion() + " + leche";
    }

    public double precio() {
        return bebida.precio() + 1.5;
    }
}

class Azucar extends AdicionalDecorator {
    public Azucar(Bebida bebida) {
        super(bebida);
    }

    public String descripcion() {
        return bebida.descripcion() + " + azúcar";
    }

    public double precio() {
        return bebida.precio() + 0.5;
    }
}

class Canela extends AdicionalDecorator {
    public Canela(Bebida bebida) {
        super(bebida);
    }

    public String descripcion() {
        return bebida.descripcion() + " + canela";
    }

    public double precio() {
        return bebida.precio() + 1.0;
    }
}

class Caja {
    private static Caja instancia;
    private double total = 0;

    private Caja() {
    }

    public static Caja getInstancia() {
        if (instancia == null) {
            instancia = new Caja();
        }
        return instancia;
    }

    public void registrar(Bebida bebida) {
        total += bebida.precio();
        System.out.printf(Locale.US, "Venta: %s - S/ %.2f%n", bebida.descripcion(), bebida.precio());
    }

    public double getTotal() {
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Bebida pedido1 = new Canela(new Leche(new Cafe()));
        Bebida pedido2 = new Azucar(new Te());

        Caja.getInstancia().registrar(pedido1);
        Caja.getInstancia().registrar(pedido2);

        System.out.printf(Locale.US, "Total del día: S/ %.2f%n", Caja.getInstancia().getTotal());
        System.out.println("¿Misma caja? " + (Caja.getInstancia() == Caja.getInstancia()));
    }
}
