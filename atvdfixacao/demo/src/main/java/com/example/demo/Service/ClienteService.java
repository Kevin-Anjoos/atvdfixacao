package com.example.demo.Service;

import com.example.demo.Model.ClienteModel;
import com.example.demo.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;
    //Listar
    public List<ClienteModel> ListarTodos(){
        return ClienteRepository.findAll();
    }
    //Salvar
    public ClienteModel salvar(ClienteModel cliente){
        if (ClienteRepository.findByEmail(cliente.getEmail())).isPresent()){
            throw new RuntimeException("Email ja cadastrado");
        }
        return ClienteRepository.save(cliente);
    }
    //Atualizar
    public ClienteModel atualizar(Long id, ClienteModel cliente){
        if (!ClienteRepository.existsById(id)){
            throw new RuntimeException("Cliente não encontrado");
        }
        return ClienteRepository.deleteById(id);
    }

}

