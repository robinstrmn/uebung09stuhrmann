package h1;

import java.util.ArrayList;

public class PrioListe {

    private ArrayList<Patient> myList;

    public PrioListe() {
        this.myList = new ArrayList<Patient>();
    }

    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add(p);
            return;
        }

        for (int i = 0; i < myList.size(); i++) {
            if (p.getPrio() < myList.get(i).getPrio()) {
                myList.add(i, p);
                return;
            }
        }
        
        myList.add(p);
    }

    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null; 
        }
        
        Patient nextPatient = myList.get(0);
        myList.remove(0);
        
        return nextPatient;
    }

    public int getPosition(Patient p) {
        return myList.indexOf(p);
    }
    
    public void printList() {
        System.out.println("Aktuelle PrioListe:");
        for (int i = 0; i < myList.size(); i++) {
            System.out.println("  [" + i + "]: " + myList.get(i));
        }
    }
}