import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileHandling {

    public static void main(String[] args) {
//        try(InputStreamReader isr = new InputStreamReader(System.in)) {
//            System.out.println("Enter some letters");
//            int letters = isr.read();
//            while(isr.ready()){
//                System.out.println((char) letters);
//                letters = isr.read();
//            }
//            isr.close();
//            System.out.println();
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }

//        try(FileReader fr = new FileReader("file-handling/note.txt")) {
//            //read returns integer , saves in unicode value
//            int letters = fr.read();
//            while(fr.ready()){
//                System.out.println((char) letters);
//                letters = fr.read();
//            }
//            fr.close();
//            System.out.println();
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }



        //byte to char stream and reading char stream

        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            //read returns integer , saves in unicode value
            System.out.println("You Typed: "+br.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        try(BufferedReader br = new BufferedReader(new FileReader("file-handling/note.txt"))) {
            //read returns integer , saves in unicode value
            while(br.ready()){
                System.out.println("This is from file :" +br.readLine());
            }
            //System.out.println("You Typed: "+br.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
