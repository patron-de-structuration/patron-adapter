package exemple2;

public class Client {
    
    public static void main(String[] args) {
        Carre carre = new Carre(10);
        System.out.println("Aire du carre : " + carre.Aire());
        System.out.println("Perimetre du carre : " + carre.perimetre());

        AdaptRectangle adRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println("Aire du rectangle : " + adRectangle.Aire());
        System.out.println("Perimetre du rectangle : " + adRectangle.perimetre());
    }
}
