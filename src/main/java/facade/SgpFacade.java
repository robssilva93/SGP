package facade;

import dto.*;
import model.*;
import service.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SgpFacade {
    private final ClienteService clienteService;
    private final FuncionarioService funcionarioService;
    private final ProdutoService produtoService;
    private final BemCasadoService bemCasadoService;
    private final BoloBombomService boloBombomService;
    private  final BombomService bombomService;
    private final BrigadeiroService brigadeiroService;
    private final PirulitoChocolateService pirulitoChocolateService;
    private final BoloService boloService;
    private final ItemPedidoService itemPedidoService;
    private final PagamentoService pagamentoService;
    private final PedidoService pedidoService;

    public SgpFacade(ClienteService clienteService, FuncionarioService funcionarioService, ProdutoService produtoService, BemCasadoService bemCasadoService, BoloBombomService boloBombomService, BombomService bombomService, BrigadeiroService brigadeiroService, PirulitoChocolateService pirulitoChocolateService, BoloService boloService, ItemPedidoService itemPedidoService, PagamentoService pagamentoService, PedidoService pedidoService) {
        this.clienteService = clienteService;
        this.funcionarioService = funcionarioService;
        this.produtoService = produtoService;
        this.bemCasadoService = bemCasadoService;
        this.boloBombomService = boloBombomService;
        this.bombomService = bombomService;
        this.brigadeiroService = brigadeiroService;
        this.pirulitoChocolateService = pirulitoChocolateService;
        this.boloService = boloService;
        this.itemPedidoService = itemPedidoService;
        this.pagamentoService = pagamentoService;
        this.pedidoService = pedidoService;
    }

    //CLIENTE
    public void salvarCliente(ClienteDTO cliente) {
        Cliente clienteModel = toModelCliente(cliente);
        clienteService.salvar(clienteModel);
    }
    public Optional<ClienteDTO> buscarPorIdCliente(int id) {
        return clienteService.buscarPorId(id).map(SgpFacade::toDTOCliente);
    }
    public List<ClienteDTO> listarTodosCliente() {
        List<Cliente> listaCliente = clienteService.listarTodos();
        List<ClienteDTO> listaClienteDto = new ArrayList<>();
        for (Cliente c : listaCliente) {
            listaClienteDto.add(toDTOCliente(c));
        }
        return listaClienteDto;
    }
    public List<ClienteDTO> buscarPorNomeCliente(String nome) {
        List<Cliente> listaCliente = clienteService.buscarPorNome(nome);
        List<ClienteDTO> listaClienteDto = new ArrayList<>();
        for (Cliente c : listaCliente) {
            listaClienteDto.add(toDTOCliente(c));
        }
        return listaClienteDto;
    }
    public boolean atualizarCliente(ClienteDTO cliente) {
        Cliente clienteModel = toModelCliente(cliente);
        return clienteService.atualizar(clienteModel);
    }
    public boolean deletarCliente(int id) {
        return clienteService.deletar(id);
    }


    // CONVERSÕES DE CLIENTE
    public static Cliente toModelCliente(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.getIdCliente());
        cliente.setNome(dto.getNome());
        cliente.setTelefone(dto.getTelefone());
        return cliente;
    }
    public static ClienteDTO toDTOCliente(Cliente model) {
        return new ClienteDTO(
                model.getIdCliente(),
                model.getNome(),
                model.getTelefone(),
                model.getDataCadastro()
        );
    }

    //FUNCIONARIO
    public void salvarFuncionario(FuncionarioDTO funcionario) {
        Funcionario funcionarioModel = toModelFuncionario(funcionario);
        funcionarioService.salvar(funcionarioModel);
    }
    public Optional<FuncionarioDTO> buscarPorIdFuncionario(int id) {
        return funcionarioService.buscarPorId(id).map(SgpFacade::toDTOFuncionario);
    }
    public List<FuncionarioDTO> listarTodosFuncionario() {
        List<Funcionario> listaFuncionario = funcionarioService.listarTodos();
        List<FuncionarioDTO> listaFuncionarioDto = new ArrayList<>();
        for (Funcionario f : listaFuncionario) {
            listaFuncionarioDto.add(toDTOFuncionario(f));
        }
        return listaFuncionarioDto;
    }
    public List<FuncionarioDTO> buscarPorNomeFuncionario(String nome) {
        List<Funcionario> listaFuncionario = funcionarioService.buscarPorNome(nome);
        List<FuncionarioDTO> listaFuncionarioDto = new ArrayList<>();
        for (Funcionario f : listaFuncionario) {
            listaFuncionarioDto.add(toDTOFuncionario(f));
        }
        return listaFuncionarioDto;
    }
    public boolean atualizarFuncionario(FuncionarioDTO funcionario) {
        Funcionario funcionarioModel = toModelFuncionario(funcionario);
        return funcionarioService.atualizar(funcionarioModel);
    }
    public boolean deletarFuncionario(int id) {
        return funcionarioService.deletar(id);
    }

    // CONVERSÕES DE FUNCIONÁRIO
    public static Funcionario toModelFuncionario(FuncionarioDTO dto) {
        Funcionario funcionario = new Funcionario();
        funcionario.setIdFuncionario(dto.getIdFuncionario());
        funcionario.setNomeFuncionario(dto.getNomeFuncionario());
        funcionario.setLogin(dto.getLogin());
        funcionario.setSenha(dto.getSenha());
        funcionario.setCargo(dto.getCargo());
        return funcionario;
    }
    public static FuncionarioDTO toDTOFuncionario(Funcionario model) {
        return new FuncionarioDTO(
                model.getIdFuncionario(),
                model.getNomeFuncionario(),
                model.getLogin(),
                model.getSenha(),
                model.getCargo()
        );
    }

    //PRODUTO
    public void salvarProduto(ProdutoDTO produtoDTO) {
        Produto produtoModel = toModelProduto(produtoDTO);
        produtoService.salvar(produtoModel);
    }
    public Optional<ProdutoDTO> buscarPorIdProduto(int id) {
        return produtoService.buscarPorId(id).map(SgpFacade::toDTOProduto);
    }
    public List<ProdutoDTO> listarTodosProduto() {
        List<Produto> listaProduto = produtoService.listarTodos();
        List<ProdutoDTO> listaProdutoDto = new ArrayList<>();
        for (Produto p : listaProduto) {
            listaProdutoDto.add(toDTOProduto(p));
        }
        return listaProdutoDto;
    }
    public List<ProdutoDTO> buscarPorNomeProduto(String nome) {
        List<Produto> listaProduto = produtoService.buscarPorNome(nome);
        List<ProdutoDTO> listaProdutoDto = new ArrayList<>();
        for (Produto p : listaProduto) {
            listaProdutoDto.add(toDTOProduto(p));
        }
        return listaProdutoDto;
    }
    public boolean atualizarProduto(ProdutoDTO produtoDTO) {
        Produto produtoModel = toModelProduto(produtoDTO);
        return produtoService.atualizar(produtoModel);
    }
    public boolean deletarProduto(int id) {
        return produtoService.deletar(id);
    }


    // CONVERSÕES DE PRODUTO
    public static Produto toModelProduto(ProdutoDTO dto) {
        Produto produto = new Produto();
        produto.setIdProduto(dto.getIdProduto());
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPrecoFinal(dto.getPrecoFinal());
        return produto;
    }
    public static ProdutoDTO toDTOProduto(Produto model) {
        return new ProdutoDTO(
                model.getIdProduto(),
                model.getNome(),
                model.getDescricao(),
                model.getPrecoFinal()
        );
    }

    //BEM CASADO
    public void salvarBemCasado(BemCasadoDTO bemCasadoDTO) {
        BemCasado bemCasadoModel = toModelBemCasado(bemCasadoDTO);
        bemCasadoService.salvar(bemCasadoModel);
    }
    public Optional<BemCasadoDTO> buscarPorIdBemCasado(int id) {
        return bemCasadoService.buscarPorId(id).map(SgpFacade::toDTOBemCasado);
    }
    public List<BemCasadoDTO> listarTodosBemCasado() {
        List<BemCasado> listaBemCasado = bemCasadoService.listarTodos();
        List<BemCasadoDTO> listaBCDto = new ArrayList<>();
        for (BemCasado bc : listaBemCasado) {
            listaBCDto.add(toDTOBemCasado(bc));
        }
        return listaBCDto;
    }
    public List<BemCasadoDTO> buscarPorNomeBemCasado(String nome) {
        List<BemCasado> listaBC = bemCasadoService.buscarPorNome(nome);
        List<BemCasadoDTO> listaBCDto = new ArrayList<>();
        for (BemCasado bc : listaBC) {
            listaBCDto.add(toDTOBemCasado(bc));
        }
        return listaBCDto;
    }
    public boolean atualizarBemCasado(BemCasadoDTO bemCasadoDTO) {
        BemCasado bemCasado = toModelBemCasado(bemCasadoDTO);
        return bemCasadoService.atualizar(bemCasado);
    }
    public boolean deletarBemCasado(int id) {
        return bemCasadoService.deletar(id);
    }


    // CONVERSÕES DE BEM CASADO
    public static BemCasado toModelBemCasado(BemCasadoDTO dto) {
        BemCasado bemCasado = new BemCasado();
        bemCasado.setIdProduto(dto.getIdProduto());
        bemCasado.setNome(dto.getNome());
        bemCasado.setDescricao(dto.getDescricao());
        bemCasado.setPrecoUnidade(dto.getPrecoUnidade());
        return bemCasado;
    }
    public static BemCasadoDTO toDTOBemCasado(BemCasado model) {
        return new BemCasadoDTO(
                model.getIdProduto(),
                model.getNome(),
                model.getDescricao(),
                model.getPrecoUnidade(),
                model.getPrecoFinal()
        );
    }

    //BOLO BOMBOM
    public void salvarBoloBombom(BoloBombomDTO boloBombomDTO) {
        BoloBombom boloBombomModel = toModelBoloBombom(boloBombomDTO);
        boloBombomService.salvar(boloBombomModel);
    }
    public Optional<BoloBombomDTO> buscarPorIdBoloBombom(int id) {
        return boloBombomService.buscarPorId(id).map(SgpFacade::toDTOBoloBombom);
    }
    public List<BoloBombomDTO> listarTodosBoloBombom() {
        List<BoloBombom> listaBoloBombom = boloBombomService.listarTodos();
        List<BoloBombomDTO> listaBBDto = new ArrayList<>();
        for (BoloBombom bb : listaBoloBombom) {
            listaBBDto.add(toDTOBoloBombom(bb));
        }
        return listaBBDto;
    }
    public List<BoloBombomDTO> buscarPorNomeBoloBombom(String nome) {
        List<BoloBombom> listaBB = boloBombomService.buscarPorNome(nome);
        List<BoloBombomDTO> listaBBDto = new ArrayList<>();
        for (BoloBombom bb : listaBB) {
            listaBBDto.add(toDTOBoloBombom(bb));
        }
        return listaBBDto;
    }
    public boolean atualizarBoloBombom(BoloBombomDTO boloBombomDTO) {
        BoloBombom boloBombom = toModelBoloBombom(boloBombomDTO);
        return boloBombomService.atualizar(boloBombom);
    }
    public boolean deletarBoloBombom(int id) {
        return boloBombomService.deletar(id);
    }


    // CONVERSÕES DE BOLO BOMBOM
    public static BoloBombom toModelBoloBombom(BoloBombomDTO dto) {
        BoloBombom boloBombom = new BoloBombom();
        boloBombom.setIdProduto(dto.getIdProduto());
        boloBombom.setNome(dto.getNome());
        boloBombom.setDescricao(dto.getDescricao());
        boloBombom.setPrecoUnidade(dto.getPrecoUnidade());
        boloBombom.setTipoMassa(dto.getTipoMassa());
        boloBombom.setTipoRecheio(dto.getTipoRecheio());
        return boloBombom;
    }
    public static BoloBombomDTO toDTOBoloBombom(BoloBombom model) {
        return new BoloBombomDTO(
                model.getIdProduto(),
                model.getNome(),
                model.getDescricao(),
                model.getTipoMassa(),
                model.getTipoRecheio(),
                model.getPrecoUnidade(),
                model.getPrecoFinal()
        );
    }

    //BOMBOM
    public void salvarBombom(BombomDTO bombomDTO) {
        Bombom bombom = toModelBombom(bombomDTO);
        bombomService.salvar(bombom);
    }
    public Optional<BombomDTO> buscarPorIdBombom(int id) {
        return bombomService.buscarPorId(id).map(SgpFacade::toDTOBombom);
    }
    public List<BombomDTO> listarTodosBombom() {
        List<Bombom> listaBombom = bombomService.listarTodos();
        List<BombomDTO> listaBBDto = new ArrayList<>();
        for (Bombom bb : listaBombom) {
            listaBBDto.add(toDTOBombom(bb));
        }
        return listaBBDto;
    }
    public List<BombomDTO> buscarPorNomeBombom(String nome) {
        List<Bombom> listaBB = bombomService.buscarPorNome(nome);
        List<BombomDTO> listaBBDto = new ArrayList<>();
        for (Bombom bb : listaBB) {
            listaBBDto.add(toDTOBombom(bb));
        }
        return listaBBDto;
    }
    public boolean atualizarBombom(BombomDTO bombomDTO) {
        Bombom bombom = toModelBombom(bombomDTO);
        return bombomService.atualizar(bombom);
    }
    public boolean deletarBombom(int id) {
        return bombomService.deletar(id);
    }


    // CONVERSÕES DE BOMBOM
    public static Bombom toModelBombom(BombomDTO dto) {
        Bombom bombom = new Bombom();
        bombom.setIdProduto(dto.getIdProduto());
        bombom.setNome(dto.getNome());
        bombom.setDescricao(dto.getDescricao());
        bombom.setPrecoUnidade(dto.getPrecoUnidade());
        bombom.setSaborBombom(dto.getSaborBombom());
        bombom.setTipoRecheio(dto.getTipoRecheio());
        return bombom;
    }
    public static BombomDTO toDTOBombom(Bombom model) {
        return new BombomDTO(
                model.getIdProduto(),
                model.getNome(),
                model.getDescricao(),
                model.getSaborBombom(),
                model.getTipoRecheio(),
                model.getPrecoUnidade(),
                model.getPrecoFinal()
        );
    }

    //BRIGADEIRO
    public void salvarBrigadeiro(BrigadeiroDTO brigadeiroDTO) {
        Brigadeiro brigadeiro = toModelBrigadeiro(brigadeiroDTO);
        brigadeiroService.salvar(brigadeiro);
    }
    public Optional<BrigadeiroDTO> buscarPorIdBrigadeiro(int id) {
        return brigadeiroService.buscarPorId(id).map(SgpFacade::toDTOBrigadeiro);
    }
    public List<BrigadeiroDTO> listarTodosBrigadeiro() {
        List<Brigadeiro> listaBrigadeiro = brigadeiroService.listarTodos();
        List<BrigadeiroDTO> listaBrigDto = new ArrayList<>();
        for (Brigadeiro bg : listaBrigadeiro) {
            listaBrigDto.add(toDTOBrigadeiro(bg));
        }
        return listaBrigDto;
    }
    public List<BrigadeiroDTO> buscarPorNomeBrigadeiro(String nome) {
        List<Brigadeiro> listaBg = brigadeiroService.buscarPorNome(nome);
        List<BrigadeiroDTO> listaBgDto = new ArrayList<>();
        for (Brigadeiro bg : listaBg) {
            listaBgDto.add(toDTOBrigadeiro(bg));
        }
        return listaBgDto;
    }
    public boolean atualizarBrigadeiro(BrigadeiroDTO brigadeiroDTO) {
        Brigadeiro brigadeiro = toModelBrigadeiro(brigadeiroDTO);
        return brigadeiroService.atualizar(brigadeiro);
    }
    public boolean deletarBrigadeiro(int id) {
        return brigadeiroService.deletar(id);
    }


    // CONVERSÕES DE BRIGADEIRO
    public static Brigadeiro toModelBrigadeiro(BrigadeiroDTO dto) {
        Brigadeiro brigadeiro = new Brigadeiro();
        brigadeiro.setIdProduto(dto.getIdProduto());
        brigadeiro.setNome(dto.getNome());
        brigadeiro.setDescricao(dto.getDescricao());
        brigadeiro.setPrecoUnidade(dto.getPrecoUnidade());
        brigadeiro.setPersonalizado(dto.isPersonalizado());
        brigadeiro.setTema(dto.getTema());
        brigadeiro.setSaborBrigadeiro(dto.getSaborBrigadeiro());
        return brigadeiro;
    }
    public static BrigadeiroDTO toDTOBrigadeiro(Brigadeiro model) {
        return new BrigadeiroDTO(
                model.getIdProduto(),
                model.getNome(),
                model.getDescricao(),
                model.isPersonalizado(),
                model.getTema(),
                model.getSaborBrigadeiro(),
                model.getPrecoUnidade(),
                model.getPrecoFinal()
        );
    }

    //PIRULITO CHOCOLATE
    public void salvarPirulito(PirulitoChocolateDTO pirulitoChocolateDTO) {
        PirulitoChocolate pirulitoChocolate = toModelPirulito(pirulitoChocolateDTO);
        pirulitoChocolateService.salvar(pirulitoChocolate);
    }
    public Optional<PirulitoChocolateDTO> buscarPorIdPirulito(int id) {
        return pirulitoChocolateService.buscarPorId(id).map(SgpFacade::toDTOPirulito);
    }
    public List<PirulitoChocolateDTO> listarTodosPirulito() {
        List<PirulitoChocolate> listaPirulito = pirulitoChocolateService.listarTodos();
        List<PirulitoChocolateDTO> listaPirulitoDto = new ArrayList<>();
        for (PirulitoChocolate pc : listaPirulito) {
            listaPirulitoDto.add(toDTOPirulito(pc));
        }
        return listaPirulitoDto;
    }
    public List<PirulitoChocolateDTO> buscarPorNomePirulito(String nome) {
        List<PirulitoChocolate> listaPc = pirulitoChocolateService.buscarPorNome(nome);
        List<PirulitoChocolateDTO> listaPcDto = new ArrayList<>();
        for (PirulitoChocolate pc : listaPc) {
            listaPcDto.add(toDTOPirulito(pc));
        }
        return listaPcDto;
    }
    public boolean atualizarPirulito(PirulitoChocolateDTO pirulitoChocolateDTO) {
        PirulitoChocolate pirulitoChocolate = toModelPirulito(pirulitoChocolateDTO);
        return pirulitoChocolateService.atualizar(pirulitoChocolate);
    }
    public boolean deletarPirulito(int id) {
        return pirulitoChocolateService.deletar(id);
    }


    // CONVERSÕES DE PIRULITO
    public static PirulitoChocolate toModelPirulito(PirulitoChocolateDTO dto) {
        PirulitoChocolate pirulitoChocolate = new PirulitoChocolate();
        pirulitoChocolate.setIdProduto(dto.getIdProduto());
        pirulitoChocolate.setNome(dto.getNome());
        pirulitoChocolate.setDescricao(dto.getDescricao());
        pirulitoChocolate.setPrecoUnidade(dto.getPrecoUnidade());
        pirulitoChocolate.setSaborPirulito(dto.getSaborPirulito());
        return pirulitoChocolate;
    }
    public static PirulitoChocolateDTO toDTOPirulito(PirulitoChocolate model) {
        return new PirulitoChocolateDTO(
                model.getIdProduto(),
                model.getNome(),
                model.getDescricao(),
                model.getSaborPirulito(),
                model.getPrecoUnidade(),
                model.getPrecoFinal()
        );
    }

    //BOLO
    public void salvarBolo(BoloDTO boloDTO) {
        Bolo bolo = toModelBolo(boloDTO);
        boloService.salvar(bolo);
    }
    public Optional<BoloDTO> buscarPorIdBolo(int id) {
        return boloService.buscarPorId(id).map(SgpFacade::toDTOBolo);
    }
    public List<BoloDTO> listarTodosBolo() {
        List<Bolo> listaBolo = boloService.listarTodos();
        List<BoloDTO> listaBoloDto = new ArrayList<>();
        for (Bolo bolo : listaBolo) {
            listaBoloDto.add(toDTOBolo(bolo));
        }
        return listaBoloDto;
    }
    public List<BoloDTO> buscarPorNomeBolo(String nome) {
        List<Bolo> listaBolo = boloService.buscarPorNome(nome);
        List<BoloDTO> listaBoloDto = new ArrayList<>();
        for (Bolo bolo : listaBolo) {
            listaBoloDto.add(toDTOBolo(bolo));
        }
        return listaBoloDto;
    }
    public boolean atualizarBolo(BoloDTO boloDTO) {
        Bolo bolo = toModelBolo(boloDTO);
        return boloService.atualizar(bolo);
    }
    public boolean deletarBolo(int id) {
        return boloService.deletar(id);
    }


    // CONVERSÕES DE BOLO
    public static Bolo toModelBolo(BoloDTO dto) {
        Bolo bolo = new Bolo();
        bolo.setIdProduto(dto.getIdProduto());
        bolo.setNome(dto.getNome());
        bolo.setDescricao(dto.getDescricao());
        bolo.setDiametro(dto.getDiametro());
        bolo.setPeso(dto.getPeso());
        bolo.setTipoMassa(dto.getTipoMassa());
        bolo.setTipoCobertura(dto.getTipoCobertura());
        bolo.setAndares(dto.getAndares());
        bolo.setPrecoDiametro(dto.getPrecoDiametro());
        bolo.setTipoRecheio(dto.getTipoRecheio());
        return bolo;
    }
    public static BoloDTO toDTOBolo(Bolo model) {
        return new BoloDTO(
                model.getIdProduto(),
                model.getNome(),
                model.getDescricao(),
                model.getDiametro(),
                model.getPeso(),
                model.getTipoMassa(),
                model.getTipoCobertura(),
                model.getAndares(),
                model.getPrecoDiametro(),
                model.getTipoRecheio(),
                model.getPrecoFinal()
        );
    }

    //ITEM PEDIDO
    public void salvarItemPedido(ItemPedidoDTO itemPedidoDTO) {
        ItemPedido itemPedido = toModelItemPedido(itemPedidoDTO);
        itemPedidoService.salvar(itemPedido);
    }
    public Optional<ItemPedidoDTO> buscarPorIdItemPedido(int id) {
        return itemPedidoService.buscarPorId(id).map(SgpFacade::toDTOItemPedido);
    }
    public List<ItemPedidoDTO> listarTodosItemPedido() {
        List<ItemPedido> listaIp = itemPedidoService.listarTodos();
        List<ItemPedidoDTO> listaIpDto = new ArrayList<>();
        for (ItemPedido ip : listaIp) {
            listaIpDto.add(toDTOItemPedido(ip));
        }
        return listaIpDto;
    }
    public List<ItemPedidoDTO> buscarPorPedidoItemPedido(int idPedido) {
        List<ItemPedido> listaIp = itemPedidoService.buscarPorPedido(idPedido);
        List<ItemPedidoDTO> listaIpDto = new ArrayList<>();
        for (ItemPedido ip : listaIp) {
            listaIpDto.add(toDTOItemPedido(ip));
        }
        return listaIpDto;
    }
    public boolean atualizarItemPedido(ItemPedidoDTO itemPedidoDTO) {
        ItemPedido itemPedido = toModelItemPedido(itemPedidoDTO);
        return itemPedidoService.atualizar(itemPedido);
    }
    public boolean deletarItemPedido(int id) {
        return itemPedidoService.deletar(id);
    }


    // CONVERSÕES DE ITEM PEDIDO
    public static ItemPedido toModelItemPedido(ItemPedidoDTO dto) {
        ItemPedido itemPedido = new ItemPedido();
        itemPedido.setIdItem(dto.getIdItem());
        itemPedido.setIdPedido(dto.getIdPedido());
        itemPedido.setIdProduto(dto.getIdProduto());
        itemPedido.setQuantidade(dto.getQuantidade());
        itemPedido.setObservacoes(dto.getObservacoes());
        return itemPedido;
    }
    public static ItemPedidoDTO toDTOItemPedido(ItemPedido model) {
        return new ItemPedidoDTO(
                model.getIdItem(),
                model.getIdPedido(),
                model.getIdProduto(),
                model.getQuantidade(),
                model.getObservacoes(),
                model.getValorParcial()
        );
    }

    //PAGAMENTO
    public void salvarPagamento(PagamentoDTO pagamentoDTO) {
        Pagamento pagamento = toModelPagamento(pagamentoDTO);
        pagamentoService.salvar(pagamento);
    }
    public Optional<PagamentoDTO> buscarPorIdPagamento(int id) {
        return pagamentoService.buscarPorId(id).map(SgpFacade::toDTOPagamento);
    }
    public List<PagamentoDTO> listarTodosPagamento() {
        List<Pagamento> listaPag = pagamentoService.listarTodos();
        List<PagamentoDTO> listaPagDto = new ArrayList<>();
        for (Pagamento pag : listaPag) {
            listaPagDto.add(toDTOPagamento(pag));
        }
        return listaPagDto;
    }
    public List<PagamentoDTO> buscarPorPedidoPagamento(int idPedido) {
        List<Pagamento> listaPag = pagamentoService.buscarPorPedido(idPedido);
        List<PagamentoDTO> listaPagDto = new ArrayList<>();
        for (Pagamento pag : listaPag) {
            listaPagDto.add(toDTOPagamento(pag));
        }
        return listaPagDto;
    }
    public boolean atualizarPagamento(PagamentoDTO pagamentoDTO) {
        Pagamento pagamento = toModelPagamento(pagamentoDTO);
        return pagamentoService.atualizar(pagamento);
    }
    public boolean deletarPagamento(int id) {
        return pagamentoService.deletar(id);
    }


    // CONVERSÕES PAGAMENTO
    public static Pagamento toModelPagamento(PagamentoDTO dto) {
        Pagamento pagamento = new Pagamento();
        pagamento.setIdPagamento(dto.getIdPagamento());
        pagamento.setIdPedido(dto.getIdPedido());
        pagamento.setValorPago(dto.getValorPago());
        pagamento.setDataPagamento(dto.getDataPagamento());
        pagamento.setComprovante(dto.getComprovante());
        return pagamento;
    }
    public static PagamentoDTO toDTOPagamento(Pagamento model) {
        return new PagamentoDTO(
                model.getIdPagamento(),
                model.getIdPedido(),
                model.getValorPago(),
                model.getDataPagamento(),
                model.getComprovante()
        );
    }

    //PEDIDO
    public void salvarPedido(PedidoDTO pedidoDTO) {
        Pedido pedido = toModelPedido(pedidoDTO);
        pedidoService.salvar(pedido);
    }
    public Optional<PedidoDTO> buscarPorIdPedido(int id) {
        return pedidoService.buscarPorId(id).map(SgpFacade::toDTOPedido);
    }
    public List<PedidoDTO> listarTodosPedido() {
        List<Pedido> listaPed = pedidoService.listarTodos();
        List<PedidoDTO> listaPedDto = new ArrayList<>();
        for (Pedido p : listaPed) {
            listaPedDto.add(toDTOPedido(p));
        }
        return listaPedDto;
    }
    public List<PedidoDTO> buscarPorClientePedido(int idCliente) {
        List<Pedido> listaPed = pedidoService.buscarPorCliente(idCliente);
        List<PedidoDTO> listaPedDto = new ArrayList<>();
        for (Pedido p : listaPed) {
            listaPedDto.add(toDTOPedido(p));
        }
        return listaPedDto;
    }

    public List<PedidoDTO> buscarPorStatusPedido(String status) {
        List<Pedido> listaPed = pedidoService.buscarPorStatus(status);
        List<PedidoDTO> listaPedDto = new ArrayList<>();
        for (Pedido p : listaPed) {
            listaPedDto.add(toDTOPedido(p));
        }
        return listaPedDto;
    }

    public boolean atualizarPedido(PedidoDTO pedidoDTO) {
        Pedido pedido = toModelPedido(pedidoDTO);
        return pedidoService.atualizar(pedido);
    }
    public boolean deletarPedido(int id) {
        return pedidoService.deletar(id);
    }


    // CONVERSÕES PEDIDO
    public static Pedido toModelPedido(PedidoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(dto.getIdPedido());
        pedido.setIdCliente(dto.getIdCliente());
        pedido.setIdFuncionario(dto.getIdFuncionario());
        pedido.setDataPedido(dto.getDataPedido());
        pedido.setDataAgendada(dto.getDataAgendada());
        pedido.setHoraAgendada(dto.getHoraAgendada());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setValorPago(dto.getValorPago());
        pedido.setStatus(dto.getStatus());
        pedido.setTipoAtendimento(dto.getTipoAtendimento());
        pedido.setEndereco(dto.getEndereco());
        pedido.setDetalhesEspecificos(dto.getDetalhesEspecificos());
        pedido.setItensPedido(dto.getItensPedido());
        pedido.setPagamentos(dto.getPagamentos());
        return pedido;
    }
    public static PedidoDTO toDTOPedido(Pedido model) {
        return new PedidoDTO(
                model.getIdPedido(),
                model.getIdCliente(),
                model.getIdFuncionario(),
                model.getDataPedido(),
                model.getDataAgendada(),
                model.getHoraAgendada(),
                model.getValorTotal(),
                model.getValorPago(),
                model.getStatus(),
                model.getTipoAtendimento(),
                model.getEndereco(),
                model.getDetalhesEspecificos(),
                model.getItensPedido(),
                model.getPagamentos()
        );
    }
}
