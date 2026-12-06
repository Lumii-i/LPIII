import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

interface Dispositivo {
    void encender();

    void apagar();
}

class Luz implements Dispositivo {
    public void encender() {
        System.out.println("Luz encendida");
    }

    public void apagar() {
        System.out.println("Luz apagada");
    }
}

class Ventilador implements Dispositivo {
    public void encender() {
        System.out.println("Ventilador encendido");
    }

    public void apagar() {
        System.out.println("Ventilador apagado");
    }
}

class AireAcondicionado implements Dispositivo {
    public void encender() {
        System.out.println("Aire acondicionado encendido");
    }

    public void apagar() {
        System.out.println("Aire acondicionado apagado");
    }
}

interface Comando {
    void ejecutar();

    void deshacer();
}

class EncenderCommand implements Comando {
    private final Dispositivo dispositivo;

    public EncenderCommand(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void ejecutar() {
        dispositivo.encender();
    }

    public void deshacer() {
        dispositivo.apagar();
    }
}

class ApagarCommand implements Comando {
    private final Dispositivo dispositivo;

    public ApagarCommand(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void ejecutar() {
        dispositivo.apagar();
    }

    public void deshacer() {
        dispositivo.encender();
    }
}

class ControlRemoto {
    private final Map<Integer, Comando> botones = new HashMap<>();
    private final Deque<Comando> historial = new ArrayDeque<>();

    public void asignar(int boton, Comando comando) {
        botones.put(boton, comando);
    }

    public void presionar(int boton) {
        Comando comando = botones.get(boton);
        if (comando == null) {
            System.out.println("Botón sin comando asignado");
            return;
        }
        comando.ejecutar();
        historial.push(comando);
    }

    public void deshacerUltimo() {
        if (historial.isEmpty()) {
            System.out.println("No hay acciones para deshacer");
            return;
        }
        historial.pop().deshacer();
    }
}

public class Main {
    public static void main(String[] args) {
        Luz luz = new Luz();
        Ventilador ventilador = new Ventilador();
        AireAcondicionado aire = new AireAcondicionado();
        ControlRemoto control = new ControlRemoto();

        control.asignar(1, new EncenderCommand(luz));
        control.asignar(2, new ApagarCommand(luz));
        control.asignar(3, new EncenderCommand(ventilador));
        control.asignar(4, new EncenderCommand(aire));

        control.presionar(1);
        control.presionar(3);
        control.presionar(4);
        control.deshacerUltimo();
        control.deshacerUltimo();
        control.presionar(2);
        control.deshacerUltimo();
        control.deshacerUltimo();
        control.deshacerUltimo();
    }
}
