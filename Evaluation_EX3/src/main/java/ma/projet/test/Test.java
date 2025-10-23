package ma.projet.test;package ma.projet.test;



import ma.projet.beans.Femme;import ma.projet.beans.Femme;

import ma.projet.beans.Homme;import ma.projet.beans.Homme;

import ma.projet.beans.Mariage;import ma.projet.beans.Mariage;

import ma.projet.service.FemmeService;import ma.projet.service.FemmeService;

import ma.projet.service.HommeService;import ma.projet.service.HommeService;

import ma.projet.service.MariageService;import ma.projet.service.MariageService;

import ma.projet.util.HibernateUtil;import ma.projet.util.HibernateUtil;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;import org.springframework.context.annotation.AnnotationConfigApplicationContext;



import java.time.LocalDate;import java.time.LocalDate;

import java.util.Arrays;import java.util.Arrays;



/**/**

 * Classe de test pour démontrer les fonctionnalités du système de gestion des mariages * Classe de test pour démontrer les fonctionnalités du système de gestion des mariages

 */ */

public class Test {public class TestGestionMariage {



    private static FemmeService femmeService;    private static FemmeService femmeService;

    private static HommeService hommeService;    private static HommeService hommeService;

    private static MariageService mariageService;    private static MariageService mariageService;

    private static AnnotationConfigApplicationContext context;    private static AnnotationConfigApplicationContext context;



    /**    /**

     * Point d'entrée principal     * Point d'entrée principal

     */     */

    public static void main(String[] args) {    public static void main(String[] args) {

        initialiserContexte();        initialiserContexte();

        creerDonneesTest();        creerDonneesTest();

        executerTestsFonctionnels();        executerTestsFonctionnels();

        fermerContexte();        fermerContexte();

    }    }



    /**    /**

     * Initialisation du contexte Spring et des services     * Initialisation du contexte Spring et des services

     */     */

