import java.io.*;

public class FileHandle {

    public static void main(String[] args) {

        //creating the file
        try{
            File fo = new File("file-handling/note_new_file.txt");
            fo.createNewFile();
        } catch (IOException e){
            System.out.println(e.getMessage());
        }

        //write in file
        try (FileWriter fr = new FileWriter("file-handling/note_new_file.txt",true)){
            fr.write("Hello World");
            fr.write('\n');
            char[] arr = "hello world".toCharArray();
            fr.write(arr);
        } catch (IOException e){
            System.out.println(e.getMessage());
        }

        //read from file
        try(BufferedReader br = new BufferedReader(new FileReader("file-handling/note_new_file.txt"))) {
            //read returns integer , saves in unicode value
            while(br.ready()){
                System.out.println("This is from file :" +br.readLine());
            }
            //System.out.println("You Typed: "+br.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        //delete from file
        try{
            File fo = new File("file-handling/random.txt");
            fo.createNewFile();
            if(fo.delete()){
                System.out.println(fo.getName());
            }
        } catch (IOException e){
            System.out.println(e.getMessage());
        }


    }
}
