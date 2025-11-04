import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int choix = 0;
        DecimalFormat df = new DecimalFormat("#.###");
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("3 : Exercice 3");
                System.out.println("4 : Exercice 4");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();

            }while(choix < 0 || choix > 4);

            switch(choix)
            {
                case 1 :
                    int nombreDeJour;
                    int prix;
                    int membres;
                    String Categorie;
                    String Etat;
                    int Livre;
                    int Occasion;
                    int Neuf;
                    int Jouet;
                    int remboursment;


                    do{
                        System.out.print("Nombre de jours : ");
                        nombreDeJour = input.nextInt();

                    }while (nombreDeJour < 0 );


                    System.out.print("Categorie : ");
                        Categorie = input.next();

                    System.out.print("Etat : ");
                    Etat = input.next();

                        System.out.print("Etes vous membres : ");
                        membres = input.nextInt();
                    if(membres < 0 || membres > 1)

                        do{
                        System.out.print("Prix : ");
                        prix = input.nextInt();
                    }while(prix < 0 );

                    if(nombreDeJour >0 && nombreDeJour <=5)
                    {
                        remboursment = nombreDeJour;
                    }







                    break;
                case 2 :

                   int age;
                   int montant;
                   char licencie;
                   char assurance;
                   char carteneige;


                   do{
                       System.out.print("Quel est votre age : ");
                       age = input.nextInt();

                   }while(age < 0 );


                   System.out.print("Etes vous licencié : ");
                   licencie = input.next().charAt(0);

                   System.out.print("Possedez vous une assurance : ");
                   assurance = input.next().charAt(0);

                   System.out.print("Possedez vous une carte neige : ");
                   carteneige = input.next().charAt(0);

                   do{
                       System.out.println("Le montant de votre forfait : " + 20 );
                       montant = input.nextInt();
                   }while (age < 12);
                   if (age > 12 );
                {
                    montant = montant + 10;
                }
                if(licencie == '1')
                {
                    montant = montant + 13;
                }

                    break;
                case 3 :
                    int nombreetoiles;
                    do {
                        System.out.print("Entrez le nombre d'etoile : ");
                        nombreetoiles = input.nextInt();
                    }while(nombreetoiles < 1 );

                    for (int i = nombreetoiles; i > 0; i--)
                    {

                        for (int j = 0; j < nombreetoiles - i; j++) {
                            System.out.print("  ");
                        }


                        for (int j = 0; j < i; j++) {
                            System.out.print(i + " * ");
                        }

                        System.out.println();
                    }
                    break;
                case 4 :
                    Random random = new Random();
                    int valeurAleatoire;

                    System.out.print(" J1 : ");



                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}