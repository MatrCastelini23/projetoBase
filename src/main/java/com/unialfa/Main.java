package com.unialfa;

import com.unialfa.gui.PrincipalGui;
import com.unialfa.gui.ProdutoGui;

import javax.swing.*;

public class Main {
    static void main(String[] args) throws UnsupportedLookAndFeelException, ClassNotFoundException, InstantiationException, IllegalArgumentException {
        UIManager.setLookAndFeel(UIManager.getLookAndFeel());
        SwingUtilities.invokeLater(Main::executar);
    }

    private static void executar(){
        var gui = new PrincipalGui();
        gui.setVisible(true);
    }
}
