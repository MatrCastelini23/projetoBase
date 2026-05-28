package com.unialfa.service;

import com.unialfa.model.Animal;
import com.unialfa.service.util.Utilitarios;

import java.io.File;

public class AnimalService extends Utilitarios {

    public void cadastrar(Animal animal){
        System.out.println("Animal Cadastrado");
        System.out.println(animal);
        System.out.println("-----------------------------------------------");
        var file = new File(System.getProperty("user.dir"), "\\animais.txt");
        writeFile(animal.toString(),file.toString());
        readerFile(file.toString()).forEach(System.out::println);
    };

    public Integer contarAnimais(){
        return 1;
    }
}
