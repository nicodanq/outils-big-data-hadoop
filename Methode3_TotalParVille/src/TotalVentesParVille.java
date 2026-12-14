import java.io.*;
import java.util.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.fs.FileSystem;

/**
 * Methode 3 : afficher le montant total des ventes par ville.
 *
 * Format d'une ligne de purchases.txt (separateur : tabulation) :
 *   Date | Heure | Ville | Achat | Prix | Type de paiement
 *   [0]    [1]     [2]     [3]     [4]    [5]
 */
public class TotalVentesParVille {

    public static void main(String[] args) throws IOException {
        /* chemin du fichier sur HDFS */
        Path fichier = new Path("/nicolas/purchases.txt");

        /* obtenir un objet representant HDFS */
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        try {
            afficherTotalVentesParVille(fs, fichier);
        } finally {
            /* fermer HDFS quoi qu'il arrive */
            fs.close();
        }
    }

    public static void afficherTotalVentesParVille(FileSystem fs, Path fichier) throws IOException {

        // TODO 1 : creer une structure pour additionner les montants de chaque ville
        //          (astuce : une TreeMap garde les villes triees par ordre alphabetique)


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
                String prixTexte = champs[4];

                // TODO 2 : convertir le prix en nombre (le texte "140.62" -> le nombre 140.62)
                //          puis l'ajouter au total de cette ville

            }
        }

        // TODO 3 : afficher chaque ville avec son montant total (2 chiffres apres la virgule)

    }
}
