package com.example.demo.Service;

import com.example.demo.Model.ClienteModel;
import com.example.demo.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    //Listar
    public List<ClienteModel> ListarTodos() {
        return clienteRepository.findAll();
    }

    //Salvar
    public ClienteModel salvar(ClienteModel clienteModel) {
        if (clienteRepository.findByEmail(clienteModel.getEmail()).isPresent()) {
            throw new RuntimeException("Email ja cadastrado");
        }
        return clienteRepository.save(clienteModel);
    }

    //Atualizar
    public ClienteModel atualizar(Long id, ClienteModel clienteModel) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado");
        }
        clienteModel.setId(id);
        return clienteRepository.save(clienteModel);
    }

    //Deletar
    public void Excluir(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado");
        }
        clienteRepository.deleteById(id);
    }
}
