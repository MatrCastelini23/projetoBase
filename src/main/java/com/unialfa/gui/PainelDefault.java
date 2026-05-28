package com.unialfa.gui;

import javax.swing.*;
import java.awt.*;

public interface PainelDefault {

    default void painelAdd(JPanel painel, Component component, int coluna, int linha){
        var contraints = new GridBagConstraints();
        contraints.insets = new Insets(5,5,5,5);
        contraints.gridx = coluna;
        contraints.gridy = linha;
        painel.add(component, contraints);
    }
}
