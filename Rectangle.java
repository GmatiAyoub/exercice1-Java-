package ex1;

public class Rectangle {
    private double longueur;
    private double largeur;
    
    public Rectangle() {
        this.longueur = 0.0;
        this.largeur = 0.0;
    }
    
    public Rectangle(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }
    
    public double getLongueur() {
        return longueur;
    }
    
    public double getLargeur() {
        return largeur;
    }
    
    public void setLongueur(double longueur) {
        if (longueur >= 0) {
            this.longueur = longueur;
        } else {
            System.out.println("longueur négative!!!!!!!");
        }
    }
    
    public void setLargeur(double largeur) {
        if (largeur >= 0) {
            this.largeur = largeur;
        } else {
            System.out.println("largeur négativee!!!!!!!");
        }
    }
    
    public double perimetre() {
        return 2 * (longueur + largeur);
    }
    
    public double surface() {
        return longueur * largeur;
    }
    
    public void affInfo() {
        System.out.println("Rectangle :");
        System.out.println("  longueur : " + longueur);
        System.out.println("  largeur  : " + largeur);
        System.out.println("  perimetre: " + perimetre());
        System.out.println("  surface  : " + surface());
    }
    
    public String toString() {
        return "Rectangle[longueur=" + longueur + ", largeur=" + largeur + 
               ", surface=" + surface() + ", perimetre=" + perimetre() + "]";
    }
}