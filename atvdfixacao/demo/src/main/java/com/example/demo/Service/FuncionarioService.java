package com.example.demo.Service;

import com.example.demo.Model.FuncionarioModel;
import com.example.demo.Repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {
    @Autowired
    private FuncionarioRepository funcionarioRepository;
   //Listar
    public List<FuncionarioModel> ListarTodos(){
        return funcionarioRepository.findAll();
    }

    //Salvar
    public FuncionarioModel salvar(FuncionarioModel funcionarioModel) {
        if (funcionarioRepository.findByEmail(funcionarioModel.getEmail()).isPresent()){
            throw new RuntimeException("Email ja cadastrado");
        }
        return funcionarioRepository.save(funcionarioModel);
    }
   //Atualizar
    public FuncionarioModel atualizar(Long id, FuncionarioModel funcionarioModel){
        if (!funcionarioRepository.existsById(id)){
            throw new RuntimeException("Funcionario não encontrado");
        }
        funcionarioModel.setId(id);
        return funcionarioRepository.save(funcionarioModel);
    }
    //Deletar
    public void Excluir(Long id){
        if (!funcionarioRepository.existsById(id)){
            throw new RuntimeException("Funcionario não encontrado");
        }
        funcionarioRepository.deleteById(id);
    }
}
