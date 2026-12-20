package service;

import model.*;
import repository.PedidoRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PedidoService implements InterfaceService<Pedido> {

    private final PedidoRepository repo;

    public PedidoService(PedidoRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarPedido(Pedido pedido) {

        if (pedido == null) {
            throw new IllegalArgumentException(
                    "Pedido não pode ser nulo."
            );
        }

        if (pedido.getIdCliente() <= 0) {

            throw new IllegalArgumentException(
                    "ID de cliente inválido."
            );
        }

        if (pedido.getIdFuncionario() <= 0) {

            throw new IllegalArgumentException(
                    "ID de funcionário inválido."
            );
        }

        if (pedido.getDataPedido() != null && pedido.getDataPedido().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data de pedido não pode ser maior que a data atual.");
        }

        if (pedido.getDataAgendada().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data agendada não pode ser anterior que a data atual.");
        }

        if (pedido.getValorPago().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O valor pago não pode ser negativo."
            );
        }

        if (pedido.getValorTotal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O valor total pago não pode ser negativo."
            );
        }

        if (pedido.getStatus() != StatusPedido.CONCLUIDO && pedido.getStatus() != StatusPedido.CONFIRMADO && pedido.getStatus() != StatusPedido.PENDENTE) {
            throw new IllegalArgumentException(
                    "Tipo de status de pedido inválido. Informe CONCLUIDO, CONFIRMADO ou PENDENTE."
            );
        }

        if (pedido.getTipoAtendimento() != TipoAtendimento.ENTREGA && pedido.getTipoAtendimento() != TipoAtendimento.RETIRADA) {
            throw new IllegalArgumentException(
                    "Tipo de atendimento de pedido inválido. Informe ENTREGA ou RETIRADA."
            );
        }

        if (pedido.getEndereco().length() > 100) {

            throw new IllegalArgumentException(
                    "O endereço deve ter menos de 101 caracteres."
            );
        }

        if (pedido.getDetalhesEspecificos().length() > 100) {

            throw new IllegalArgumentException(
                    "Os detalhes do pedido deve ter menos de 101 caracteres."
            );
        }
    }

    private BigDecimal calcularValorTotalPedido(Pedido pedido) {
        BigDecimal totalPedido = BigDecimal.valueOf(0);
        for (ItemPedido ip : pedido.getItensPedido()) {
            totalPedido = totalPedido.add(ip.getValorParcial());
        }
        return totalPedido;
    }

    private BigDecimal calcularValorPago(Pedido pedido) {
        BigDecimal totalPago = BigDecimal.valueOf(0);
        for (Pagamento pg : pedido.getPagamentos()) {
            totalPago = totalPago.add(pg.getValorPago());
        }
        return totalPago;
    }

    private void preencherValoresStatus(Pedido pedido) {
        if (pedido.getValorTotal() == null) {
            pedido.setValorTotal(BigDecimal.ZERO);
        }

        if (pedido.getValorPago() == null) {
            pedido.setValorPago(BigDecimal.ZERO);
        }

        if (pedido.getItensPedido() != null && pedido.getPagamentos() != null) {
            BigDecimal valorPedido = calcularValorTotalPedido(pedido);
            BigDecimal totalPago = calcularValorPago(pedido);
            if (totalPago.compareTo(valorPedido.divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP)) >= 0) {
                pedido.setStatus(StatusPedido.CONFIRMADO);
            } else {
                pedido.setStatus(StatusPedido.PENDENTE);
            }
            pedido.setValorTotal(valorPedido);
            pedido.setValorPago(totalPago);
        }
    }

    @Override
    public void salvar(Pedido pedido) {
        //REGRA DE ATENDIMENTO DE PEDIDO
        if (pedido.getTipoAtendimento() == TipoAtendimento.RETIRADA) {
            pedido.setEndereco("-");
        }
        preencherValoresStatus(pedido);
        validarPedido(pedido);
        repo.salvar(pedido);
    }

    @Override
    public Optional<Pedido> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<Pedido> listarTodos() {
        return repo.listarTodos();
    }

    public List<Pedido> buscarPorCliente(int idCliente) {
        return repo.buscarPorCliente(idCliente);
    }

    public List<Pedido> buscarPorStatus(String status) {
        return repo.buscarPorStatus(status);
    }

    @Override
    public boolean atualizar(Pedido pedido) {
        //REGRA DE ATENDIMENTO DE PEDIDO
        if (pedido.getTipoAtendimento() == TipoAtendimento.RETIRADA) {
            pedido.setEndereco("-");
        }
        preencherValoresStatus(pedido);
        validarPedido(pedido);
        return repo.atualizar(pedido);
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