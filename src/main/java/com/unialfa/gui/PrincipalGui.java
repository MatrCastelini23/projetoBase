package com.unialfa.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PrincipalGui extends JFrame implements PainelDefault {
    private JMenuBar menuBar = new JMenuBar();

    public PrincipalGui() throws HeadlessException {
        setTitle("Menu Monkey");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(MAXIMIZED_BOTH);
        setSize(800, 500);
        setLocationRelativeTo(null);

        menuBar.add(montarMenu());
        setJMenuBar(menuBar);
    }


    private JMenu montarMenu() {
        var menu = new JMenu("Cadastrar");
        menu.setFont(new Font("Arial", Font.PLAIN, 16));
        //adiciona o cadastro de produto no Menu
        var miProduto = new JMenuItem("Produto");
        miProduto.setFont(new Font("Arial",Font.PLAIN,12));
        miProduto.addActionListener(this::abrirProduto);
        menu.add(miProduto);
        //adioca o cadastro de animal no Menu
        var miAnimal = new JMenuItem("Animais");
        miAnimal.setFont(new Font("Arial", Font.PLAIN,12));
        miAnimal.addActionListener(this::abrirAnimal);
        menu.add(miAnimal);

        return menu;
    }

    private void abrirProduto(ActionEvent event) {
        var gui = new ProdutoGui();
        gui.setVisible(true);
    }

    private void abrirAnimal(ActionEvent event){
        var guiAnimal = new AnimalGui();
        guiAnimal.setVisible(true);
    }

}
