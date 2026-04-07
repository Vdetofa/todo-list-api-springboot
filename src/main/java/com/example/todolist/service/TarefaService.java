package com.example.todolist.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.todolist.model.TarefaModel;
import com.example.todolist.repository.TarefaRepository;

@Service
public class TarefaService {
    @Autowired
    private TarefaRepository repository;

    public void salvar(TarefaModel tarefa){
        repository.save(tarefa);
    }
    
    public List<TarefaModel> listarTodas() {
        return repository.findAll(); 
    }
    public void marcarComoConcluida(int idBuscando){
        TarefaModel tarefa= repository.findById(idBuscando).orElse(null);

        if(tarefa!= null){
            tarefa.concluir();
            repository.save(tarefa);
        }
    }

}
