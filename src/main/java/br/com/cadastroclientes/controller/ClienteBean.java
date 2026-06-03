package br.com.cadastroclientes.controller;

import br.com.cadastroclientes.entity.Cliente;
import br.com.cadastroclientes.service.ClienteService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("clienteBean")
@ViewScoped
public class ClienteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ClienteService clienteService;

    private Cliente cliente;
    private List<Cliente> clientes;

    @PostConstruct
    public void iniciar() {
        cliente = new Cliente();
        carregarClientes();
    }

    public void salvar() {
        try {
            clienteService.salvar(cliente);
            cliente = new Cliente();
            carregarClientes();
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Cliente cadastrado com sucesso.");
        } catch (IllegalArgumentException exception) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", exception.getMessage());
        } catch (RuntimeException exception) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Não foi possível salvar o cliente.");
        }
    }

    public void remover(Long id) {
        try {
            clienteService.remover(id);
            carregarClientes();
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Cliente removido com sucesso.");
        } catch (RuntimeException exception) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Não foi possível remover o cliente.");
        }
    }

    public void limpar() {
        cliente = new Cliente();
    }

    private void carregarClientes() {
        try {
            clientes = clienteService.listarTodos();
        } catch (RuntimeException exception) {
            clientes = new ArrayList<>();
        }
    }

    private void adicionarMensagem(FacesMessage.Severity severity, String resumo, String detalhe) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, resumo, detalhe));
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }
}
