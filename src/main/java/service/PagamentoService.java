package service;

import model.Pagamento;
import repository.PagamentoRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PagamentoService implements InterfaceService<Pagamento> {

    private final PagamentoRepository repo;

    public PagamentoService(PagamentoRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarPagamento(Pagamento pagamento) {

        if (pagamento == null) {
            throw new IllegalArgumentException(
                    "Pagamento não pode ser nulo."
            );
        }

        if (pagamento.getIdPedido() <= 0) {

            throw new IllegalArgumentException(
                    "ID de pagamento inválido."
            );
        }

        if (pagamento.getValorPago().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O valor pago não pode ser negativo."
            );
        }

        if (pagamento.getDataPagamento() != null && pagamento.getDataPagamento().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data de pagamento não pode ser maior que a data atual.");
        }

    }

    @Override
    public void salvar(Pagamento pagamento) {
        validarPagamento(pagamento);
        repo.salvar(pagamento);
    }

    @Override
    public Optional<Pagamento> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<Pagamento> listarTodos() {
        return repo.listarTodos();
    }

    public List<Pagamento> buscarPorPedido(int idPedido) {
        return repo.buscarPorPedido(idPedido);
    }

    @Override
    public boolean atualizar(Pagamento pagamento) {
        validarPagamento(pagamento);
        return repo.atualizar(pagamento);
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
