import java.io.*;
import java.util.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.fs.FileSystem;

/**
 * Methode 2 : trouver les 3 villes avec le plus grand nombre de ventes
 * d'articles de type "Children's Clothing".
 *
 * Format d'une ligne de purchases.txt (separateur : tabulation) :
 *   Date | Heure | Ville | Achat | Prix | Type de paiement
 *   [0]    [1]     [2]     [3]     [4]    [5]
 */
public class Top3ChildrensClothing {

    public static void main(String[] args) throws IOException {
        /* chemin du fichier sur HDFS */
        Path fichier = new Path("/nicolas/purchases.txt");

        /* obtenir un objet representant HDFS */
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        try {
            top3VillesChildrensClothing(fs, fichier);
        } finally {
            /* fermer HDFS quoi qu'il arrive */
            fs.close();
        }
    }

    public static void top3VillesChildrensClothing(FileSystem fs, Path fichier) throws IOException {

        // TODO 1 : creer une structure pour compter les ventes "Children's Clothing" par ville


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
                String achat = champs[3];

                // TODO 2 : si l'achat est "Children's Clothing",
                //          ajouter 1 au compteur de cette ville

            }
        }

        // TODO 3 : trier les villes par nombre de ventes, du plus grand au plus petit
        //          (astuce : mettre les entrees de la Map dans une List, puis la trier)


        // TODO 4 : afficher les 3 premieres villes avec leur nombre de ventes

    }
}
