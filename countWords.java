import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class countWords {
    static int countwords(String filename) throws Exception{
        int count=0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line=br.readLine())!=null){
                String trimmedLine = line.trim();
                if (!trimmedLine.isEmpty()) {
                    count += trimmedLine.split("\\s+").length;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) throws Exception{
        Scanner scn = new Scanner(System.in);
        String fileName = scn.nextLine();
        System.out.println(countwords(fileName));
        scn.close();
    }
}
