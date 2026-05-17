package packPPAL.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import packPPAL.model.Categoria;


@Service
public class CategoriaServiceImpl implements ICategoriaService {
	
	private List<Categoria> lista = new ArrayList<>();
		
		public CategoriaServiceImpl()
		{
			
		}
			
		@Override
			public List<Categoria> buscarTodos() {
				return lista;
			}
			@Override
			public Categoria buscarPorId(Integer idCategoria) {
				for(Categoria categoria : lista)
					if(categoria.getId()==idCategoria)
				return categoria;
				
				return null;

			}
			@Override
			public void guardar(Categoria categoria) {
				lista.add(categoria);		
			}

			@Override
			public List<Categoria> buscarTodas() {
			    return lista;
			}

			@Override
			public void eliminar(int idCategoria) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void eliminar(Integer idCategoria) {
				// TODO Auto-generated method stub
				
			}
			

}