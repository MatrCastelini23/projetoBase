package com.unialfa.service.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Utilitarios {
    public List<String> readerFile(String nameFile){
        List<String> result = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(nameFile))){
            reader.lines().forEach(result::add);
        } catch (IOException e) {
            System.out.println(e.getMessage());;
        }

        return result;
    };

    public void writeFile(String content, String fileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))){
            writer.newLine();
            writer.write(content);
        }catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
