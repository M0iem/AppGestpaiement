public class GestionPaiementApp { 
    public static void main(String[] args) { 
        Commande c1 = new Commande(500, new CarteCredit("1234-5678-9000")); 
        Commande c2 = new Commande(800, new PayPal("user@mail.com")); 
 
        c1.processPayment(); 
        c2.processPayment(); 
    } 
}