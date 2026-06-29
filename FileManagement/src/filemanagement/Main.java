
package filemanagement;
import java.io.*;

public class Main {


    public static void main(String[] args) {
       File file=FileManagement.filesCreating("B:\\ANDRES2025\\A_STUDIES\\PROGRAMATION\\JAVA\\UNAL-JAVA\\2S-POO-Walter-4\\FileManagement\\textingFiles\\miarchivon.txt");
       FileManagement.filesWriting(file, "holaaaa");/*creacion del archivo, es necesario usar writinginfiles para que se vea el archivo*/
       FileManagement.filesWriting(file, "jaaava");
       FileManagement.filesReading(file);
       FileManagement.fileDeleting(file);
    }
}