    private static void initialiserContexte() {    private static void initialiserContexte() {

        context = new AnnotationConfigApplicationContext(HibernateUtil.class);        context = new AnnotationConfigApplicationContext(HibernateUtil.class);

        femmeService = context.getBean(FemmeService.class);        femmeService = context.getBean(FemmeService.class);

        hommeService = context.getBean(HommeService.class);        hommeService = context.getBean(HommeService.class);

        mariageService = context.getBean(MariageService.class);        mariageService = context.getBean(MariageService.class);

    }



    /**        Femme f1 = new Femme(); f1.setCin("F001"); f1.setNom("Salima"); f1.setPrenom("Rami"); f1.setDateNaissance(LocalDate.of(1965, 3, 12));

     * Crée les données de test pour le système        Femme f2 = new Femme(); f2.setCin("F002"); f2.setNom("Amal"); f2.setPrenom("Ali"); f2.setDateNaissance(LocalDate.of(1970, 7, 5));

     */        Femme f3 = new Femme(); f3.setCin("F003"); f3.setNom("Wafa"); f3.setPrenom("Alaoui"); f3.setDateNaissance(LocalDate.of(1980, 11, 4));

    private static void creerDonneesTest() {        Femme f4 = new Femme(); f4.setCin("F004"); f4.setNom("Karima"); f4.setPrenom("Alami"); f4.setDateNaissance(LocalDate.of(1968, 9, 3));

        // Création des femmes        Femme f5 = new Femme(); f5.setCin("F005"); f5.setNom("Sara"); f5.setPrenom("Ben"); f5.setDateNaissance(LocalDate.of(1975, 6, 10));

        Femme f1 = new Femme(); f1.setCin("F001"); f1.setNom("Salima"); f1.setPrenom("Rami"); f1.setDateNaissance(LocalDate.of(1965, 3, 12));

        Femme f2 = new Femme(); f2.setCin("F002"); f2.setNom("Amal"); f2.setPrenom("Ali"); f2.setDateNaissance(LocalDate.of(1970, 7, 5));        Arrays.asList(f1, f2, f3, f4, f5).forEach(femmeService::create);

        Femme f3 = new Femme(); f3.setCin("F003"); f3.setNom("Wafa"); f3.setPrenom("Alaoui"); f3.setDateNaissance(LocalDate.of(1980, 11, 4));

        Femme f4 = new Femme(); f4.setCin("F004"); f4.setNom("Karima"); f4.setPrenom("Alami"); f4.setDateNaissance(LocalDate.of(1968, 9, 3));

        Femme f5 = new Femme(); f5.setCin("F005"); f5.setNom("Sara"); f5.setPrenom("Ben"); f5.setDateNaissance(LocalDate.of(1975, 6, 10));        Homme h1 = new Homme(); h1.setNom("Othmane"); h1.setPrenom("Dbibih");

        Homme h2 = new Homme(); h2.setNom("Karim"); h2.setPrenom("Amrani");

        Arrays.asList(f1, f2, f3, f4, f5).forEach(femmeService::create);        Homme h3 = new Homme(); h3.setNom("Omar"); h3.setPrenom("Zaki");



        // Création des hommes        Arrays.asList(h1, h2, h3).forEach(hommeService::create);

        Homme h1 = new Homme(); h1.setNom("Othmane"); h1.setPrenom("Dbibih");    }

        Homme h2 = new Homme(); h2.setNom("Karim"); h2.setPrenom("Amrani");

        Homme h3 = new Homme(); h3.setNom("Omar"); h3.setPrenom("Zaki");    /**

     * Crée les données de test pour le système

        Arrays.asList(h1, h2, h3).forEach(hommeService::create);     */

    private static void creerDonneesTest() {

        // Création des mariages pour le premier homme        // Création des femmes

        Mariage m1 = new Mariage(); m1.setHomme(h1); m1.setFemme(f1); m1.setDateDebut(LocalDate.of(1990,9,3)); m1.setNbrEnfant(4);        Femme f1 = new Femme(); f1.setCin("F001"); f1.setNom("Salima"); f1.setPrenom("Rami"); f1.setDateNaissance(LocalDate.of(1965, 3, 12));

        Mariage m2 = new Mariage(); m2.setHomme(h1); m2.setFemme(f2); m2.setDateDebut(LocalDate.of(1995,9,3)); m2.setNbrEnfant(2);        Femme f2 = new Femme(); f2.setCin("F002"); f2.setNom("Amal"); f2.setPrenom("Ali"); f2.setDateNaissance(LocalDate.of(1970, 7, 5));

        Mariage m3 = new Mariage(); m3.setHomme(h1); m3.setFemme(f3); m3.setDateDebut(LocalDate.of(2000,11,4)); m3.setNbrEnfant(3);        Femme f3 = new Femme(); f3.setCin("F003"); f3.setNom("Wafa"); f3.setPrenom("Alaoui"); f3.setDateNaissance(LocalDate.of(1980, 11, 4));

        Mariage m4 = new Mariage(); m4.setHomme(h1); m4.setFemme(f4); m4.setDateDebut(LocalDate.of(1989,9,3)); m4.setDateFin(LocalDate.of(1990,9,3)); m4.setNbrEnfant(0);        Femme f4 = new Femme(); f4.setCin("F004"); f4.setNom("Karima"); f4.setPrenom("Alami"); f4.setDateNaissance(LocalDate.of(1968, 9, 3));

        Femme f5 = new Femme(); f5.setCin("F005"); f5.setNom("Sara"); f5.setPrenom("Ben"); f5.setDateNaissance(LocalDate.of(1975, 6, 10));

        // Création des mariages pour le deuxième homme

        Mariage m5 = new Mariage(); m5.setHomme(h2); m5.setFemme(f1); m5.setDateDebut(LocalDate.of(1992,5,10)); m5.setNbrEnfant(1);        Arrays.asList(f1, f2, f3, f4, f5).forEach(femmeService::create);

        Mariage m6 = new Mariage(); m6.setHomme(h2); m6.setFemme(f2); m6.setDateDebut(LocalDate.of(1996,7,12)); m6.setNbrEnfant(2);

        Mariage m7 = new Mariage(); m7.setHomme(h2); m7.setFemme(f3); m7.setDateDebut(LocalDate.of(2000,3,5)); m7.setNbrEnfant(1);        // Création des hommes

        Mariage m8 = new Mariage(); m8.setHomme(h2); m8.setFemme(f4); m8.setDateDebut(LocalDate.of(2003,1,20)); m8.setNbrEnfant(2);        Homme h1 = new Homme(); h1.setNom("Othmane"); h1.setPrenom("Dbibih");

        Homme h2 = new Homme(); h2.setNom("Karim"); h2.setPrenom("Amrani");

        // Création des mariages pour le troisième homme        Homme h3 = new Homme(); h3.setNom("Omar"); h3.setPrenom("Zaki");

        Mariage m9 = new Mariage(); m9.setHomme(h3); m9.setFemme(f1); m9.setDateDebut(LocalDate.of(2010,6,1)); m9.setNbrEnfant(1);

        Mariage m10 = new Mariage(); m10.setHomme(h3); m10.setFemme(f2); m10.setDateDebut(LocalDate.of(2012,8,15)); m10.setNbrEnfant(0);        Arrays.asList(h1, h2, h3).forEach(hommeService::create);



        // Enregistrement de tous les mariages        // Création des mariages

        Arrays.asList(m1,m2,m3,m4,m5,m6,m7,m8,m9,m10).forEach(mariageService::create);        Mariage m1 = new Mariage(); m1.setHomme(h1); m1.setFemme(f1); m1.setDateDebut(LocalDate.of(1990,9,3)); m1.setNbrEnfant(4);

    }        Mariage m2 = new Mariage(); m2.setHomme(h1); m2.setFemme(f2); m2.setDateDebut(LocalDate.of(1995,9,3)); m2.setNbrEnfant(2);

        Mariage m3 = new Mariage(); m3.setHomme(h1); m3.setFemme(f3); m3.setDateDebut(LocalDate.of(2000,11,4)); m3.setNbrEnfant(3);

    /**        Mariage m4 = new Mariage(); m4.setHomme(h1); m4.setFemme(f4); m4.setDateDebut(LocalDate.of(1989,9,3)); m4.setDateFin(LocalDate.of(1990,9,3)); m4.setNbrEnfant(0);

     * Exécute les différents tests fonctionnels du système

     */

    private static void executerTestsFonctionnels() {        Mariage m5 = new Mariage(); m5.setHomme(h2); m5.setFemme(f1); m5.setDateDebut(LocalDate.of(1992,5,10)); m5.setNbrEnfant(1);

        afficherListeFemmes();        Mariage m6 = new Mariage(); m6.setHomme(h2); m6.setFemme(f2); m6.setDateDebut(LocalDate.of(1996,7,12)); m6.setNbrEnfant(2);

        afficherFemmePlusAgee();        Mariage m7 = new Mariage(); m7.setHomme(h2); m7.setFemme(f3); m7.setDateDebut(LocalDate.of(2000,3,5)); m7.setNbrEnfant(1);

        afficherEpousesHomme();        Mariage m8 = new Mariage(); m8.setHomme(h2); m8.setFemme(f4); m8.setDateDebut(LocalDate.of(2003,1,20)); m8.setNbrEnfant(2);

        afficherNombreEnfantsFemme();

        afficherFemmesMultiplesMariages();

        afficherHommesQuatreFemmes();        Mariage m9 = new Mariage(); m9.setHomme(h3); m9.setFemme(f1); m9.setDateDebut(LocalDate.of(2010,6,1)); m9.setNbrEnfant(1);

        afficherDetailsMariagesHomme();        Mariage m10 = new Mariage(); m10.setHomme(h3); m10.setFemme(f2); m10.setDateDebut(LocalDate.of(2012,8,15)); m10.setNbrEnfant(0);

    }

        Arrays.asList(m1,m2,m3,m4,m5,m6,m7,m8,m9,m10).forEach(mariageService::create);

    /**    }

     * Affiche la liste complète des femmes

     */    /**

    private static void afficherListeFemmes() {     * Exécute les différents tests fonctionnels du système

        System.out.println("\n=== Liste des Femmes ===");     */

        System.out.println("CIN   Nom                      Prénom                   Date Naissance");    private static void executerTestsFonctionnels() {

        System.out.println("------------------------------------------------------------------");        afficherListeFemmes();

        femmeService.findAll().forEach(f -> System.out.printf("%-5s %-25s %-25s %-12s%n",        afficherFemmePlusAgee();

                f.getCin(), f.getNom(), f.getPrenom(), f.getDateNaissance()));        afficherEpousesHomme();

    }        afficherNombreEnfantsFemme();

        afficherFemmesMultiplesMariages();

    /**        afficherHommesQuatreFemmes();

     * Affiche la femme la plus âgée du système        afficherDetailsMariagesHomme();

     */    }

