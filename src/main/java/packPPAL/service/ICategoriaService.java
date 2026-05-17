package packPPAL.service;

import java.util.List;

import packPPAL.model.Categoria;

public interface ICategoriaService {

    List<Categoria> buscarTodos();

    Categoria buscarPorId(Integer idCategoria);

    void guardar(Categoria categoria);

    List<Categoria> buscarTodas();

	void eliminar(int idCategoria);

	void eliminar(Integer idCategoria);

}