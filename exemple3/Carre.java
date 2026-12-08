package exemple3;

public class Carre implements Icarre{
    
    public float cote;

    public Carre(float cote) {
        this.cote = cote;
    }
    
    public float Aire() {
        return cote * cote;
    }

    public float perimetre() {
        return 4 * cote;
    }
}