    private static void afficherFemmePlusAgee() {

        Femme plusAgee = femmeService.findAll().stream()    /**

                .min((fA, fB) -> fA.getDateNaissance().compareTo(fB.getDateNaissance()))     * Affiche la liste complète des femmes

                .orElse(null);     */

        System.out.println("\n=== Femme la plus âgée ===");    private static void afficherListeFemmes() {

        System.out.println(plusAgee != null ? String.format("CIN: %s, Nom: %s %s",         System.out.println("\n=== Liste des Femmes ===");

            plusAgee.getCin(), plusAgee.getNom(), plusAgee.getPrenom()) : "Aucune femme trouvée");        System.out.println("CIN   Nom                      Prénom                   Date Naissance");

    }        System.out.println("------------------------------------------------------------------");

        femmeService.findAll().forEach(f -> System.out.printf("%-5s %-25s %-25s %-12s%n",

    /**                f.getCin(), f.getNom(), f.getPrenom(), f.getDateNaissance()));

     * Affiche les épouses de l'homme spécifié    }

     */

    private static void afficherEpousesHomme() {    /**

        Homme h1 = hommeService.findAll().get(0);     * Affiche la femme la plus âgée du système

        System.out.println("\n=== Épouses de " + h1.getNom() + " ===");     */

        hommeService.afficherEpousesEntreDates(h1.getId(), LocalDate.of(1980,1,1), LocalDate.of(2025,12,31));    private static void afficherFemmePlusAgee() {

    }        Femme plusAgee = femmeService.findAll().stream()

                .min((fA, fB) -> fA.getDateNaissance().compareTo(fB.getDateNaissance()))

    /**                .orElse(null);

     * Affiche le nombre d'enfants pour une femme spécifique        System.out.println("\n=== Femme la plus âgée ===");

     */        System.out.println(plusAgee != null ? String.format("CIN: %s, Nom: %s %s", 

    private static void afficherNombreEnfantsFemme() {            plusAgee.getCin(), plusAgee.getNom(), plusAgee.getPrenom()) : "Aucune femme trouvée");

        Femme f1 = femmeService.findAll().get(0);    }

        System.out.println("\n=== Nombre d'enfants de " + f1.getNom() + " (1980-2020) ===");

        int nbEnfants = femmeService.nombreEnfantsEntreDates(f1.getId(),     /**

            LocalDate.of(1980,1,1), LocalDate.of(2020,12,31));     * Affiche les épouses de l'homme spécifié

        System.out.println("Total des enfants : " + nbEnfants);     */

    }    private static void afficherEpousesHomme() {

        Homme h1 = hommeService.findAll().get(0);

    /**        System.out.println("\n=== Épouses de " + h1.getNom() + " ===");

     * Affiche les femmes qui se sont mariées plusieurs fois        hommeService.afficherEpousesEntreDates(h1.getId(), LocalDate.of(1980,1,1), LocalDate.of(2025,12,31));

     */    }

    private static void afficherFemmesMultiplesMariages() {

        System.out.println("\n=== Femmes mariées deux fois ou plus ===");    /**

        System.out.println("CIN   Nom                      Prénom");     * Affiche le nombre d'enfants pour une femme spécifique

        System.out.println("----------------------------------------");     */

        femmeService.femmesMarieesAuMoinsDeuxFois()    private static void afficherNombreEnfantsFemme() {

            .forEach(f -> System.out.printf("%-5s %-25s %-25s%n", f.getCin(), f.getNom(), f.getPrenom()));        Femme f1 = femmeService.findAll().get(0);

    }        System.out.println("\n=== Nombre d'enfants de " + f1.getNom() + " (1980-2020) ===");

        int nbEnfants = femmeService.nombreEnfantsEntreDates(f1.getId(), 

    /**            LocalDate.of(1980,1,1), LocalDate.of(2020,12,31));

     * Affiche les hommes ayant quatre femmes        System.out.println("Total des enfants : " + nbEnfants);

     */    }

    private static void afficherHommesQuatreFemmes() {

        System.out.println("\n=== Hommes mariés à 4 femmes (1980-2025) ===");    /**

        hommeService.afficherNombreHommesAvecQuatreFemmes(     * Affiche les femmes qui se sont mariées plusieurs fois

            LocalDate.of(1980,1,1), LocalDate.of(2025,12,31));     */

    }    private static void afficherFemmesMultiplesMariages() {

        System.out.println("\n=== Femmes mariées deux fois ou plus ===");

    /**        System.out.println("CIN   Nom                      Prénom");

     * Affiche les détails des mariages d'un homme        System.out.println("----------------------------------------");

     */        femmeService.femmesMarieesAuMoinsDeuxFois()

    private static void afficherDetailsMariagesHomme() {            .forEach(f -> System.out.printf("%-5s %-25s %-25s%n", f.getCin(), f.getNom(), f.getPrenom()));

        Homme h1 = hommeService.findAll().get(0);    }

        System.out.println("\n=== Détails des mariages de " + h1.getNom() + " ===");

        mariageService.afficherMariagesAvecDetails(h1.getId());    /**

    }     * Affiche les hommes ayant quatre femmes

     */

    /**    private static void afficherHommesQuatreFemmes() {

     * Ferme le contexte Spring        System.out.println("\n=== Hommes mariés à 4 femmes (1980-2025) ===");

     */        hommeService.afficherNombreHommesAvecQuatreFemmes(

    private static void fermerContexte() {            LocalDate.of(1980,1,1), LocalDate.of(2025,12,31));

        if (context != null) {    }

            context.close();

        }    /**

    }     * Affiche les détails des mariages d'un homme

}     */
    private static void afficherDetailsMariagesHomme() {
        Homme h1 = hommeService.findAll().get(0);
        System.out.println("\n=== Détails des mariages de " + h1.getNom() + " ===");
        mariageService.afficherMariagesAvecDetails(h1.getId());
    }

    /**
     * Ferme le contexte Spring
     */
    private static void fermerContexte() {
        if (context != null) {
            context.close();
        }
    }
    }
}
