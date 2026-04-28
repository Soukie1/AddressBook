package util;

import java.io.*;

public class FileUtil {
    public static void ensureDirectoryExists(String path){
        File dir = new File(path);
        if(!dir.exists()){
            dir.mkdir();
        }
    }

    public static String readFile(String filePath){
        StringBuilder content = new StringBuilder();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine()) != null){
                content.append(line).append("\n");
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return content.toString();
    }

    public static void writeFile(String filePath, String content) throws IOException{
        ensureDirectoryExists(filePath);
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
            writer.write(content);
        }
    }
}
