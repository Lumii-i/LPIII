interface Comando {
    void ejecutar();
}

class Televisor {
    private boolean encendido = false;
    private int volumen = 10;
    private int canal = 1;

    public void encender() {
        encendido = true;
        System.out.println("TV encendido (canal " + canal + ", volumen " + volumen + ")");
    }

    public void apagar() {
        encendido = false;
        System.out.println("TV apagado");
    }

    public void subirVolumen() {
        if (!encendido) {
            System.out.println("El TV está apagado");
            return;
        }
        volumen = Math.min(100, volumen + 5);
        System.out.println("Volumen: " + volumen);
    }

    public void bajarVolumen() {
        if (!encendido) {
            System.out.println("El TV está apagado");
            return;
        }
        volumen = Math.max(0, volumen - 5);
        System.out.println("Volumen: " + volumen);
    }

    public void siguienteCanal() {
        if (!encendido) {
            System.out.println("El TV está apagado");
            return;
        }
        canal = canal % 20 + 1;
        System.out.println("Canal: " + canal);
    }
}

class EncenderCommand implements Comando {
    private final Televisor tv;

    public EncenderCommand(Televisor tv) {
        this.tv = tv;
    }

    public void ejecutar() {
        tv.encender();
    }
}

class ApagarCommand implements Comando {
    private final Televisor tv;

    public ApagarCommand(Televisor tv) {
        this.tv = tv;
    }

    public void ejecutar() {
        tv.apagar();
    }
}

class SubirVolumenCommand implements Comando {
    private final Televisor tv;

    public SubirVolumenCommand(Televisor tv) {
        this.tv = tv;
    }

    public void ejecutar() {
        tv.subirVolumen();
    }
}

class BajarVolumenCommand implements Comando {
    private final Televisor tv;

    public BajarVolumenCommand(Televisor tv) {
        this.tv = tv;
    }

    public void ejecutar() {
        tv.bajarVolumen();
    }
}

class SiguienteCanalCommand implements Comando {
    private final Televisor tv;

    public SiguienteCanalCommand(Televisor tv) {
        this.tv = tv;
    }

    public void ejecutar() {
        tv.siguienteCanal();
    }
}

class ControlRemoto {
    private Comando comando;

    public void setComando(Comando comando) {
        this.comando = comando;
    }

    public void presionarBoton() {
        comando.ejecutar();
    }
}

public class Main {
    public static void main(String[] args) {
        Televisor tv = new Televisor();
        ControlRemoto control = new ControlRemoto();

        control.setComando(new EncenderCommand(tv));
        control.presionarBoton();

        control.setComando(new SubirVolumenCommand(tv));
        control.presionarBoton();
        control.presionarBoton();

        control.setComando(new SiguienteCanalCommand(tv));
        control.presionarBoton();

        control.setComando(new BajarVolumenCommand(tv));
        control.presionarBoton();

        control.setComando(new ApagarCommand(tv));
        control.presionarBoton();
    }
}
