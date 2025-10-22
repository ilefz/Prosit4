public class Zoo {
    private Animal[] animaux;
    private int nbAnimaux;
    private int capaciteMax;

    public Zoo(int capaciteMax) {
        this.capaciteMax = capaciteMax;
        this.animaux = new Animal[capaciteMax];
        this.nbAnimaux = 0;
    }

    public boolean isZooFull() {
        return nbAnimaux >= capaciteMax;
    }

    public void addAnimal(Animal a) {
        if (isZooFull()) {
            System.out.println(" Impossible d’ajouter : " + a.getNom());
        } else {
            animaux[nbAnimaux] = a;
            nbAnimaux++;
            System.out.println("Animal ajouté : " + a.getNom());
        }
    }

    public void afficherAnimaux() {
        System.out.println("Liste des animaux du zoo :");
        for (int i = 0; i < nbAnimaux; i++) {
            System.out.println(animaux[i]);
        }
    }
}
