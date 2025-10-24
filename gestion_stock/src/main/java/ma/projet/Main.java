package ma.projet;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfig.class);
        ProduitService produitService = context.getBean(ProduitService.class);
        CommandeService commandeService = context.getBean(CommandeService.class);
        LigneCommandeService ligneService = context.getBean(LigneCommandeService.class);
        CategorieService categorieService = context.getBean(CategorieService.class);

        // Création des catégories
        Categorie cat1 = new Categorie();
        cat1.setCode("C1");
        cat1.setLibelle("Catégorie 1");
        categorieService.create(cat1);

        Categorie cat2 = new Categorie();
        cat2.setCode("C2");
        cat2.setLibelle("Catégorie 2");
        categorieService.create(cat2);

        // Création des produits
        Produit p1 = new Produit();
        p1.setReference("ES12");
        p1.setPrix(120f);
        p1.setCategorie(cat1);
        produitService.create(p1);

        Produit p2 = new Produit();
        p2.setReference("ZR85");
        p2.setPrix(100f);
        p2.setCategorie(cat1);
        produitService.create(p2);

        Produit p3 = new Produit();
        p3.setReference("EE85");
        p3.setPrix(200f);
        p3.setCategorie(cat2);
        produitService.create(p3);

        // Création de la commande (commande 4, comme dans ton exemple)
        Commande c4 = new Commande();
        c4.setDate(LocalDate.of(2013, 3, 14));
        commandeService.create(c4);

        // Création des lignes de commande
        LigneCommandeProduit l1 = new LigneCommandeProduit();
        l1.setProduit(p1);
        l1.setCommande(c4);
        l1.setQuantite(7);
        ligneService.create(l1);

        LigneCommandeProduit l2 = new LigneCommandeProduit();
        l2.setProduit(p2);
        l2.setCommande(c4);
        l2.setQuantite(14);
        ligneService.create(l2);

        LigneCommandeProduit l3 = new LigneCommandeProduit();
        l3.setProduit(p3);
        l3.setCommande(c4);
        l3.setQuantite(5);
        ligneService.create(l3);

        // Affichage des détails de la commande
        System.out.println("\n--- Détails de la commande 4 ---");
        produitService.afficherDetailsCommande(c4.getId());

        context.close();
    }
}
