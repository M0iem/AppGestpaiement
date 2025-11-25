public class CarteCredit extends Paiement { 
    private String numeroCarte; 
 
    public CarteCredit(String numeroCarte) { 
        this.numeroCarte = numeroCarte; 
    } 
 
    public void effectuerPaiement(double montant) { 
        System.out.println("Paiement de " + montant + " DH par Carte Crédit : " + numeroCarte); 
    } 
} 