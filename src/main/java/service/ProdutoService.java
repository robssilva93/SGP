package service;

import model.Produto;
import repository.ProdutoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ProdutoService implements InterfaceService<Produto>{

    private final ProdutoRepository repo;
    public ProdutoService(ProdutoRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {

        return repo.buscarPorId(id).isPresent();
    }

    private void validarProduto(Produto produto) {

        if (produto == null) {
            throw new IllegalArgumentException(
                    "Produto não pode ser nulo."
            );
        }

        if (produto.getNome() == null ||
                produto.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do produto é obrigatório."
            );
        }

        if (produto.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome do produto deve ter menos de 51 caracteres."
            );
        }

        if (produto.getDescricao().length() > 500) {

            throw new IllegalArgumentException(
                    "A descrição do produto deve ter menos de 501 caracteres."
            );
        }

        if (produto.getPrecoFinal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço final não pode ser negativo."
            );
        }
    }

    @Override
    public void salvar(Produto produto) {
        validarProduto(produto);
        repo.salvar(produto);
    }

    @Override
    public Optional<Produto> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return repo.listarTodos();
    }

    public List<Produto> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(Produto produto) {
        validarProduto(produto);
        return repo.atualizar(produto);
    }

    @Override
    public boolean deletar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        if(!verificarExistencia(id)){
            return false;
        }

        return repo.deletar(id);
    }
}
