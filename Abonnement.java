public abstract class Abonnement {
    private String nom;
    private double prixBase;
    private int nbProfils;
    
    public Abonnement(String nom, double prixBase, int nbProfils) {
        this.nom = nom;
        
        if (prixBase <= 0) {
            this.prixBase = 10;
        } else {
            this.prixBase = prixBase;
        }
        
        if (nbProfils <= 0) {
            this.nbProfils = 1;
        } else {
            this.nbProfils = nbProfils;
        }
    }
    
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrixBase() {
        return prixBase;
    }
    
    public void setPrixBase(double prixBase) {
        if (prixBase <= 0) {
            this.prixBase = 10;
        } else {
            this.prixBase = prixBase;
        }
    }

    public int getNbProfils() {
        return nbProfils;
    }
    
    public void setNbProfils(int nbProfils) {
        if (nbProfils <= 0) {
            this.nbProfils = 1;
        } else {
            this.nbProfils = nbProfils;
        }
    }
    
    public boolean estPartageFamilial() {
        return nbProfils >= 3;
    }
    
    public void afficherInfos() {
        System.out.println("Les informations de l'abonnement :");
        System.out.println("- Le nom : " + nom);
        System.out.println("- Le prix de base : " + prixBase + " DH");
        System.out.println("- Le nombre de profils : " + nbProfils);
        System.out.println("- Le partage familial : " + (estPartageFamilial() ? "Oui" : "Non"));
    }
    
    public abstract double calculerCoutMensuel();
    public abstract int calculerScoreSatisfaction();
}
