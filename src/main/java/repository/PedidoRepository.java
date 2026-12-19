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
        return pedidoDao.atualizar(pedido);
    }

    @Override
    public boolean deletar(int id) {
        itemPedidoDao.deletarPorPedido(id);
        pagamentoDao.deletarPorPedido(id);
        return pedidoDao.deletar(id);
    }
}
