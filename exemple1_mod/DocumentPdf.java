package exemple1_mod;
public class DocumentPdf implements Document{

    @Override 
    public int setContenu(int contenu) {
        return contenu;
    }

    @Override 
    public int dessine( ) {
        System.out.println("dessine pdf");
        return 0;
    }

    @Override 
    public int imprime() {
        System.out.println("imprime pdf");
        return 0;
    }
}