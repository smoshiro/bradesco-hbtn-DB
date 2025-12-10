package demo;

import entities.Pessoa;
import entities.Produto;
import models.PessoaModel;
import models.ProdutoModel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.List;

public class AdministrativoApp {

    private static final Logger logger = LogManager.getLogger(AdministrativoApp.class);

    public static void main(String[] args) {
        ProdutoModel produtoModel = new ProdutoModel();

        Produto p1 = new Produto();
        p1.setNome("TV");
        p1.setPreco(300.0);
        p1.setQuantidade(100);
        p1.setStatus(true);

        // 1) Criando um produto
        produtoModel.create(p1);

        //2) Buscando todos os produtos na base de dados
        List<Produto> produtos = produtoModel.findAll();
        logger.info("Qtde de produtos encontrados : " + produtos.size());

        //3) Atualizando um produto na base de dados
        var p0 = new Produto();
        p0.setId(p1.getId());
        p0.setNome("Monitor");
        p0.setPreco(1500.0);
        produtoModel.update(p0);

        //4) Buscando um produto pelo ID na base de dados
        var p2 = new Produto();
        p2.setId(1L);
        var p3 = produtoModel.findById(p2);
        logger.info("Produto encontrado pelo ID: " + p3);

        //5) Removendo um produto da base de dados
        produtoModel.delete(p2);


        PessoaModel pessoaModel = new PessoaModel();

        var q1 = new Pessoa();
        q1.setNome("Joao");
        q1.setEmail("joao@email.com");
        q1.setCpf("12345678901");
        q1.setIdade(42);
        q1.setDataNascimento(LocalDate.now().minusYears(42));

        // 1) Criando um produto
        pessoaModel.create(q1);

        //2) Buscando todos os produtos na base de dados
        List<Pessoa> pessoas = pessoaModel.findAll();
        logger.info("Qtde de pessoas encontradas : " + pessoas.size());

        //3) Atualizando um produto na base de dados
        var q0 = new Pessoa();
        q0.setId(q1.getId());
        q0.setNome("Maria");
        q0.setEmail("maria@dominio.org");
        pessoaModel.update(q0);

        //4) Buscando um produto pelo ID na base de dados
        var q2 = new Pessoa();
        q2.setId(1L);
        var q3 = pessoaModel.findById(q2);
        logger.info("Pessoa encontrado pelo ID: " + q3);

        //5) Removendo um produto da base de dados
        pessoaModel.delete(q2);
    }
}