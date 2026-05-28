package com.unialfa.gui;

import com.unialfa.model.Produto;
import com.unialfa.service.ProdutoService;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;


public class ProdutoGui extends JFrame implements PainelDefault {

    private ProdutoService service;
    private JPanel painel = new JPanel(new GridBagLayout());
    private JLabel labelId = new JLabel("Id:");
    private JTextField campoID = new JTextField(20);
    private JLabel labelNome = new JLabel("Nome:");
    private JTextField campoNome = new JTextField(20);
    private JLabel labelDescricao = new JLabel("Descrição");
    private JTextField campoDescricao = new JTextField(20);
    private JLabel labelPreco = new JLabel("Preço");
    private JTextField campoPreco = new JTextField(20);
    private JLabel labelQtd = new JLabel("Quantidade:");
    private JTextField campoQtd = new JTextField(20);
    private JButton botao = new JButton("Enviar");
    private JButton botaoDeletar = new JButton("Deletar");
    private JTable table = new JTable();

    public ProdutoGui() throws HeadlessException{
        this.service = new ProdutoService();

        //config da tela
        setTitle("Produtos");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        painelAdd(painel, labelId, 0, 0);
        painelAdd(painel, campoID, 1, 0);
        painelAdd(painel, labelNome, 0, 1);
        painelAdd(painel,campoNome, 1, 1);
        painelAdd(painel, labelNome, 0, 2);
        painelAdd(painel,campoNome, 1, 2);
        painelAdd(painel, labelDescricao, 0, 3);
        painelAdd(painel, campoDescricao,1,3);
        painelAdd(painel, labelPreco, 0, 4);
        painelAdd(painel, campoPreco,1,4);
        painelAdd(painel, labelQtd, 0, 5);
        painelAdd(painel, campoQtd,1,5);
        painelAdd(painel, botao, 0, 6);
        painelAdd(painel, botaoDeletar, 1, 6);
        botao.addActionListener(this::enviar);
        botaoDeletar.addActionListener(this::deletar);
        getContentPane().add(painel, BorderLayout.NORTH);
        getContentPane().add(getTablePanel(), BorderLayout.CENTER);
    }

    private DefaultTableModel getTableModel(){
        var tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Nome");
        tableModel.addColumn("Descrição");
        tableModel.addColumn("Preço");
        tableModel.addColumn("Quantidade");
        service.listar().forEach(produto -> {
            tableModel.addRow(new Object[]{
                    produto.getId(),
                    produto.getNome(),
                    produto.getDescricao(),
                    produto.getPreco(),
                    produto.getQtd()
            });
        });
        return tableModel;
    }

    private void selecionarProduto(ListSelectionEvent listSelectionEvent){
        int selectedRow = table.getSelectedRow();
        if(selectedRow != -1){
            var id = (Long) table.getValueAt(selectedRow, 0);
            var nome = (String) table.getValueAt(selectedRow,1);
            var desc = (String) table.getValueAt(selectedRow,2);
            var preco = (Float) table.getValueAt(selectedRow,3);
            var qtd = (Integer) table.getValueAt(selectedRow,4);

            campoID.setText(id.toString());
            campoNome.setText(nome);
            campoDescricao.setText(desc);
            campoPreco.setText(preco.toString());
            campoQtd.setText(qtd.toString());
        }
    }

    private JPanel getTablePanel(){
        table.setModel(getTableModel());
        table.setDefaultEditor(Object.class, null);
        table.getSelectionModel().addListSelectionListener(this::selecionarProduto);
        var scrollPanel = new JScrollPane(table);
        var tablePainel = new JPanel(new BorderLayout());
        tablePainel.add(scrollPanel, BorderLayout.CENTER);

        return tablePainel;
    }

    private void enviar(ActionEvent event){
        var produto = new Produto();
        if(!campoID.getText().equals("")){
            var id = Long.valueOf(campoID.getText());
            produto.setId(id);
        };
        produto.setNome(campoNome.getText());
        produto.setDescricao(campoDescricao.getText());
        var preco = Float.valueOf(campoPreco.getText());
        produto.setPreco(preco);
        var quantidade = Integer.valueOf(campoQtd.getText());
        produto.setQtd(quantidade);

        service.incluir(produto);

        limparCampos();

        table.setModel(getTableModel());
    }

    private void deletar(ActionEvent event){
        var produto = new Produto();
        if(!campoID.getText().equals("")){
            var id = Long.valueOf(campoID.getText());
            produto.setId(id);
        }

        service.deletar(produto);
        limparCampos();
        table.setModel(getTableModel());
    }

    private void limparCampos(){
        campoID.setText("");
        campoNome.setText("");
        campoDescricao.setText("");
        campoPreco.setText("");
        campoQtd.setText("");
    }
}
