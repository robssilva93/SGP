package repository;

import dao.ItemPedidoDao;
import dao.PagamentoDao;
import dao.PedidoDao;
import model.ItemPedido;
import model.Pagamento;
import model.Pedido;

import java.util.List;
import java.util.Optional;

public class PedidoRepository implements InterfaceRepository<Pedido> {
    private final PedidoDao pedidoDao;
    private final ItemPedidoDao itemPedidoDao;
    private final PagamentoDao pagamentoDao;


    public PedidoRepository(PedidoDao pedidoDao, ItemPedidoDao itemPedidoDao, PagamentoDao pagamentoDao) {
        this.pedidoDao = pedidoDao;
        this.itemPedidoDao = itemPedidoDao;
        this.pagamentoDao = pagamentoDao;
    }

    @Override
    public void salvar(Pedido pedido) {
        pedidoDao.salvar(pedido);
    }


    @Override
    public Optional<Pedido> buscarPorId(int id) {
        Optional<Pedido> pedido = pedidoDao.buscarPorId(id);

        if (pedido.isPresent()) {
            List<ItemPedido> listaItemPedido = itemPedidoDao.buscarPorPedido(id);
            List<Pagamento> listaPagamento = pagamentoDao.buscarPorPedido(id);

            pedido.get().setItensPedido(listaItemPedido);
            pedido.get().setPagamentos(listaPagamento);
        }

        return pedido;
    }

    @Override
    public List<Pedido> listarTodos() {
        List<Pedido> listaPedido = pedidoDao.listarTodos();
        for (Pedido pedido: listaPedido) {
            List<ItemPedido> listaItemPedido = itemPedidoDao.buscarPorPedido(pedido.getIdPedido());
            List<Pagamento> listaPagamento = pagamentoDao.buscarPorPedido(pedido.getIdPedido());
            pedido.setItensPedido(listaItemPedido);
            pedido.setPagamentos(listaPagamento);
        }
        return listaPedido;
    }

    public List<Pedido> buscarPorCliente(int idCliente) {
        List<Pedido> listaPedido = pedidoDao.buscarPorCliente(idCliente);
        for (Pedido pedido: listaPedido) {
            List<ItemPedido> listaItemPedido = itemPedidoDao.buscarPorPedido(pedido.getIdPedido());
            List<Pagamento> listaPagamento = pagamentoDao.buscarPorPedido(pedido.getIdPedido());
            pedido.setItensPedido(listaItemPedido);
            pedido.setPagamentos(listaPagamento);
        }
        return listaPedido;
    }

    public List<Pedido> buscarPorStatus(String nome) {
        List<Pedido> listaPedido = pedidoDao.buscarPorStatus(nome);
        for (Pedido pedido: listaPedido) {
            List<ItemPedido> listaItemPedido = itemPedidoDao.buscarPorPedido(pedido.getIdPedido());
            List<Pagamento> listaPagamento = pagamentoDao.buscarPorPedido(pedido.getIdPedido());
            pedido.setItensPedido(listaItemPedido);
            pedido.setPagamentos(listaPagamento);
        }
        return listaPedido;
    }

    @Override
    public boolean atualizar(Pedido pedido) {
        boolean pedidoAtualizado = pedidoDao.atualizar(pedido);
        if (!pedidoAtualizado) {
            return false;
        }

        int idPedido = pedido.getIdPedido();

        // === 1. SINCRONIZAR ITENS DO PEDIDO ===
        if (pedido.getItensPedido() != null) {
            List<ItemPedido> itensRecebidos = pedido.getItensPedido();
            List<ItemPedido> itensNoBanco = itemPedidoDao.buscarPorPedido(idPedido);

            // IDs que permaneceram na tela
            List<Integer> idsItensMantidos = itensRecebidos.stream()
                    .map(ItemPedido::getIdItem)
                    .filter(id -> id > 0)
                    .toList();

            // Remove do banco os itens que o usuário excluiu na tela
            for (ItemPedido itemBanco : itensNoBanco) {
                if (!idsItensMantidos.contains(itemBanco.getIdItem())) {
                    itemPedidoDao.deletar(itemBanco.getIdItem());
                }
            }

            // Atualiza os existentes e salva os novos
            for (ItemPedido item : itensRecebidos) {
                item.setIdPedido(idPedido);
                if (item.getIdItem() > 0) {
                    itemPedidoDao.atualizar(item);
                } else {
                    itemPedidoDao.salvar(item);
                }
            }
        }

        // === 2. SINCRONIZAR PAGAMENTOS ===
        if (pedido.getPagamentos() != null) {
            List<Pagamento> pagsRecebidos = pedido.getPagamentos();
            List<Pagamento> pagsNoBanco = pagamentoDao.buscarPorPedido(idPedido);

            // IDs que permaneceram na tela
            List<Integer> idsPagsMantidos = pagsRecebidos.stream()
                    .map(Pagamento::getIdPagamento)
                    .filter(id -> id > 0)
                    .toList();

            // Remove do banco os pagamentos que o usuário excluiu na tela
            for (Pagamento pagBanco : pagsNoBanco) {
                if (!idsPagsMantidos.contains(pagBanco.getIdPagamento())) {
                    pagamentoDao.deletar(pagBanco.getIdPagamento());
                }
            }

            // Atualiza os existentes e salva os novos
            for (Pagamento pag : pagsRecebidos) {
                pag.setIdPedido(idPedido);
                if (pag.getIdPagamento() > 0) {
                    pagamentoDao.atualizar(pag);
                } else {
                    pagamentoDao.salvar(pag);
                }
            }
        }

        return true;
    }


    @Override
    public boolean deletar(int id) {
        itemPedidoDao.deletarPorPedido(id);
        pagamentoDao.deletarPorPedido(id);
        return pedidoDao.deletar(id);
    }
}