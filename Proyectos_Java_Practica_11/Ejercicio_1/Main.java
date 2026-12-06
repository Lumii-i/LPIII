import java.util.ArrayList;
import java.util.List;

interface Observador {
    void actualizar(Notificacion notificacion);
}

class Notificacion {
    private final String tipo;
    private final String mensaje;

    public Notificacion(String tipo, String mensaje) {
        this.tipo = tipo;
        this.mensaje = mensaje;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMensaje() {
        return mensaje;
    }
}

class Usuario implements Observador {
    private final String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public void actualizar(Notificacion n) {
        System.out.println(nombre + " recibió [" + n.getTipo() + "]: " + n.getMensaje());
    }
}

class CanalNotificaciones {
    private final List<Observador> suscriptores = new ArrayList<>();

    public void suscribir(Observador o) {
        if (!suscriptores.contains(o)) {
            suscriptores.add(o);
        }
    }

    public void desuscribir(Observador o) {
        suscriptores.remove(o);
    }

    public void publicar(Notificacion n) {
        for (Observador o : new ArrayList<>(suscriptores)) {
            o.actualizar(n);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        CanalNotificaciones canal = new CanalNotificaciones();
        Usuario ana = new Usuario("Ana");
        Usuario luis = new Usuario("Luis");
        Usuario rosa = new Usuario("Rosa");

        canal.suscribir(ana);
        canal.suscribir(luis);
        canal.suscribir(rosa);
        canal.publicar(new Notificacion("Promoción", "20% de descuento en laptops"));

        canal.desuscribir(luis);
        canal.publicar(new Notificacion("Actualización", "Nueva versión de la app disponible"));
    }
}
