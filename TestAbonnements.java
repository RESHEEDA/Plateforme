public class TestAbonnements {
    public static void main(String[] args) {
        Abonnement[] abonnements = new Abonnement[3];
        abonnements[0] = new AbonnementVideo("Youtube", 99, 5, true, true);
        abonnements[1] = new AbonnementMusique("Spotify", 59, 6, 25, true);
        abonnements[2] = new AbonnementJeux("Xbox Game", 199, 2, 65, 45);
        
        for (int i = 0; i < abonnements.length; i++) {
            System.out.println("\n- Abonnement " + (i + 1));
            abonnements[i].afficherInfos();
            System.out.println("Le coût mensuel calculé : " + abonnements[i].calculerCoutMensuel() + " DH");
            System.out.println("Le score de satisfaction : " + abonnements[i].calculerScoreSatisfaction() + "%");
        }
        
        System.out.println("\n   TEST DES REDUCTIONS");        
        Reducible[] reducibles = new Reducible[2];
        reducibles[0] = new AbonnementVideo("Youtube", 99, 5, true, true);
        reducibles[1] = new AbonnementMusique("Spotify", 59, 6, 25, true);
        
        System.out.println("   Test avec réduction de 20%");
        for (int i = 0; i < reducibles.length; i++) {
            Reducible r = reducibles[i];
            String type = (r instanceof AbonnementVideo) ? "Abonnement Vidéo" : "Abonnement Musique";
            System.out.println("\n" + type + ":");
            double coutOriginal;
            if (r instanceof AbonnementVideo) {
                coutOriginal = ((AbonnementVideo) r).calculerCoutMensuel();
            } else {
                coutOriginal = ((AbonnementMusique) r).calculerCoutMensuel();
            }
            System.out.println("Le coût original : " + coutOriginal + " DH");
            System.out.println("Avez-vous droit à une réduction de 20% ?" + r.estEligibleReduction(20));
            
            double coutReduit = r.appliquerReduction(20);
            System.out.println("Le coût après 20% de réduction : " + coutReduit + " DH");
            System.out.println("L'économie réalisée : " + (coutOriginal - coutReduit) + " DH");
        }
        
        System.out.println("\n   Test avec réduction de 50%");
        for (int i = 0; i < reducibles.length; i++) {
            Reducible r = reducibles[i];
            String type = (r instanceof AbonnementVideo) ? "Abonnement Vidéo" : "Abonnement Musique";
            System.out.println("\n" + type + ":");
            double coutOriginal;
            if (r instanceof AbonnementVideo) {
                coutOriginal = ((AbonnementVideo) r).calculerCoutMensuel();
            } else {
                coutOriginal = ((AbonnementMusique) r).calculerCoutMensuel();
            }
            System.out.println("Le coût original : " + coutOriginal + " DH");
            System.out.println("Avez-vous droit à une réduction de 50% ? " + r.estEligibleReduction(50));
            double coutReduit = r.appliquerReduction(50);
            System.out.println("Coût après 50% de réduction : " + coutReduit + " DH");
        }
    }
}

