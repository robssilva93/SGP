package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dao.FuncionarioDao;
import model.Funcionario;
import repository.FuncionarioRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class FuncionarioHandler implements HttpHandler {

    private final FuncionarioRepository repository;

    public FuncionarioHandler() {
        this.repository = new FuncionarioRepository(new FuncionarioDao());
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (HttpHelper.configurarCorsEVerificarOptions(exchange)) return;

        String method = exchange.getRequestMethod();

        try {
            if ("GET".equalsIgnoreCase(method)) {
                handleGet(exchange);
                return;
            }

            if ("POST".equalsIgnoreCase(method)) {
                handlePost(exchange);
                return;
            }

            if ("PUT".equalsIgnoreCase(method)) {
                handlePut(exchange);
                return;
            }

            if ("DELETE".equalsIgnoreCase(method)) {
                handleDelete(exchange);
                return;
            }

            HttpHelper.enviarStatus(exchange, 405);
        } catch (NumberFormatException e) {
            HttpHelper.enviarStatus(exchange, 400);
        } catch (Exception e) {
            e.printStackTrace();
            HttpHelper.enviarStatus(exchange, 500);
        }
    }

    private void handleGet(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        List<Funcionario> funcionarios;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring(3));
            Optional<Funcionario> funcOpt = repository.buscarPorId(id);
            funcionarios = funcOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("nome=")) {
            String nomeBusca = URLDecoder.decode(query.substring(5), StandardCharsets.UTF_8);
            funcionarios = repository.buscarPorNome(nomeBusca);
        } else {
            funcionarios = repository.listarTodos();
        }

        HttpHelper.enviarJson(exchange, 200, funcionarios);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Funcionario novoFuncionario = HttpHelper.GSON.fromJson(reader, Funcionario.class);
            repository.salvar(novoFuncionario);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Funcionario dadosRecebidos = HttpHelper.GSON.fromJson(reader, Funcionario.class);
            Optional<Funcionario> funcOpt = repository.buscarPorId(dadosRecebidos.getIdFuncionario());

            if (funcOpt.isEmpty()) {
                HttpHelper.enviarStatus(exchange, 404);
                return;
            }

            Funcionario funcExistente = funcOpt.get();
            funcExistente.setNomeFuncionario(dadosRecebidos.getNomeFuncionario());
            funcExistente.setLogin(dadosRecebidos.getLogin());
            funcExistente.setCargo(dadosRecebidos.getCargo());

            // Atualiza a senha apenas se uma nova senha foi digitada no formulário
            if (dadosRecebidos.getSenha() != null && !dadosRecebidos.getSenha().isBlank()) {
                funcExistente.setSenha(dadosRecebidos.getSenha());
            }

            boolean atualizado = repository.atualizar(funcExistente);
            HttpHelper.enviarStatus(exchange, atualizado ? 200 : 400);
        }
    }

    private void handleDelete(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();

        if (query == null || !query.startsWith("id=")) {
            HttpHelper.enviarStatus(exchange, 400);
            return;
        }

        int id = Integer.parseInt(query.substring(3));
        boolean deletado = repository.deletar(id);
        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }
}
