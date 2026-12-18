package service;

import dao.ProdutoDao;
import model.ItemPedido;
import model.Produto;
import repository.ItemPedidoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ItemPedidoService implements InterfaceService<ItemPedido> {

    private final ItemPedidoRepository repo;

    public ItemPedidoService(ItemPedidoRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarItemPedido(ItemPedido itemPedido) {

        if (itemPedido == null) {
            throw new IllegalArgumentException(
                    "Item pedido não pode ser nulo."
            );
        }

        if (itemPedido.getIdPedido() <= 0) {

            throw new IllegalArgumentException(
                    "ID de pedido inválido."
            );
        }

        if (itemPedido.getIdProduto() <= 0) {

            throw new IllegalArgumentException(
                    "ID de produto inválido."
            );
        }

        if (itemPedido.getObservacoes().length() > 100) {

            throw new IllegalArgumentException(
                    "As observações devem ter até 100 caracteres."
            );
        }
    }

    @Override
    public void salvar(ItemPedido itemPedido) {
        ProdutoDao produtoDao = new ProdutoDao();
        Produto produto = produtoDao.buscarPorId(itemPedido.getIdProduto()).get();
        itemPedido.setValorParcial(produto.getPrecoFinal().multiply(BigDecimal.valueOf(itemPedido.getQuantidade())));
        validarItemPedido(itemPedido);
        repo.salvar(itemPedido);
    }

    @Override
    public Optional<ItemPedido> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<ItemPedido> listarTodos() {
        return repo.listarTodos();
    }

    public List<ItemPedido> buscarPorPedido(int idPedido) {
        return repo.buscarPorPedido(idPedido);
    }

    @Override
    public boolean atualizar(ItemPedido itemPedido) {
        ProdutoDao produtoDao = new ProdutoDao();
        Produto produto = produtoDao.buscarPorId(itemPedido.getIdProduto()).get();
        itemPedido.setValorParcial(produto.getPrecoFinal().multiply(BigDecimal.valueOf(itemPedido.getQuantidade())));
        validarItemPedido(itemPedido);
        return repo.atualizar(itemPedido);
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
