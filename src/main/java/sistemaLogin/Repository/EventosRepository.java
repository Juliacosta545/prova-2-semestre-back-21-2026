package sistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaLogin.Entity.Eventos;

public interface EventosRepository extends JpaRepository<Eventos, Long>{

}