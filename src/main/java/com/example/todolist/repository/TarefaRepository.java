package com.example.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.todolist.model.TarefaModel;

@Repository
public interface TarefaRepository extends JpaRepository<TarefaModel, Integer> {


}