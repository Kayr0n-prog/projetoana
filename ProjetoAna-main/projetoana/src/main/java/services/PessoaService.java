package services;

import entities.pessoa;
import java.util.List;
import java.util.ArrayList;

public class PessoaService {
    
    private List<pessoa> pessoas;
    
    public PessoaService() {
        this.pessoas = new ArrayList<>();
    }
    
    public void salvar(pessoa pessoa) {
        if (pessoa.getId() == null) {
            pessoa.setId((long) (pessoas.size() + 1));
            pessoas.add(pessoa);
        } else {
            for (int i = 0; i < pessoas.size(); i++) {
                if (pessoas.get(i).getId().equals(pessoa.getId())) {
                    pessoas.set(i, pessoa);
                    break;
                }
            }
        }
    }
    
    public void excluir(Long id) {
        pessoas.removeIf(p -> p.getId().equals(id));
    }
    
    public pessoa buscarPorId(Long id) {
        return pessoas.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public List<pessoa> listarTodos() {
        return new ArrayList<>(pessoas);
    }
    
    public List<pessoa> listarAtivos() {
        return pessoas.stream()
                .filter(pessoa::isAtivo)
                .toList();
    }
    
    public pessoa buscarPorCpf(String cpf) {
        return pessoas.stream()
                .filter(p -> p.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);
    }
    
    public List<pessoa> buscarPorNome(String nome) {
        return pessoas.stream()
                .filter(p -> p.getNome().equals(nome))
                .toList();
    }
} 