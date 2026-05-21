package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.Tarefas;

public interface TarefasRepository extends JpaRepository<Tarefas, Long>{

}