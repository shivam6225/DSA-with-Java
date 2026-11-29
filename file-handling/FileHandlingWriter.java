import java.io.*;

public class FileHandlingWriter {

    public static void main(String[] args) {
        //output writer
        OutputStream os = System.out;
        //os.write(😀); range is exceeded

        try (OutputStreamWriter osw = new OutputStreamWriter(System.out)){
            osw.write("Hello World");
            osw.write(97);
            osw.write(10);
            osw.write('A');
            osw.write('\n');
            char[] arr = "hello world".toCharArray();
            osw.write(arr);
        } catch (IOException e){
            System.out.println(e.getMessage());
        }

        //By default overrides the file
        try (FileWriter fr = new FileWriter("file-handling/note_output.txt",true)){
            fr.write("Hello World");
            fr.write(97);
            fr.write(10);
            fr.write('A');
            fr.write('\n');
            char[] arr = "hello world".toCharArray();
            fr.write(arr);
        } catch (IOException e){
            System.out.println(e.getMessage());
        }

        //By default overrides the file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("file-handling/note_output_buffer.txt"))){
            bw.write("Hello World");
            bw.write(97);
            bw.write(10);
            bw.write('A');
            bw.write('\n');
            char[] arr = "hello world".toCharArray();
            bw.write(arr);
        } catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
