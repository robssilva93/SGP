package controller;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dao.BemCasadoDao;
import dao.BoloBombomDao;
import dao.BoloDao;
import dao.BombomDao;
import dao.BrigadeiroDao;
import dao.PirulitoChocolateDao;
import dao.ProdutoDao;
import model.BemCasado;
import model.Bolo;
import model.BoloBombom;
import model.Bombom;
import model.Brigadeiro;
import model.PirulitoChocolate;
import model.Produto;
import model.SaborBrigadeiro;
import repository.BemCasadoRepository;
import repository.BoloBombomRepository;
import repository.BoloRepository;
import repository.BombomRepository;
import repository.BrigadeiroRepository;
import repository.PirulitoChocolateRepository;
import repository.ProdutoRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ProdutoHandler implements HttpHandler {

    private final ProdutoRepository produtoRepository;
    private final BemCasadoRepository bemCasadoRepository;
    private final BoloRepository boloRepository;
    private final BoloBombomRepository boloBombomRepository;
    private final BombomRepository bombomRepository;
    private final BrigadeiroRepository brigadeiroRepository;
    private final PirulitoChocolateRepository pirulitoChocolateRepository;

    public ProdutoHandler() {
        this.produtoRepository = new ProdutoRepository(new ProdutoDao());
        this.bemCasadoRepository = new BemCasadoRepository(new BemCasadoDao());
        this.boloRepository = new BoloRepository(new BoloDao());
        this.boloBombomRepository = new BoloBombomRepository(new BoloBombomDao());
        this.bombomRepository = new BombomRepository(new BombomDao());
        this.brigadeiroRepository = new BrigadeiroRepository(new BrigadeiroDao());
        this.pirulitoChocolateRepository = new PirulitoChocolateRepository(new PirulitoChocolateDao());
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
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            HttpHelper.enviarStatus(exchange, 400);
        } catch (Exception e) {
            e.printStackTrace();
            HttpHelper.enviarStatus(exchange, 500);
        }
    }

    // === GET: Por ID, Por Nome ou Listar Todos ===
    private void handleGet(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        List<Produto> produtos;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring(3));
            Optional<Produto> prodOpt = buscarCompletoPorId(id);
            produtos = prodOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("nome=")) {
            String nomeBusca = URLDecoder.decode(query.substring(5), StandardCharsets.UTF_8);
            produtos = produtoRepository.buscarPorNome(nomeBusca);
        } else {
            produtos = produtoRepository.listarTodos();
        }

        // Converte cada Produto para JsonObject adicionando o discriminador "tipoProduto"
        List<JsonObject> respostaComTipo = new ArrayList<>();
        for (Produto p : produtos) {
            Produto completo = buscarCompletoPorId(p.getIdProduto()).orElse(p);
            JsonObject obj = HttpHelper.GSON.toJsonTree(completo).getAsJsonObject();
            obj.addProperty("tipoProduto", identificarTipo(completo));
            respostaComTipo.add(obj);
        }

        HttpHelper.enviarJson(exchange, 200, respostaComTipo);
    }

    // Busca na subclasse específica caso o ProdutoDao base retorne apenas o objeto genérico
    private Optional<Produto> buscarCompletoPorId(int id) {
        Optional<Bolo> bolo = boloRepository.buscarPorId(id);
        if (bolo.isPresent()) return Optional.of(bolo.get());

        Optional<Brigadeiro> brig = brigadeiroRepository.buscarPorId(id);
        if (brig.isPresent()) return Optional.of(brig.get());

        Optional<BemCasado> bc = bemCasadoRepository.buscarPorId(id);
        if (bc.isPresent()) return Optional.of(bc.get());

        Optional<BoloBombom> bb = boloBombomRepository.buscarPorId(id);
        if (bb.isPresent()) return Optional.of(bb.get());

        Optional<Bombom> bombom = bombomRepository.buscarPorId(id);
        if (bombom.isPresent()) return Optional.of(bombom.get());

        Optional<PirulitoChocolate> pirulito = pirulitoChocolateRepository.buscarPorId(id);
        if (pirulito.isPresent()) return Optional.of(pirulito.get());

        return produtoRepository.buscarPorId(id);
    }

    private String identificarTipo(Produto p) {
        if (p instanceof BemCasado) return "BEM_CASADO";
        if (p instanceof Bolo) return "BOLO";
        if (p instanceof BoloBombom) return "BOLO_BOMBOM";
        if (p instanceof Bombom) return "BOMBOM";
        if (p instanceof Brigadeiro) return "BRIGADEIRO";
        if (p instanceof PirulitoChocolate) return "PIRULITO_CHOCOLATE";
        return "GENERICO";
    }

    // === POST: Cadastrar ===
    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            String tipo = json.has("tipoProduto") ? json.get("tipoProduto").getAsString() : "GENERICO";

            switch (tipo) {
                case "GENERICO" -> produtoRepository.salvar(HttpHelper.GSON.fromJson(json, Produto.class));
                case "BEM_CASADO" -> bemCasadoRepository.salvar(HttpHelper.GSON.fromJson(json, BemCasado.class));
                case "BOLO" -> boloRepository.salvar(HttpHelper.GSON.fromJson(json, Bolo.class));
                case "BOLO_BOMBOM" -> boloBombomRepository.salvar(HttpHelper.GSON.fromJson(json, BoloBombom.class));
                case "BOMBOM" -> bombomRepository.salvar(HttpHelper.GSON.fromJson(json, Bombom.class));
                case "BRIGADEIRO" -> {
                    Brigadeiro brigadeiro = HttpHelper.GSON.fromJson(json, Brigadeiro.class);
                    aplicarRegraBrigadeiro(brigadeiro);
                    brigadeiroRepository.salvar(brigadeiro);
                }
                case "PIRULITO_CHOCOLATE" -> pirulitoChocolateRepository.salvar(HttpHelper.GSON.fromJson(json, PirulitoChocolate.class));
                default -> throw new IllegalArgumentException("Tipo de produto inválido: " + tipo);
            }

            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    // === PUT: Atualizar ===
    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            String tipo = json.has("tipoProduto") ? json.get("tipoProduto").getAsString() : "GENERICO";

            boolean atualizado = switch (tipo) {
                case "GENERICO" -> produtoRepository.atualizar(HttpHelper.GSON.fromJson(json, Produto.class));
                case "BEM_CASADO" -> bemCasadoRepository.atualizar(HttpHelper.GSON.fromJson(json, BemCasado.class));
                case "BOLO" -> boloRepository.atualizar(HttpHelper.GSON.fromJson(json, Bolo.class));
                case "BOLO_BOMBOM" -> boloBombomRepository.atualizar(HttpHelper.GSON.fromJson(json, BoloBombom.class));
                case "BOMBOM" -> bombomRepository.atualizar(HttpHelper.GSON.fromJson(json, Bombom.class));
                case "BRIGADEIRO" -> {
                    Brigadeiro brigadeiro = HttpHelper.GSON.fromJson(json, Brigadeiro.class);
                    aplicarRegraBrigadeiro(brigadeiro);
                    yield brigadeiroRepository.atualizar(brigadeiro);
                }
                case "PIRULITO_CHOCOLATE" -> pirulitoChocolateRepository.atualizar(HttpHelper.GSON.fromJson(json, PirulitoChocolate.class));
                default -> throw new IllegalArgumentException("Tipo de produto inválido: " + tipo);
            };

            HttpHelper.enviarStatus(exchange, atualizado ? 200 : 404);
        }
    }

    // === DELETE: Identifica a subclasse e chama o repository específico ===
    private void handleDelete(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();

        if (query == null || !query.startsWith("id=")) {
            HttpHelper.enviarStatus(exchange, 400);
            return;
        }

        int id = Integer.parseInt(query.substring(3));
        Optional<Produto> produtoOpt = buscarCompletoPorId(id);

        if (produtoOpt.isEmpty()) {
            HttpHelper.enviarStatus(exchange, 404);
            return;
        }

        Produto produto = produtoOpt.get();
        boolean deletado;

        if (produto instanceof BemCasado) {
            deletado = bemCasadoRepository.deletar(id);
        } else if (produto instanceof Bolo) {
            deletado = boloRepository.deletar(id);
        } else if (produto instanceof BoloBombom) {
            deletado = boloBombomRepository.deletar(id);
        } else if (produto instanceof Bombom) {
            deletado = bombomRepository.deletar(id);
        } else if (produto instanceof Brigadeiro) {
            deletado = brigadeiroRepository.deletar(id);
        } else if (produto instanceof PirulitoChocolate) {
            deletado = pirulitoChocolateRepository.deletar(id);
        } else {
            deletado = produtoRepository.deletar(id);
        }

        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }

    private void aplicarRegraBrigadeiro(Brigadeiro brigadeiro) {
        if (brigadeiro.isPersonalizado()) {
            brigadeiro.setSaborBrigadeiro(SaborBrigadeiro.LEITE_NINHO);
        } else {
            brigadeiro.setTema(null);
        }
    }
}