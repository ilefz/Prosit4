public class Animal {
public class Animal {
    private String nom;
    private String famille;
    private int age;

    public Animal(String nom, String famille, int age) {
        this.nom = nom;
        this.famille = famille;
        setAge(age);
    }

    public String getNom() {
        return nom;
    }

    public String getFamille() {
        return famille;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("⚠️ L'âge ne peut pas être négatif. Valeur par défaut = 0");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nom='" + nom + '\'' +
                ", famille='" + famille + '\'' +
                ", age=" + age +
                '}';
    }
}

}
