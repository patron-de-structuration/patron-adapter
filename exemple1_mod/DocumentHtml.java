package exemple1_mod;
public class DocumentHtml implements Document{
    
    @Override 
    public int setContenu(int contenu) {
        return contenu;
    }

    @Override 
    public int dessine( ) {
        System.out.println("dessine html");
        return 0;
    }

    @Override 
    public int imprime() {
        System.out.println("imprime html");
        return 0;
    }
}
