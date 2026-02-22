package ex1;

public class TestRectangle {
    
    public static void comparerRectangle(Rectangle r1, Rectangle r2) {
        double surface1 = r1.surface();
        double surface2 = r2.surface();
        
        System.out.println("surface 1 = " + surface1);
        System.out.println("surface 2 = " + surface2);
        
        if(surface1 > surface2) {
            System.out.println(" rectangle 1 > rectangle 2");
        }
        else if(surface1 < surface2) {
            System.out.println(" rectangle 1 < rectangle 2");
        }
        else {
            System.out.println(" rectangle 1 == rectangle 2");
        }
    }
    
    public static void main(String[] args) {
        Rectangle rec1 = new Rectangle();
        rec1.affInfo();
        System.out.println();
        
        Rectangle rec2 = new Rectangle();
        rec2.setLargeur(0.2);
        rec2.setLongueur(0.7);
        rec2.affInfo();
        System.out.println();

        System.out.println("perimetre = " + rec1.perimetre());
        System.out.println("surface = " + rec1.surface());
        
        System.out.println(rec1.toString());
        
        System.out.println("\nCOMPARAISON");
        comparerRectangle(rec1, rec2);
        
        System.out.println("\n RECTANGLE 3");
        Rectangle rec3 = new Rectangle(5.0, 3.0);
        rec3.affInfo();
        
        System.out.println("\n COMPARAISON REC1 vs REC3");
        comparerRectangle(rec1, rec3);
    }
}