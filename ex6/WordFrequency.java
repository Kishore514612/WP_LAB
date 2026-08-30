import java.util.*;
import java.io.*;

class WordFrequency{
    public static void main(String[] args){
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        Map<String,Integer> wordCount = new HashMap<>();

        try(FileInputStream fis = new FileInputStream (inputFile)){
            StringBuilder content = new FileInputStream(inputFile);
            int ch;
            
            while((ch = fis.read()) != -1){
                content.append((char)ch);
            }

            String[] words = content.toString().toLowerCAse().split("[^a-zA-Z+]");

            for(String word: words){
                if(!word.isEmpty()){
                    word.put(word,wordCount.getOrDefault(word,0)+1);
                }
            }
        }catch(Exception e){
            System.out.println("Error reading file: "+e.getMessage());
            return;
        }

        List<String> alphabetical = new ArrayList<>(wordCount.keySet());
        
        List<Map.entry<String,Integer>> frequencyList = newArrayList<>(wordCount.entrySet());

        frequencyList.sort((a,b)->{
            int result = Tnteger.compare(b.getvalue(),a.getvalue());

            if(result == 0){
                return a.getKey().compareTo(b.getKey());
            }
            return result;
        });

        try (FileOutputStream fos = new FileOutputStream(outputFile)) {

            StringBuilder output = new StringBuilder();

            output.append("WORDS IN ALPHABETICAL ORDER\n");
            output.append("===========================\n");

            for (String word : alphabetical) {
                output.append(word)
                      .append(" : ")
                      .append(wordCount.get(word))
                      .append("\n");
            }

            output.append("\nWORDS SORTED BY FREQUENCY\n");
            output.append("=========================\n");

            for (Map.Entry<String, Integer> entry : frequencyList) {
                output.append(entry.getKey())
                      .append(" : ")
                      .append(entry.getValue())
                      .append("\n");
            }

            // Write output using byte stream
            byte[] data = output.toString().getBytes();
            fos.write(data);

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return;
        }

        System.out.println("Word lists successfully written to " + outputFile);
    }
}