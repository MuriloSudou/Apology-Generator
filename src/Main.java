import java.util.ArrayList;
import java.util.Random;

class Main{
    public static void main(String[] args) {

        DataGenerator data = new DataGenerator();

        //adiciona as frases em uma lista dinâmica
        ArrayList<String> sujeitos = data.genarator("sujeitos.txt");
        ArrayList<String> verbos = data.genarator("verbos.txt");
        ArrayList<String> contextos = data.genarator("Contextos.txt");

        //se acaso houver allgum arquivo vazio programa interrompe
        if (sujeitos.isEmpty() || verbos.isEmpty() || contextos.isEmpty()){
            System.out.println("Erro!!");
            return;
        }

        Random random = new Random();

        //sorteia  as frases com ramdom
        String chosenSubject = sujeitos.get(random.nextInt(sujeitos.size()));
        String chosenVerb = verbos.get(random.nextInt(verbos.size()));
        String chosenContext = contextos.get(random.nextInt(contextos.size()));

        System.out.println("------------------------");
        System.out.println(chosenSubject + " " + chosenVerb + " " + chosenContext);

    }
}