package ma.projet.test;

import ma.projet.bean.Categorie;
import ma.projet.bean.Article;

public class TestApp {
    public static void main(String[] args) {
        
        Categorie oPR = new Categorie("Ordinateur Portable", "O PR");
        Categorie oPO = new Categorie("Ordinateur Poste", "O PO");

        
        Categorie[] categories = {oPR, oPO};

        
        Article a1 = new Article(14, "DELL INSPIRON", oPR);
        Article a2 = new Article(4, "SONY VAIO", oPR);
        Article a3 = new Article(74, "TERRA", oPO);
        Article a4 = new Article(785, "HP Compaq", oPO);

        
        Article[] articles = {a1, a2, a3, a4};

        
        for (Categorie categorie : categories) {
            System.out.println(categorie.getLibelle() + " :");
            for (Article article : articles) {
                if (article.getCategorie().getId() == categorie.getId()) {
                    System.out.println("  - " + article);
                }
            }
            System.out.println();
        }
    }
}
