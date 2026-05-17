package packPPAL.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import packPPAL.model.Usuario;

public interface IUsuariosRepository extends JpaRepository<Usuario, Integer>{
}