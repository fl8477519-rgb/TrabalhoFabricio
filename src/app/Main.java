package app;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import modelo.Cliente;
import modelo.Loja;
import modelo.Produto;
import modelo.Venda;
import persistencia.*;
import menus.MenuPrincipal;
import menus.MenuCliente;
import menus.MenuProduto;
import menus.MenuVenda;
import menus.MenuLoja;

public class Main {

    public static void main(String[] args) {
        int opcao=0;
        Scanner sc = new Scanner(System.in);
        do {
            try {
                MenuPrincipal.menuPrincipal();
                opcao = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                sc.nextLine();


            }

            switch (opcao) {
                case 1:
                    controllerCliente();
                    break;

                case 2:
                    controllerProduto();
                    break;

                case 3:
                    controllerVenda();
                    break;

                case 4:
                    controllerLoja();
                    break;

                case 5:
                    Arquivos.resetarInicializarLoja();
                    break;

                case 6:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 6);

    }

    private static void controllerLoja() {

        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        do {
            MenuLoja.exibir();
            if (sc.hasNextInt()) {
                opcao = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Digite apenas números!");
                sc.nextLine();

            }
            try {
                switch (opcao) {

                    case 1:
                        Loja loja = preencheLoja();

                        if (LojaDao.salvar(loja)) {
                            Arquivos.incrementaId("lojas");
                            System.out.println("Loja cadastrada com sucesso!");
                        } else {
                            System.out.println("Falha ao cadastrar loja!");
                        }
                        break;

                    case 2:
                        List<Loja> lojas = LojaDao.listar();
                        imprimeLojas(lojas);
                        break;

                    case 3:
                        System.out.print("Id da loja: ");
                        int idBusca = sc.nextInt();

                        Loja achada = LojaDao.buscaPorId(idBusca);

                        if (achada == null) {
                            System.out.println("Loja não encontrada!");
                        } else {
                            System.out.println(achada);
                        }
                        break;

                        case 4:
    System.out.println("Digite o nome da Loja que  Desejar buscar");
    String nomeLoja =sc.nextLine();
    List<Loja>lista= LojaDao.buscarLojaNome(nomeLoja);
    if (lista.isEmpty()){
        System.out.println("Loja não  Encontrado");
    }else {
        System.out.println("Loja  Encontrado");
    }
    for (Loja l :lista){
        System.out.println(l);
    }
                                          break;
                    case 5:
                        System.out.print("Id da loja que deseja atualizar: ");
                        int idAtualiza = sc.nextInt();
                        sc.nextLine();

                        if (LojaDao.buscaPorId(idAtualiza) == null) {
                            System.out.println("Loja não encontrada!");
                        } else {
                            Loja nova = preencheLoja();
                            nova.setId(idAtualiza);

                            if (LojaDao.atualizar(nova)) {
                                System.out.println("Loja atualizada!");
                            } else {
                                System.out.println("Falha ao atualizar!");
                            }
                        }
                        break;

                    case 6:
                        System.out.print("Id da loja que deseja deletar: ");
                        int idDeleta = sc.nextInt();

                        if (LojaDao.deletar(idDeleta)) {
                            System.out.println("Loja deletada!");
                        } else {
                            System.out.println("Não foi possível deletar!");
                        }
                        break;

                    case 7:
                        System.out.println("Voltando ao menu principal...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Atenção Digite valores  válidos");
                sc.nextLine();

            }
        } while (opcao != 7);
    }

    private static void imprimeLojas(List<Loja> lojas) {

        for (Loja l : lojas) {
            System.out.println(l);
        }
    }

    private static Loja preencheLoja() {

        Scanner sc = new Scanner(System.in);
        Loja loja = new Loja();

        int idLoja = Arquivos.lerId("lojas");
        idLoja++;

        loja.setId(idLoja);

        System.out.print("Nome: ");
        loja.setNome(sc.nextLine());

        System.out.print("Endereço: ");
        loja.setEndereco(sc.nextLine());

        return loja;
    }

    private static void controllerCliente() {

        Scanner sc = new Scanner(System.in);
        int opcao=0;

        do {
            try {
                MenuCliente.exibir();

                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {

                    case 1:
                        Cliente cliente = preencheCliente();

                        if (ClienteDao.salvar(cliente)) {
                            Arquivos.incrementaId("clientes");
                            System.out.println("Cliente cadastrado com sucesso!");
                        } else {
                            System.out.println("Falha ao cadastrar cliente!");
                        }
                        break;

                    case 2:
                        List<Cliente> clientes = ClienteDao.listar();
                        imprimeClientes(clientes);
                        break;

                    case 3:
                        System.out.print("Id do cliente: ");
                        int idBusca = sc.nextInt();

                        Cliente achado = ClienteDao.buscaPorId(idBusca);

                        if (achado == null) {
                            System.out.println("Cliente não encontrado!");
                        } else {
                            System.out.println(achado);
                        }
                        break;
                    case 4 :
                        System.out.println("Digite o nome que Desejar buscar");
                        String nomeCliente =sc.nextLine();
                        List<Cliente>lista= ClienteDao.buscaPorNome(nomeCliente);
                        if (lista.isEmpty()){
                            System.out.println("Cliente não  Encontrado");
                        }else {
                            System.out.println("Cliente  Encontrado");
                        }
                            for (Cliente c :lista){
                                System.out.println(c);
                            }

                        break;

                    case 5:
                        System.out.print("Id do cliente que deseja atualizar: ");
                        int idAtualiza = sc.nextInt();
                        sc.nextLine();

                        if (ClienteDao.buscaPorId(idAtualiza) == null) {
                            System.out.println("Cliente não encontrado!");
                        } else {
                            Cliente novo = preencheCliente();
                            novo.setId(idAtualiza);

                            if (ClienteDao.atualizar(novo)) {
                                System.out.println("Cliente atualizado!");
                            } else {
                                System.out.println("Falha ao atualizar!");
                            }


                        }
                        break;


                    case 6:
                        System.out.print("Id do cliente que deseja deletar: ");
                        int idDeleta = sc.nextInt();

                        if (ClienteDao.deletar(idDeleta)) {
                            System.out.println("Cliente deletado!");
                        } else {
                            System.out.println("Não foi possível deletar!");
                        }
                        break;

                    case 7:
                        System.out.println("Voltando ao menu principal...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            }catch(Exception e ) {
                System.out.print("Digite numeros Válidos");
                sc.nextLine();
            }

        } while (opcao !=  7);
    }

    private static void imprimeClientes(List<Cliente> clientes) {
        for (Cliente c : clientes) {
            System.out.println(c.toString());
        }
    }

    private static Cliente preencheCliente() {
        Scanner sc = new Scanner(System.in);
        Cliente c = new Cliente();

        int idCliente = Arquivos.lerId("clientes");
        idCliente++;
        c.setId(idCliente);
        System.out.print("Nome: ");
        c.setNome(sc.nextLine());

        String cpf;
        boolean cpfValido;

        do {
            System.out.print("Cpf (11 dígitos): ");
            cpf = sc.nextLine();

            cpfValido = cpf.length() == 11;

            for (int i = 0; i < cpf.length(); i++) {
                if (!Character.isDigit(cpf.charAt(i))) {
                    cpfValido = false;
                    break;
                }
            }

            if (!cpfValido) {
                System.out.println("CPF inválido! Digite 11 números.");
            }

        } while (!cpfValido);

        c.setCpf(cpf);

        String telefone;
        boolean telefoneValido;

        do {
            System.out.print("Telefone (11 dígitos): ");
            telefone = sc.nextLine();

            telefoneValido = telefone.length() == 11;

            for (int i = 0; i < telefone.length(); i++) {
                if (!Character.isDigit(telefone.charAt(i))) {
                    telefoneValido = false;
                    break;
                }
            }

            if (!telefoneValido) {
                System.out.println("Telefone inválido! Digite 11 números.");
            }

        } while (!telefoneValido);

        c.setTelefone(telefone);

        return c;
    }
    private static Cliente buscaRecursiva(List<Cliente> lista, int id, int i) {
        if (i >= lista.size()) {
            return null;
        }
        if (lista.get(i).getId() == id) {
            return lista.get(i);
        }
        return buscaRecursiva(lista, id, i + 1);
    }

    private static void controllerProduto() {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        do {
            try {
                MenuProduto.exibir();

                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        Produto produto = preencheProduto();
                        if (ProdutoDao.salvar(produto)) {
                            Arquivos.incrementaId("produtos");
                            System.out.println("Produto salvo com sucesso!");
                        } else
                            System.out.println("Falha ao salvar o produto!");
                        break;
                    case 2:
                        List<Produto> produtos = ProdutoDao.listar();
                        imprimeProdutos(produtos);
                        break;
                    case 3:
                        System.out.print("Id do produto: ");
                        int idBusca = sc.nextInt();
                        Produto achado = ProdutoDao.buscaPorId(idBusca);
                        if (achado == null) {
                            System.out.println("Produto não encontrado!");
                        } else {
                            System.out.println(achado.toString());
                        }
                        break;
                    case 4:
                        System.out.print("Digite o nome do produto que deseja buscar: ");
                        String nomeProduce = sc.nextLine();

                        List<Produto> encontrados = ProdutoDao.buscarProduto(nomeProduce);
                        if (encontrados.isEmpty()) {
                            System.out.println("Produto não encontrado!");
                        } else {
                            System.out.println("Produto(s) encontrado(s):");
                            for (Produto p : encontrados) {
                                System.out.println(p);
                            }
                        }
                        break;


                    case 5:// atualizar
                        System.out.print("Id do produto que quer atualizar: ");
                        int idAtualiza = sc.nextInt();
                        if (ProdutoDao.buscaPorId(idAtualiza) == null) {
                            System.out.println("Produto não encontrado!");
                        } else {
                            System.out.println("Digite os novos dados:");
                            Produto novo = preencheProduto();
                            novo.setId(idAtualiza);
                            if (ProdutoDao.atualizar(novo)) {
                                System.out.println("Produto atualizado!");
                            } else
                                System.out.println("Falha ao atualizar!");
                        }
                        break;
                    case 6:// deletar
                        System.out.print("Id do produto que quer deletar: ");
                        int idDeleta = sc.nextInt();
                        if (ProdutoDao.deletar(idDeleta)) {
                            System.out.println("Produto deletado!");
                        } else
                            System.out.println("Não foi possível deletar!");
                        break;
                    case 7:// voltar
                        break;
                    default:
                        System.out.println("Opção inválida!");

                }


            }catch(InputMismatchException e) {
                System.out.print("Digite apenas Numeros validos");
                sc.nextLine();

            }


        } while (opcao != 7);
    }

    private static void imprimeProdutos(List<Produto> produtos) {
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }
    }

    private static Produto preencheProduto() {
        Scanner sc = new Scanner(System.in);
        Produto p = new Produto();

        int idProduto = Arquivos.lerId("produtos"); // puxa automático
        idProduto++;
        p.setId(idProduto);

        System.out.print("Nome: ");
        p.setNome(sc.nextLine());

        System.out.print("Categoria: ");
        p.setCategoria(sc.nextLine());

        System.out.print("Tamanho: ");
        p.setTamanho(sc.nextLine());

        while (true) {
            try {
                System.out.print("Preço: ");
                double preco = Double.parseDouble(sc.nextLine().replace(",", "."));
                if (preco < 0) {
                    System.out.println("O preço não pode ser negativo!");

                }
                p.setPreco(preco);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números válidos!");
            }
        }

        System.out.print("Quantidade em estoque: ");
        p.setQuantidadeEstoque(Integer.parseInt(sc.nextLine()));

        return p;
    }

    private static void controllerVenda() {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        do {
            try {
                MenuVenda.exibir();
                opcao = sc.nextInt();
                sc.nextLine();
                switch (opcao) {
                    case 1:
                        Venda venda = preencheVenda();
                        if (venda != null) {
                            if (VendaDao.salvar(venda)) {
                                Arquivos.incrementaId("vendas");
                                System.out.println("Venda salva com sucesso!");
                            } else
                                System.out.println("Falha ao salvar a venda!");
                        }
                        break;
                    case 2://
                        List<Venda> vendas = VendaDao.listar();
                        imprimeVendas(vendas);
                        break;
                    case 3:
                        System.out.print("Id da venda: ");
                        int idBusca = sc.nextInt();
                        Venda achada = VendaDao.buscaPorId(idBusca);
                        if (achada == null) {
                            System.out.println("Venda não encontrada!");
                        } else {
                            System.out.println(achada.toString());
                        }
                        break;
                    case 4 :
                        System.out.print("Digite o nome do produto que deseja buscar: ");
                        String nomeProduto = sc.nextLine();

                        List<Venda> encontradas = VendaDao.buscarPorProduto(nomeProduto);
                        if (encontradas.isEmpty()) {
                            System.out.println("Nenhuma venda encontrada para este produto!");
                        } else {
                            System.out.println("Venda(s) encontrada(s):");
                            for (Venda v : encontradas) {
                                System.out.println(v);
                            }
                        }
                        break;
                    case 5:
                        // atualizar
                        System.out.print("Id da venda que quer atualizar: ");
                        int idAtualiza = sc.nextInt();
                        if (VendaDao.buscaPorId(idAtualiza) == null) {
                            System.out.println("Venda não encontrada!");
                        } else {
                            System.out.println("Digite os novos dados:");
                            Venda nova = preencheVenda();
                            if (nova != null) {
                                nova.setId(idAtualiza);
                                if (VendaDao.atualizar(nova)) {
                                    System.out.println("Venda atualizada!");
                                } else
                                    System.out.println("Falha ao atualizar!");
                            }
                        }
                        break;
                    case 6:
                        System.out.print("Id da venda que quer deletar: ");
                        int idDeleta = sc.nextInt();
                        if (VendaDao.deletar(idDeleta)) {
                            System.out.println("Venda deletada!");
                        } else
                            System.out.println("Não foi possível deletar!");
                        break;
                    case 7:
                        break;
                    default:
                        System.out.println("Opção inválida!");

                }
            }catch(Exception e ) {
                System.out.print("Atenção Digite Apenas números validos ");
                sc.nextLine();
            }
        } while (opcao != 7);
    }

    private static void imprimeVendas(List<Venda> vendas) {
        for (Venda v : vendas) {
            System.out.println(v.toString());
        }
    }

    private static Venda preencheVenda() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Id do cliente: ");
        Cliente cliente = ClienteDao.buscaPorId(sc.nextInt());
        if (cliente == null) {
            System.out.println("Cliente não encontrado! Venda cancelada.");
            return null;
        }

        System.out.print("Id do produto: ");
        Produto produto = ProdutoDao.buscaPorId(sc.nextInt());
        if (produto == null) {
            System.out.println("Produto não encontrado! Venda cancelada.");
            return null;
        }

        Venda v = new Venda();
        int idVenda = Arquivos.lerId("vendas");
        idVenda++;
        v.setId(idVenda);
        v.setCliente(cliente);
        v.setProduto(produto);

        return v;
    }
}