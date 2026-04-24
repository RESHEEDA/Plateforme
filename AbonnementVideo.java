public class AbonnementVideo extends Abonnement implements Reducible {
    private boolean optionHD;
    private boolean option4K;
    
    public AbonnementVideo(String nom, double prixBase, int nbProfils, boolean optionHD, boolean option4K) {
        super(nom, prixBase, nbProfils);
        this.optionHD = optionHD;
        this.option4K = option4K;
    }
   
    public double calculerCoutMensuel() {
        double cout = getPrixBase();
        if (optionHD) {
            cout += 10; 
        }
        if (option4K) {
            cout += 20;  
        }
        return cout;
    }
    
    public int calculerScoreSatisfaction() {
        int score = 60;
        if (optionHD) {
            score += 10;
        }
        if (option4K) {
            score += 20;
        }
        if (getNbProfils() >= 4) {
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

    public boolean isOptionHD() {
        return optionHD;
    }
    
    public void setOptionHD(boolean optionHD) {
        this.optionHD = optionHD;
    }
    
    public boolean isOption4K() {
        return option4K;
    }
    
    public void setOption4K(boolean option4K) {
        this.option4K = option4K;
    }
}
