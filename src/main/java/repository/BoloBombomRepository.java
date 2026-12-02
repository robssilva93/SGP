package repository;

import dao.BoloBombomDao;
import model.BoloBombom;

import java.util.List;
import java.util.Optional;

public class BoloBombomRepository implements InterfaceRepository<BoloBombom> {

    private final BoloBombomDao dao;
    public BoloBombomRepository(BoloBombomDao dao) {
        this.dao = dao;
    }

    @Override
    public void salvar(BoloBombom boloBombom) {
        dao.salvar(boloBombom);
    }

    @Override
    public Optional<BoloBombom> buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    @Override
    public List<BoloBombom> listarTodos() {
        return dao.listarTodos();
    }

    public List<BoloBombom> buscarPorNome(String nome) {return dao.buscarPorNome(nome);}

    @Override
    public boolean atualizar(BoloBombom boloBombom) {
        return dao.atualizar(boloBombom);
    }

    @Override
    public boolean deletar(int id) {
        return dao.deletar(id);
    }
}
