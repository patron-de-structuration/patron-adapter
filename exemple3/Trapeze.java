package exemple3;

public class Trapeze {
    public float Gbase;
    public float Pbase;
    public float Hauteur;
    public float cote1;
    public float cote2;

    public Trapeze(float Gb, float Pb, float H, float c1, float c2){
        this.Gbase = Gb;
        this.Pbase = Pb;
        this.Hauteur = H;
        this.cote1 = c1;
        this.cote2 = c2;
    }

    public float Aire (float Gb, float Pb, float H) {
        return (Gb + Pb) * H / 2;
    }

    public float perimetre(float Gb, float Pb, float c1, float c2){
        return (Gb + Pb + c1 + c2);
    }
}
