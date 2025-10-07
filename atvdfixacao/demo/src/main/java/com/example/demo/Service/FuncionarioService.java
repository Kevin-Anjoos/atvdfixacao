package com.example.demo.Service;

import com.example.demo.Model.FuncionarioModel;
import com.example.demo.Repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class FuncionarioService {
    @Autowired
    private FuncionarioRepository funcionarioRepository;
   //Salvar
    public List<FuncionarioModel> ListarTodos(){
        return funcionarioRepository.findAll();
    }
    //Salvar
    public FuncionarioModel salvar(FuncionarioModel funcionario){
        if (funcionarioRepository.findByEmail(funcionario.getEmail())).isPresent()){
            throw new RuntimeException("Email ja cadastrado");
        }
        return funcionarioRepository.save(funcionario);
    }
   //Atualizar
    public FuncionarioModel atualizar(Long id, FuncionarioModel funcionario){
        if (!funcionarioRepository.existsById(id)){
            throw new RuntimeException("Funcionario nao encontrado");
        }
    return funcionarioRepository.deleteById(id);
    }

}
