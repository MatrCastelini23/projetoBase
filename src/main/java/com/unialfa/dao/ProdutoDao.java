package com.unialfa.dao;

import com.unialfa.model.Produto;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDao extends Dao{

    public List<Produto> listar() throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        try{
            var resultSet = getConnection()
                    .prepareStatement("select * from produto")
                    .executeQuery();

            while (resultSet.next()) {
                var p = new Produto();
                p.setId(resultSet.getLong("id"));
                p.setNome(resultSet.getString("nome"));
                p.setDescricao(resultSet.getString("descricao"));
                p.setPreco(resultSet.getFloat("preco"));
                p.setQtd(resultSet.getInt("qtd"));
                produtos.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Erro nos ProdutoDao" + e.getMessage());
        }
        return produtos;
    }

    public void inserir(Produto produto) throws SQLException{
        var sqlInsert = "insert into produto(nome, descricao, preco, qtd) values (?,?,?,?)";
        var ps = getConnection().prepareStatement(sqlInsert);
        ps.setString(1, produto.getNome());
        ps.setString(2, produto.getDescricao());
        ps.setFloat(3, produto.getPreco());
        ps.setInt(4, produto.getQtd());
        ps.execute();
    }

    public void atualizar(Produto produto) throws SQLException{
        var sqlUpdate = "update produto set nome =?,descricao=?,preco=?, qtd=? where id=?";
        var ps = getConnection().prepareStatement(sqlUpdate);
        ps.setString(1, produto.getNome());
        ps.setString(2, produto.getDescricao());
        ps.setFloat(3, produto.getPreco());
        ps.setInt(4, produto.getQtd());
        ps.setLong(5, produto.getId());
        ps.execute();
    }

    public void deletar(Produto produto) throws SQLException{
        var sqlDelete = "delete from produto where id=?";
        var ps = getConnection().prepareStatement(sqlDelete);
        ps.setLong(1,produto.getId());
        ps.execute();
    }
}
