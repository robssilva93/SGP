package service;

import model.*;
import repository.BoloRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class BoloService implements InterfaceService<Bolo> {

    private final BoloRepository repo;

    public BoloService(BoloRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarBolo(Bolo bolo) {

        if (bolo == null) {
            throw new IllegalArgumentException(
                    "Bolo não pode ser nulo."
            );
        }

        if (bolo.getNome() == null ||
                bolo.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do bolo é obrigatório."
            );
        }

        if (bolo.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome do bolo deve ter menos de 51 caracteres."
            );
        }

        if (bolo.getDescricao().length() > 500) {

            throw new IllegalArgumentException(
                    "A descrição do bolo deve ter menos de 501 caracteres."
            );
        }

        if (bolo.getPrecoFinal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço final do bolo não pode ser negativo."
            );
        }

        if (bolo.getPrecoDiametro().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço diametro do bolo não pode ser negativo."
            );
        }

        if (bolo.getTipoMassa() != TipoMassa.BRANCA && bolo.getTipoMassa() != TipoMassa.CHOCOLATE) {
            throw new IllegalArgumentException(
                    "Tipo de massa inválida. Informe BRANCA ou CHOCOLATE."
            );
        }

        if (bolo.getTipoRecheio() != TipoRecheio.CHOCOLATE && bolo.getTipoRecheio() != TipoRecheio.DOCE_DE_LEITE && bolo.getTipoRecheio() != TipoRecheio.MORANGO) {
            throw new IllegalArgumentException(
                    "Tipo de recheio inválido. Informe CHOCOLATE, DOCE_DE_LEITE ou MORANGO."
            );
        }

        if (bolo.getTipoCobertura() != TipoCobertura.CHANTININHO && bolo.getTipoCobertura() != TipoCobertura.GANACHE) {
            throw new IllegalArgumentException(
                    "Tipo de cobertura inválida. Informe BRANCA ou CHOCOLATE."
            );
        }
    }

    @Override
    public void salvar(Bolo bolo) {
        bolo.setPrecoFinal(
                bolo.getPrecoDiametro()
                        .multiply(BigDecimal.valueOf(bolo.getDiametro()))
                        .multiply(BigDecimal.valueOf(bolo.getAndares()))
        );
        validarBolo(bolo);
        repo.salvar(bolo);
    }

    @Override
    public Optional<Bolo> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<Bolo> listarTodos() {
        return repo.listarTodos();
    }

    public List<Bolo> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(Bolo bolo) {
        bolo.setPrecoFinal(
                bolo.getPrecoDiametro()
                        .multiply(BigDecimal.valueOf(bolo.getDiametro()))
                        .multiply(BigDecimal.valueOf(bolo.getAndares()))
        );
        validarBolo(bolo);
        return repo.atualizar(bolo);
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
