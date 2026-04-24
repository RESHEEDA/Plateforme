public class AbonnementMusique extends Abonnement implements Reducible {
    private int nbPlaylists;
    private boolean optionOffline;
    
    public AbonnementMusique(String nom, double prixBase, int nbProfils, int nbPlaylists, boolean optionOffline) {
        super(nom, prixBase, nbProfils);
        this.nbPlaylists = nbPlaylists;
        this.optionOffline = optionOffline;
    }
    
    public double calculerCoutMensuel() {
        double cout = getPrixBase();
        if (optionOffline) {
            cout += 15;  
        }
        return cout;
    }
    
    public int calculerScoreSatisfaction() {
        int score = 50;
        if (nbPlaylists > 20) {
            score += 20;
        }
        if (optionOffline) {
            score += 20;
        }
        if (getNbProfils() > 1) {
            score += 10;
        }
        return Math.min(score, 100);
    }
    
    public double appliquerReduction(double pourcentage) {
        if (estEligibleReduction(pourcentage)) {
            double coutOriginal = calculerCoutMensuel();
            double reduction = coutOriginal * (pourcentage / 100.0);
            return coutOriginal - reduction;
        }
        return calculerCoutMensuel();
    }
    
    public boolean estEligibleReduction(double pourcentage) {
        return pourcentage <= 30 && pourcentage >= 0;
    }

    public int getNbPlaylists() {
        return nbPlaylists;
    }
    
    public void setNbPlaylists(int nbPlaylists) {
        this.nbPlaylists = nbPlaylists;
    }
    
    public boolean isOptionOffline() {
        return optionOffline;
    }
    
    public void setOptionOffline(boolean optionOffline) {
        this.optionOffline = optionOffline;
    }
}
