import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

class Producto {
    private final String nombre;
    private final double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
}

interface EstrategiaDescuento {
    double calcular(List<Producto> productos);

    String nombre();
}

class SinDescuento implements EstrategiaDescuento {
    public double calcular(List<Producto> productos) {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public String nombre() {
        return "Sin descuento";
    }
}

class DescuentoFijo implements EstrategiaDescuento {
    public double calcular(List<Producto> productos) {
        return new SinDescuento().calcular(productos) * 0.9;
    }

    public String nombre() {
        return "Descuento fijo (10%)";
    }
}

class DescuentoPorcentual implements EstrategiaDescuento {
    public double calcular(List<Producto> productos) {
        Map<String, Integer> conteo = new HashMap<>();
        for (Producto p : productos) {
            conteo.merge(p.getNombre(), 1, Integer::sum);
        }
        double total = 0;
        for (Producto p : productos) {
            if (conteo.get(p.getNombre()) >= 2) {
                total += p.getPrecio() * 0.7;
            } else {
                total += p.getPrecio();
            }
        }
        return total;
    }

    public String nombre() {
        return "Descuento porcentual (2 iguales, 30%)";
    }
}

class DescuentoPorcentualAcumulado implements EstrategiaDescuento {
    public double calcular(List<Producto> productos) {
        double total = new SinDescuento().calcular(productos);
        if (productos.size() >= 3) {
            double menor = Double.MAX_VALUE;
            for (Producto p : productos) {
                menor = Math.min(menor, p.getPrecio());
            }
            total -= menor * 0.5;
        }
        return total;
    }

    public String nombre() {
        return "Descuento acumulado (desde 3 productos, 50% al más barato)";
    }
}

class CalculadoraDePrecios {
    private EstrategiaDescuento estrategia;

    public void setEstrategia(EstrategiaDescuento estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularTotal(List<Producto> productos) {
        return estrategia.calcular(productos);
    }
}

public class Main {
    public static void main(String[] args) {
        List<Producto> carrito = new ArrayList<>();
        carrito.add(new Producto("Mouse", 40));
        carrito.add(new Producto("Mouse", 40));
        carrito.add(new Producto("Teclado", 80));
        carrito.add(new Producto("Audífonos", 60));

        EstrategiaDescuento[] estrategias = {
            new SinDescuento(),
            new DescuentoFijo(),
            new DescuentoPorcentual(),
            new DescuentoPorcentualAcumulado()
        };

        CalculadoraDePrecios calculadora = new CalculadoraDePrecios();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println();
            for (int i = 0; i < estrategias.length; i++) {
                System.out.println((i + 1) + ". " + estrategias[i].nombre());
            }
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= estrategias.length) {
                calculadora.setEstrategia(estrategias[opcion - 1]);
                System.out.printf(Locale.US, "Total: S/ %.2f%n", calculadora.calcularTotal(carrito));
            }
        } while (opcion != 0);
    }
}
