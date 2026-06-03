package br.com.cadastroclientes.service;

import br.com.cadastroclientes.entity.Cliente;
import br.com.cadastroclientes.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public Cliente salvar(Cliente cliente) {
        validarCliente(cliente);

        boolean emailJaCadastrado = clienteRepository
                .buscarPorEmail(cliente.getEmail())
                .filter(clienteExistente -> !clienteExistente.getId().equals(cliente.getId()))
                .isPresent();

        if (emailJaCadastrado) {
            throw new IllegalArgumentException("Já existe um cliente cadastrado com este e-mail.");
        }

        return clienteRepository.salvar(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.listarTodos();
    }

    public void remover(Long id) {
        clienteRepository.remover(id);
    }

    private void validarCliente(Cliente cliente) {
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }

        if (cliente.getEmail() == null || cliente.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail é obrigatório.");
        }

        if (!cliente.getEmail().contains("@")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }

        if (cliente.getTelefone() == null || cliente.getTelefone().trim().isEmpty()) {
            throw new IllegalArgumentException("O telefone é obrigatório.");
        }
    }
}
