package com.unialfa.gui;

import com.unialfa.model.Animal;
import com.unialfa.service.AnimalService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AnimalGui extends JFrame implements PainelDefault {

    private AnimalService service;
    private JPanel painel = new JPanel(new GridBagLayout());
    private JLabel labelNome = new JLabel("Nome:");
    private JTextField textNome = new JTextField(20);
    private JLabel labelEspecie = new JLabel("Especia");
    private JTextField textEspecie = new JTextField(20);;
    private JLabel labelQtd = new JLabel("Quantidade");
    private JTextField textQtd = new JTextField(20);;
    private JButton botao = new JButton("Enviar");

    public AnimalGui() throws HeadlessException {
        this.service = new AnimalService();

        //config tela;
        setTitle("Anmais");
        setSize(1000,500);
        setLocationRelativeTo(null);

        //campos dentro da tela
        painelAdd(painel, labelNome, 0,0);
        painelAdd(painel, textNome, 1,0);
        painelAdd(painel, labelEspecie, 0,1);
        painelAdd(painel, textEspecie, 1,1);
        painelAdd(painel, labelQtd, 0,2);
        painelAdd(painel, textQtd, 1,2);
        painelAdd(painel, botao, 0, 4);
        botao.addActionListener(this::enviar);
        getContentPane().add(painel);
    }

    private void enviar(ActionEvent event) {
        var animal = new Animal();
        animal.setNome(textNome.getText());
        animal.setEspecie(textEspecie.getText());
        var quantidade = Integer.valueOf(textQtd.getText());
        animal.setQtd(quantidade);

        service.cadastrar(animal);

        textNome.setText("");
        textEspecie.setText("");
        textQtd.setText("");
    }
}
