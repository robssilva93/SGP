package service;

import model.Produto;
import repository.ProdutoRepository;

import java.util.List;
import java.util.Optional;

public class ProdutoService implements InterfaceService<Produto>{

    private final ProdutoRepository repo;
    public ProdutoService(ProdutoRepository repo) {
        this.repo = repo;
    }


    @Override
    public void salvar(Produto produto) {

        repo.salvar(produto);
    }

    @Override
    public Optional<Produto> buscarPorId(int id) {
        return repo.buscarPorId(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return repo.listarTodos();
    }

    @Override
    public boolean atualizar(Produto objeto) {
        return false;
    }

    @Override
    public boolean deletar(int id) {
        return repo.deletar(id);
    }
}
