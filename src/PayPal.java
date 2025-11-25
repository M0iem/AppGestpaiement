public class PayPal extends Paiement { 
    private String email; 
 
    public PayPal(String email) { 
        this.email = email; 
    } 
 
    public void effectuerPaiement(double montant) { 
        System.out.println("Paiement de " + montant + " DH via PayPal : " + email); 
    } 
} 