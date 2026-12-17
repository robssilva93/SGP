package controller;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dto.*;
import facade.SgpFacade;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ProdutoHandler implements HttpHandler {

    private final SgpFacade facade;

    public ProdutoHandler(SgpFacade facade) {
        this.facade = facade;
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
        List<ProdutoDTO> produtos;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring(3));
            Optional<ProdutoDTO> prodOpt = buscarCompletoPorId(id);
            produtos = prodOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("nome=")) {
            String nomeBusca = URLDecoder.decode(query.substring(5), StandardCharsets.UTF_8);
            produtos = facade.buscarPorNomeProduto(nomeBusca);
        } else {
            produtos = facade.listarTodosProduto();
        }

        // Converte cada Produto para JsonObject adicionando o discriminador "tipoProduto"
        List<JsonObject> respostaComTipo = new ArrayList<>();
        for (ProdutoDTO p : produtos) {
            ProdutoDTO completo = buscarCompletoPorId(p.getIdProduto()).orElse(p);
            JsonObject obj = HttpHelper.GSON.toJsonTree(completo).getAsJsonObject();
            obj.addProperty("tipoProduto", identificarTipo(completo));
            respostaComTipo.add(obj);
        }

        HttpHelper.enviarJson(exchange, 200, respostaComTipo);
    }

    // Busca na subclasse específica caso o ProdutoDao base retorne apenas o objeto genérico
    private Optional<ProdutoDTO> buscarCompletoPorId(int id) {
        Optional<BoloDTO> bolo = facade.buscarPorIdBolo(id);
        if (bolo.isPresent()) return Optional.of(bolo.get());

        Optional<BrigadeiroDTO> brig = facade.buscarPorIdBrigadeiro(id);
        if (brig.isPresent()) return Optional.of(brig.get());

        Optional<BemCasadoDTO> bc = facade.buscarPorIdBemCasado(id);
        if (bc.isPresent()) return Optional.of(bc.get());

        Optional<BoloBombomDTO> bb = facade.buscarPorIdBoloBombom(id);
        if (bb.isPresent()) return Optional.of(bb.get());

        Optional<BombomDTO> bombom = facade.buscarPorIdBombom(id);
        if (bombom.isPresent()) return Optional.of(bombom.get());

        Optional<PirulitoChocolateDTO> pirulito = facade.buscarPorIdPirulito(id);
        if (pirulito.isPresent()) return Optional.of(pirulito.get());

        return facade.buscarPorIdProduto(id);
    }

    private String identificarTipo(ProdutoDTO p) {
        if (p instanceof BemCasadoDTO) return "BEM_CASADO";
        if (p instanceof BoloDTO) return "BOLO";
        if (p instanceof BoloBombomDTO) return "BOLO_BOMBOM";
        if (p instanceof BombomDTO) return "BOMBOM";
        if (p instanceof BrigadeiroDTO) return "BRIGADEIRO";
        if (p instanceof PirulitoChocolateDTO) return "PIRULITO_CHOCOLATE";
        return "GENERICO";
    }

    // === POST: Cadastrar ===
    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            String tipo = json.has("tipoProduto") ? json.get("tipoProduto").getAsString() : "GENERICO";

            switch (tipo) {
                case "GENERICO" -> facade.salvarProduto(HttpHelper.GSON.fromJson(json, ProdutoDTO.class));
                case "BEM_CASADO" -> facade.salvarBemCasado(HttpHelper.GSON.fromJson(json, BemCasadoDTO.class));
                case "BOLO" -> facade.salvarBolo(HttpHelper.GSON.fromJson(json, BoloDTO.class));
                case "BOLO_BOMBOM" -> facade.salvarBoloBombom(HttpHelper.GSON.fromJson(json, BoloBombomDTO.class));
                case "BOMBOM" -> facade.salvarBombom(HttpHelper.GSON.fromJson(json, BombomDTO.class));
                case "BRIGADEIRO" -> facade.salvarBrigadeiro(HttpHelper.GSON.fromJson(json, BrigadeiroDTO.class));
                case "PIRULITO_CHOCOLATE" -> facade.salvarPirulito(HttpHelper.GSON.fromJson(json, PirulitoChocolateDTO.class));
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
                case "GENERICO" -> facade.atualizarProduto(HttpHelper.GSON.fromJson(json, ProdutoDTO.class));
                case "BEM_CASADO" -> facade.atualizarBemCasado(HttpHelper.GSON.fromJson(json, BemCasadoDTO.class));
                case "BOLO" -> facade.atualizarBolo(HttpHelper.GSON.fromJson(json, BoloDTO.class));
                case "BOLO_BOMBOM" -> facade.atualizarBoloBombom(HttpHelper.GSON.fromJson(json, BoloBombomDTO.class));
                case "BOMBOM" -> facade.atualizarBombom(HttpHelper.GSON.fromJson(json, BombomDTO.class));
                case "BRIGADEIRO" -> facade.atualizarBrigadeiro(HttpHelper.GSON.fromJson(json, BrigadeiroDTO.class));
                case "PIRULITO_CHOCOLATE" -> facade.atualizarPirulito(HttpHelper.GSON.fromJson(json, PirulitoChocolateDTO.class));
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
        Optional<ProdutoDTO> produtoOpt = buscarCompletoPorId(id);

        if (produtoOpt.isEmpty()) {
            HttpHelper.enviarStatus(exchange, 404);
            return;
        }

        ProdutoDTO produto = produtoOpt.get();
        boolean deletado;

        if (produto instanceof BemCasadoDTO) {
            deletado = facade.deletarBemCasado(id);
        } else if (produto instanceof BoloDTO) {
            deletado = facade.deletarBolo(id);
        } else if (produto instanceof BoloBombomDTO) {
            deletado = facade.deletarBoloBombom(id);
        } else if (produto instanceof BombomDTO) {
            deletado = facade.deletarBombom(id);
        } else if (produto instanceof BrigadeiroDTO) {
            deletado = facade.deletarBrigadeiro(id);
        } else if (produto instanceof PirulitoChocolateDTO) {
            deletado = facade.deletarPirulito(id);
        } else {
            deletado = facade.deletarProduto(id);
        }

        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }
}