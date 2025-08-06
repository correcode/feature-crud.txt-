package service;

import model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<User> usuarios;
    private final String caminhoArquivo = "src/data/usuarios/usuarios.txt";

    public UserService() {
        this.usuarios = new ArrayList<>();
        carregarDoArquivo();
    }

    public void adicionarUsuario(User usuario) {
        usuarios.add(usuario);
    }

    public List<User> listarUsuarios() {
        return usuarios;
    }

    public boolean atualizarUsuario(int id, String novoNome, String novoEmail, int novaIdade) {
        for (User u : usuarios) {
            if(u.getId() == id) {
                u.setNome(novoNome);
                u.setEmail(novoEmail);
                u.setIdade(novaIdade);
                return true;
            }
        }
        return false;
    }

    public boolean removerUsuario(int id) {
        boolean removido = usuarios.removeIf(u -> u.getId() == id);
        if (removido) {
            salvarNoArquivo();
        }
        return removido;
    }

    //Metodos de persistencia

    public void salvarNoArquivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (User u : usuarios) {
                writer.write(u.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar no arquivo: " + e.getMessage());
        }
    }

    private void carregarDoArquivo() {
        File arquivo = new File(caminhoArquivo);
        if(!arquivo.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                usuarios.add(User.fromString(linha));
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar o arquivo!" + e.getMessage());
        }
    }

    //Gerador de ID
    public int gerarNovoId() {
        int maiorId = 0;
        for (User u : usuarios) {
            if (u.getId() > maiorId) {
                maiorId = u.getId();
            }
        }
        return maiorId + 1;
    }
}
