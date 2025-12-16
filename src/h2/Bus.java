package h2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Bus {
    
    private ArrayList<Passenger> passengers;

    public Bus() {
        this.passengers = new ArrayList<Passenger>();
    }

    public void enterBus(Passenger p) {
        this.passengers.add(p);
    }
    
    private void exitBus() {
        for (int i = this.passengers.size() - 1; i >= 0; i--) {
            Passenger p = this.passengers.get(i);
            
            if (p.getPlanned() == p.getVisited()) {
                this.passengers.remove(i);
            }
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (Passenger p : this.passengers) {
            p.setVisited(p.getVisited() + 1);
        }

        exitBus();

        if (boarding != null) {
            for (Passenger p : boarding) {
                this.passengers.add(p);
            }
        }
    }
    
    public void nextStop() {
        nextStop(null);
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removedPassengers = new ArrayList<>();
        
        for (int i = this.passengers.size() - 1; i >= 0; i--) {
            Passenger p = this.passengers.get(i);
            
            if (!p.hasTicket()) {
                removedPassengers.add(0, p); 
                this.passengers.remove(i); 
            }
        }
        
        return removedPassengers; 
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        
        List<String> namesToTransfer = Arrays.asList(passengerNames);
        ArrayList<Passenger> transferred = new ArrayList<>();

        for (int i = this.passengers.size() - 1; i >= 0; i--) {
            Passenger p = this.passengers.get(i);
            
            if (namesToTransfer.contains(p.getName())) {
                transferred.add(0, p); 
                this.passengers.remove(i); 
            }
        }
        
        java.util.Collections.reverse(transferred);
        
        for (Passenger p : transferred) {
            otherBus.enterBus(p);
        }
    }
}