package packPPAL.repository;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.repository.CrudRepository;
import packPPAL.model.Categoria;

public interface ICategoriasRepository extends JpaRepository<Categoria, Integer> {
	void deleteAllInBatch();
}