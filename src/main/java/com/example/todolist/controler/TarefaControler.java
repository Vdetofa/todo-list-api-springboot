package com.example.todolist.controler;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todolist.model.TarefaModel;
import com.example.todolist.service.TarefaService;

@RestController
@RequestMapping("/tarefas")
public class TarefaControler {
    @Autowired
    private TarefaService service;
    
    @PostMapping
    public void adicionar(@RequestBody TarefaModel tarefa){
        service.salvar(tarefa);
    }    

    @GetMapping
    public List<TarefaModel> listar(){
        return service.listarTodas();
    }

    @PatchMapping("/{id}/concluir")
    public void concluir(@PathVariable int id){
        service.marcarComoConcluida(id);
    }
}
