package exemple3;

public class Client2 {
    
    public static void main(String[] args) {
        Carre carre = new Carre(10);
        System.out.println("Aire du carre : " + carre.Aire());
        System.out.println("Perimetre du carre : " + carre.perimetre());

        AdaptRectangle adRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println("Aire du rectangle : " + adRectangle.Aire());
        System.out.println("Perimetre du rectangle : " + adRectangle.perimetre());

        AdaptTrapeze adTrapeze = new AdaptTrapeze(new Trapeze(10,8,5, 7, 6));
        System.out.println("Aire du Trapeze : " + adTrapeze.Aire());
        System.out.println("Perimetre du Trapeze : " + adTrapeze.perimetre());

    }
}
