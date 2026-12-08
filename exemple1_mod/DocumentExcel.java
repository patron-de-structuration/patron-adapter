package exemple1_mod;
public class DocumentExcel implements Document{
    
    @Override 
    public int setContenu(int contenu) {
        return contenu;
    }

    @Override 
    public int dessine( ) {
        System.out.println("dessine excel");
        return 0;
    }

    @Override 
    public int imprime() {
        System.out.println("imprime excel");
        return 0;
    }
}
