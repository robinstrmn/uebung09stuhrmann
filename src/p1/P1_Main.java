package p1;

import java.util.Random;

public class P1_Main {
	
    public static int[] randomArray(int x) {
    
    	int[] myarr = new int[x];
    	
    	
    	Random zufallsgenerator = new Random();
    	
    	for (int i = 0; i < x; i++) {
 
    		myarr[i] = zufallsgenerator.nextInt(); 
    	}

    	return myarr;
    }
    

    public static void main(String[] args) {
        int x = 5;
        int[] zufallswerte = randomArray(x);
        
        System.out.println("Zufälliges Array der Größe " +x + ":");
        for (int wert : zufallswerte) {
            System.out.println(wert);
        }
    }
}