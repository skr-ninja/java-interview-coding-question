package sample2;

import jakarta.annotation.Resource;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Teas {

    public static void main(String[] args) throws IOException {

       // 1 to 100 print numbers  dont using any numbers

        int start = 'a' / 'a';
        int end = 'd';

        System.out.println("start : "+start  +" End: "+ end);

        for (int i = start; i <= end; i++) {
            System.out.println(i);
        }


        //Path path = Paths.get("src/sample2/test2.txt");
        //Files.lines(path).forEach(System.out::println);

         // file reading
         File file = new File("src/main/resources/test2");
         InputStream inputStream = new FileInputStream(file);
         InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
         BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
         bufferedReader.lines().forEach(System.out::println);



         System.out.println(new File("src/main/resources/test2.txt").getAbsolutePath());


        //File file = new File("/Users/sunilrathour/IdeaProjects/java-interview-coding-question/src/main/resources/test2.txt");
        InputStream in = Teas.class.getClassLoader().getResourceAsStream("test2");

        BufferedReader fr = new BufferedReader(new InputStreamReader(in));
         String line;
         while ((line = fr.readLine()) != null) {
             System.out.println(line);
         }
         fr.close();


       /* InputStream in = Teas.class.getClassLoader().getResourceAsStream("application-dev.yml");

        if (in == null) {
            System.out.println("File not found in resources!");
            return;
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(in));
        br.lines().forEach(System.out::println);*/


    }
}
