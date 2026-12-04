package persistencia;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import modelo.Cliente;
import modelo.Produto;

public class ClienteDao implements Serializable {

    public static boolean salvar(Cliente cliente) {
        try {
            File pasta = new File(Arquivos.raizClientes);
            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            File arquivoCliente = new File(pasta, cliente.getId() + ".txt");
            try (ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream(arquivoCliente))) {
                out.writeObject(cliente);
            }
            return true;

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado");
            e.printStackTrace();
            return false;

        } catch (IOException e) {
            System.out.println("Falha ao acessar o arquivo");
            e.printStackTrace();
            return false;
        }
    }

    public static List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        File dir = new File(Arquivos.raizClientes);

        if (!dir.exists() || dir.list() == null) {
            return lista;
        }

        String[] arquivos = dir.list();
        for (String arquivo : arquivos) {
            if (arquivo.endsWith(".txt")) {
                Cliente cliente = leArquivoCliente(arquivo);
                if (cliente != null) {
                    lista.add(cliente);
                }
            }
        }
        return lista;
    }

    private static Cliente leArquivoCliente(String arquivo) {
        Cliente cliente = null;
        File arquivoCliente = new File(Arquivos.raizClientes, arquivo);

        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(arquivoCliente))) {
            cliente = (Cliente) in.readObject();
        } catch (ClassNotFoundException e) {
            System.out.println("Classe não encontrada!");
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Falha ao acessar arquivo");
            e.printStackTrace();
        }

        return cliente;
    }

    public static boolean deletar(int id) {
        File arquivo = new File(Arquivos.raizClientes, id + ".txt");
        return arquivo.delete();
    }

    public static boolean atualizar(Cliente cliente) {
        return salvar(cliente);
    }

    public static Cliente buscaPorId(int id) {
        File arquivo = new File(Arquivos.raizClientes, id + ".txt");
        if (!arquivo.exists()) {
            return null;
        }
        return leArquivoCliente(id + ".txt");
    }

    public static List<Cliente> buscaPorNome(String nomeCliente) {

        Scanner sc = new Scanner(System.in);
        List<Cliente> encontrados = new ArrayList<>();

        for (Cliente c : listar()) {
            if (c.getNome().equalsIgnoreCase(nomeCliente)) {
                encontrados.add(c);
            }
        }

        return encontrados;
    }
}
