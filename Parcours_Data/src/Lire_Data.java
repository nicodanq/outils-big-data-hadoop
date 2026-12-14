import java.io.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.fs.FileSystem;

public class Lire_Data {
    public static void main(String[] args) throws IOException
    {
        /* nom complet du fichier */
        Path nomcomplet = new Path("/nicolas/purchases.txt");

        /* ouvrir le fichier sur HDFS */
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        FSDataInputStream inStream = fs.open(nomcomplet);
        try {
            System.out.println("\n\n");
            System.out.println("Parcours du fichier: " + nomcomplet);
            /* preparer un lecteur sequentiel */
            InputStreamReader isr = new InputStreamReader(inStream);
            BufferedReader br = new BufferedReader(isr);

            /* parcourir les lignes une par une */
            String ligne = br.readLine();
            while (ligne != null) {

                /* traiter la ligne courante */
                System.out.println(ligne);

                /* passer a la ligne suivante (retourne null si fin fichier) */
                ligne = br.readLine();
            }
            System.out.println("\n\n");
        } finally {
            /* fermer le fichier quoi qu'il arrive */
            inStream.close();
            fs.close();
        }
    }
}
