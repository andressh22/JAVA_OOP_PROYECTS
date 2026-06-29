
package filemanagement;
import java.io.*; /*para todo tipo de input y output, por lo tanto importa file, ya que nace de estos dos*/ 
import java.util.Objects;/*clase interna de java para el control de objetos*/


public class FileManagement {
    
    /*Clase que crea un archivo*/
    public static File filesCreating(String fileName){/*toma como argumento el nombre que recibira del archivo*/
        File myFile=new File(Objects.requireNonNull(fileName, "No se ha ingresado un nombre para el archivo."));
        System.out.println("Archivo creado!!");
        return myFile;
        
    }   
    
    /*abre y lee la primera linea del archivo*/
    public static String lineReading(File myFile){
        try (
                FileReader fileReader=new FileReader(myFile);
                BufferedReader reader=new BufferedReader(fileReader)
                ){
            
            String textLine=reader.readLine();
            System.out.println("Línea leída exitosamente.");
            return textLine;
            
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        } catch (IOException ex){
            ex.printStackTrace(System.out);
        }
        return null;
    }
    
    /*Abre y lee el archivo linea por linea*/
    public static void filesReading(File myFile){
        try (
                FileReader fileReader=new FileReader(myFile);/*lee el texto*/
                BufferedReader reader=new BufferedReader(fileReader)/*guarda lo leido en fileReader en la RAM para entregar todo rapido*/
                ){
            
            String textLine=reader.readLine();/*hallamos la primera linea (ayuda a iniciar textLine)*/
            while(textLine!=null){/*pasar linea por linea*/
                System.out.println(textLine);
                textLine=reader.readLine();
            }
            System.out.println("Archivo leído exitosamente.");

            
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
            
        } catch (IOException ex){
            ex.printStackTrace(System.out);
        }
    }
    
    
    /*Clase que abre y escribe en el archivo*/
    public static void filesWriting(File myFile,String textForWriting){
        try (   
                PrintWriter output=new PrintWriter(new FileWriter(myFile, true))){/*Se abre el archivo y se le da trabajo al objeto output, true para que no borre lo anterior*/

                output.println(textForWriting);
            System.out.println("Archivo actualizado.");
            
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);/*si no encuentra el archivo, se le da su error correspondiente*/
            
        } catch (IOException ex){
            ex.printStackTrace(System.out);
        }
        
        /*finally{
            output.close(); esto java lo hace automatic si output esta en un try-with-resources*/
    }
    

    public static void fileDeleting(File myFile){
        myFile.delete();
        System.out.println("Archivo eliminado correctamente.");
    }
}   


