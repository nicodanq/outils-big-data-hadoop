import java.io.*;
import java.util.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.fs.FileSystem;

/**
 * Methode 1 : trouver la ville avec le plus grand nombre de paiements par carte bancaire.
 *
 * Format d'une ligne de purchases.txt (separateur : tabulation) :
 *   Date | Heure | Ville | Achat | Prix | Type de paiement
 *   [0]    [1]     [2]     [3]     [4]    [5]
 */
public class VilleMaxCarte {

    public static void main(String[] args) throws IOException {
        /* chemin du fichier sur HDFS */
        Path fichier = new Path("/nicolas/purchases.txt");

        /* obtenir un objet representant HDFS */
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        try {
            villeMaxPaiementsCarte(fs, fichier);
        } finally {
            /* fermer HDFS quoi qu'il arrive */
            fs.close();
        }
    }

    public static void villeMaxPaiementsCarte(FileSystem fs, Path fichier) throws IOException {

        // TODO 1 : creer une structure pour compter les paiements par carte de chaque ville
        //          (astuce : une Map qui associe un nom de ville a un compteur)


        /* lecture du fichier ligne par ligne */
        try (BufferedReader br = new BufferedReader(new InputStreamReader(fs.open(fichier)))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {

                /* decoupage de la ligne en colonnes */
                String[] champs = ligne.split("\t");
                if (champs.length != 6) {
                    continue; /* ligne mal formee : on l'ignore */
                }

                String ville = champs[2];
                String paiement = champs[5];

                // TODO 2 : si le paiement est fait par carte bancaire,
                //          ajouter 1 au compteur de cette ville
                //          (quels types de paiement sont des cartes ? regardez les donnees)

            }
        }

        // TODO 3 : parcourir les compteurs et garder la ville qui a le plus grand nombre


        // TODO 4 : afficher le resultat

    }
}
