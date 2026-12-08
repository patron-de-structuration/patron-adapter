package exemple3;

public class AdaptTrapeze implements Icarre{

    Trapeze trap;
    public AdaptTrapeze(Trapeze trap){
        super();
        this.trap = trap;
    }

    @Override 
    public float Aire() {
        return trap.Aire(trap.Gbase, trap.Pbase, trap.Hauteur);
    }

    @Override
    public float perimetre() {
        return trap.perimetre(trap.Gbase, trap.Pbase, trap.cote1, trap.cote2);
    }
    
}
