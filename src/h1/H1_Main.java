package h1;

public class H1_Main {

    public static void main(String[] args) {


        PrioListe wartezimmer = new PrioListe();
        
        Patient a = new Patient("A", 1);
        Patient b = new Patient("B", 10);
        
        wartezimmer.addPatient(a);
        wartezimmer.addPatient(b);


        Patient aufgerufen = wartezimmer.getNextPatient();
        System.out.println("Aufgerufen: " + aufgerufen.getName());
        


        System.out.println("Position von B: " + wartezimmer.getPosition(b));
    }
}
