package persistencia;

import java.io.*;
import java.util.Scanner;

public class Arquivos {
    public static String raiz = "./dados/";
    public static String raizClientes = raiz + "clientes/";
    public static String raizProdutos = raiz + "produtos/";
    public static String raizLojas = raiz + "lojas/";
    public static String raizVendas = raiz + "vendas/";

    public static String raizIds = raiz + "ids/";
    public static String idCliente = raizIds + "idclientes.txt";
    public static String idProdutos = raizIds + "idprodutos.txt";
    public static String idLojas = raizIds + "idlojas.txt";
    public static String idVendas = raizIds + "idvendas.txt";

    // Resolve o erro inicial sem precisar alterar nenhum DAO
    public static void inicializarSeNaoExistir() {
        File dir = new File(raiz);
        if (!dir.exists()) {
            resetarInicializarLoja();
        }
    }

    public static void resetarInicializarLoja() {
        File dir = new File(raiz);
        if (dir.isDirectory()) {
            excluirDiretorio(raiz);
        }
        new File(raiz).mkdirs();
        new File(raizClientes).mkdirs();
        new File(raizProdutos).mkdirs();
        new File(raizLojas).mkdirs();
        new File(raizVendas).mkdirs();
        new File(raizIds).mkdirs();

        gravarId("clientes", 0);
        gravarId("produtos", 0);
        gravarId("lojas", 0);
        gravarId("vendas", 0);
    }

    public static void incrementaId(String nome) {
        int id = lerId(nome);
        id++;
        gravarId(nome, id);
    }

    public static void gravarId(String nome, int i) {
        try {
            File pastaIds = new File(raizIds);
            if (!pastaIds.exists()) pastaIds.mkdirs();
            PrintWriter print = new PrintWriter(new FileWriter(raizIds + "id" + nome + ".txt"));
            print.print(i);
            print.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int lerId(String nome) {
        File arquivo = new File(raizIds + "id" + nome + ".txt");
        if (!arquivo.exists()) {
            gravarId(nome, 0);
        }
        try {
            Scanner sc = new Scanner(arquivo);
            int id = sc.nextInt();
            sc.close();
            return id;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static boolean excluirDiretorio(String nomeDir) {
        File dir = new File(nomeDir);
        if (dir.isDirectory()) {
            if (!dir.delete()) {
                return excluirFilhos(dir);
            }
        }
        return true;
    }

    private static boolean excluirFilhos(File dir) {
        if (dir.isDirectory()) {
            String[] arquivos = dir.list();
            if (arquivos != null) {
                for (String arq : arquivos) {
                    if (!excluirFilhos(new File(dir, arq))) return false;
                }
            }
        }
        return dir.delete();
    }

    public static void resetarInicializar() {
        resetarInicializarLoja();
    }
}