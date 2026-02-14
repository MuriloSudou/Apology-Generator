import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataGenerator {

    //metodo para ler as frases dos arquivos .txt
    public ArrayList<String> genarator(String fileName){
        ArrayList<String> list = new ArrayList<>();

        //try catch para tratar erro de falta de arquivo
       try{
           File file = new File(fileName);
           Scanner scan = new Scanner(file);

           while (scan.hasNextLine()){
               String row = scan.nextLine();

               if(!row.trim().isEmpty()){
                   list.add(row);
               }
           }

           scan.close();



       } catch (FileNotFoundException e){
           System.out.println("File Not Found! :( ");

       }
       return list;
    }
}