import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {

        // BST PARA PROFILING

        BinaryTree<Association<String, String>> bstProfiling = new BinaryTree<>();

        // PROFILING - INSERT
        long startInsert = System.nanoTime();

        for (int i = 0; i < 10000; i++) {
            bstProfiling.insert(new Association<>("palabra" + i, "valor" + i));
        }

        long endInsert = System.nanoTime();
        System.out.println("Tiempo de inserción (10000 elementos): " + (endInsert - startInsert) + " ns");

        // PROFILING - SEARCH
        long startSearch = System.nanoTime();

        for (int i = 0; i < 10000; i++) {
            bstProfiling.search(new Association<>("palabra" + i, null));
        }

        long endSearch = System.nanoTime();
        System.out.println("Tiempo de búsqueda (10000 elementos): " + (endSearch - startSearch) + " ns");


        // BST PARA DICCIONARIO
        
        BinaryTree<Association<String, String>> bstDiccionario = new BinaryTree<>();

        // Leer diccionario
        BufferedReader br = new BufferedReader(new FileReader("diccionario.txt"));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.replace("(", "").replace(")", "");
            String[] parts = line.split(",");

            String french = parts[0].trim().toLowerCase();
            String spanish = parts[1].trim();

            bstDiccionario.insert(new Association<>(french, spanish));
        }
        br.close();

        // Mostrar in-order SOLO del diccionario
        System.out.println("\nDiccionario ordenado:");
        bstDiccionario.inOrder();

        // TRADUCIR TEXTO
 
        BufferedReader textReader = new BufferedReader(new FileReader("texto.txt"));
        String textLine;

        System.out.println("\nTexto traducido:");

        while ((textLine = textReader.readLine()) != null) {
            String[] words = textLine.split(" ");

            for (String word : words) {

                String cleanWord = word.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚ]", "").toLowerCase();

                Association<String, String> temp = new Association<>(cleanWord, null);
                Association<String, String> result = bstDiccionario.search(temp);

                if (result != null) {
                    System.out.print(result.getValue() + " ");
                } else {
                    System.out.print("*" + word + "* ");
                }
            }
            System.out.println();
        }

        textReader.close();
    }
}

