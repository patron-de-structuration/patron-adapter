package exemple1_mod;

public class ServeurWeb {
    public static void main(String[] args) {
        Document docPdf = new DocumentPdf();
        docPdf.setContenu(10);
        docPdf.dessine();
        docPdf.imprime();

        Document docHtml = new DocumentHtml();
        docHtml.setContenu(20);
        docHtml.dessine();
        docHtml.imprime();

        Document docExcel = new DocumentExcel();
        docExcel.setContenu(30);
        docExcel.dessine();
        docExcel.imprime();
    }
}
