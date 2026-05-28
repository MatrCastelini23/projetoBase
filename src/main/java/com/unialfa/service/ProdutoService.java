package com.unialfa.service;

import com.unialfa.dao.ProdutoDao;
import com.unialfa.model.Produto;
import com.unialfa.service.util.Utilitarios;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoService extends Utilitarios {

    public void incluir(Produto produto) {
//        System.out.println("Cadastro realizado");
//        System.out.println(produto);
//        var file = new File(System.getProperty("user.dir"),"\\produtos.txt");
//        writeFile(produto.toString(), file.toString());
//        System.out.println("-----------------------------------------------------------------");
//        //o foreach funciona junto com o println pois irá percorrer uma lista de string
//        readerFile(file.toString()).forEach(System.out::println);

        try{
            var dao = new ProdutoDao();
            if(produto.getId() == null){
                dao.inserir(produto);
            }else {
                dao.atualizar(produto);
            }
        } catch (Exception e) {
            System.out.println("Erro no service " + e.getMessage());;
        }
    }

    public List<Produto> listar(){
        try {
            var dao = new ProdutoDao();
            return dao.listar();
        } catch (Exception e) {
            System.out.println("Erro no service" + e.getMessage());
            return new ArrayList<>();
        }
    };

    public void deletar(Produto produto){
        try{
            var dao = new ProdutoDao();
            if (produto.getId() == null){
                System.out.println("Sem ID besta");
            }else {
                dao.deletar(produto);
            }
        } catch (Exception e) {
            System.out.println("Erro no Deletar ProdutoDao " + e.getMessage());;
        }
    }

    public Integer contarProdutosBaratos(){
        //regra de negocio
        return 1;
    };
}
