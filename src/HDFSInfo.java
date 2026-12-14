
import java.io.IOException;
import java.util.Arrays;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.BlockLocation;
import org.apache.hadoop.fs.Path;

public class HDFSInfo {

 public static void main(String[] args) throws IOException {

  // Configuration de Hadoop
  Configuration conf = new Configuration();

  // Obtention d'un objet représentant HDFS
  try (FileSystem fs = FileSystem.get(conf)) {

   // Chemin du fichier dans HDFS
   Path nomcomplet = new Path("/nicolas/purchases.txt");

   // Vérification de l'existence du fichier
   if (!fs.exists(nomcomplet)) {
    System.out.println("Le fichier n'existe pas");
   } else {

    // Récupération des informations du fichier
    FileStatus infos = fs.getFileStatus(nomcomplet);

    System.out.println("\nInformations sur le fichier : "
            + nomcomplet);

    System.out.println("Taille du fichier : "
            + infos.getLen() + " octets");

    System.out.println("Taille maximale d'un bloc : "
            + infos.getBlockSize() + " octets");

    System.out.println("Facteur de réplication : "
            + infos.getReplication());

    // Récupération de la liste des blocs
    BlockLocation[] blocks =
            fs.getFileBlockLocations(infos, 0, infos.getLen());

    System.out.println("Nombre de blocs : " + blocks.length);

    // Parcours des blocs du fichier
    int i = 1;

    for (BlockLocation blocloc : blocks) {

     System.out.println("\nBloc n° " + i);

     System.out.println("\tTaille : "
             + blocloc.getLength() + " octets");

     System.out.println("\tPosition : "
             + blocloc.getOffset());

     System.out.println("\tMachines : "
             + Arrays.toString(blocloc.getHosts()));

     i++;
    }
   }
  }
 }
}
