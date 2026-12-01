// El capitan de la nave, el que manda a votar cuando hay emergencia
public class Capitan extends Tripulante {

    public Capitan(String nombre) {
        super(nombre, "capitan");
    }

    @Override
    public void habilidadEspecial() {
        System.out.println("Puedo llamar a todos para votar super rapido.");
    }

    // Convoca la votación de la nave.
    public void convocarVotacion(/*Nave nave*/) {
        System.out.println("¡Reunion de emergencia! ¡A votar!");
        // nave.iniciarVotacion();
    }
}
