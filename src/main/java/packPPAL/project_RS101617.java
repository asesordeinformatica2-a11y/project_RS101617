package packPPAL;

import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Date;
import java.util.LinkedList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import packPPAL.model.Categoria;
import packPPAL.model.Perfil;
import packPPAL.model.Trip;
import packPPAL.model.Usuario;
import packPPAL.repository.ICategoriasRepository;
import packPPAL.repository.IPerfilesRepository;
import packPPAL.repository.ITripsRepository;
import packPPAL.repository.IUsuariosRepository;

@SpringBootApplication
public class project_RS101617 implements CommandLineRunner {

	
	@Autowired
	private ICategoriasRepository repoCategoria;
	
	@Autowired
	private ITripsRepository repoTrip;
	
	@Autowired
	private IPerfilesRepository repoPerfil;
	

	@Autowired
	private IUsuariosRepository repoUsuario;
	
	
	public static void main(String[] args) {
		SpringApplication.run(project_RS101617.class, args);
	}
	
	
	public void run(String... args) throws Exception {
		
//METODOS
		testConnection();
//		guardar();
//		buscarPorId();
//		modificar();
//		eliminarTodo();
	
		
		//METODOS CON JPARepository
		//borrarEnBatch();
		//BuscarTodosOrdenados();
		//BuscarTodoEnPaginacion();
		//guardarTrip();
		//crearPrefiles();
		//crearUsuarioConDosPerfiles();
		//getUsuario();
		//buscarTripPorEstatus();
		//buscarTripEntreCosto();
}
	
	
	public static void testConnection() {		
		String url = "jdbc:mysql://localhost:3306/pgr3?useSSL=false&serverTimezone=UTC";
		String user = "root";
		String password = "Alemana01..";

		try {
			
			Connection cn = DriverManager.getConnection(url, user, password);

			if(cn != null) {
				System.out.println("=================================");
				System.out.println(" CONECTADO A LA BD EXITOSAMENTE ");
				System.out.println("=================================");
			}

			cn.close();

		} catch (Exception e) {

			System.out.println("=================================");
			System.out.println(" ERROR DE CONEXION A LA BD ");
			System.out.println("=================================");

			e.printStackTrace();
		}
	}
	
	// ******************************** METODOS PARA MODELO CATEGORIA *****************************
	
	
	@SuppressWarnings("unused")
	private void guardar() {

        Categoria categoria = new Categoria();

        categoria.setNombre("Trips en la playa");
        categoria.setDescripcion("Todo tipo de paseos en la playa");

        repoCategoria.save(categoria);

        System.out.println("Categoria guardada correctamente");

    }

	@SuppressWarnings("unused")
	private void buscarPorId() {

		Optional<Categoria> optional = repoCategoria.findById(1);

		if(optional.isPresent()) {

			System.out.println("Categoria encontrada:");
			System.out.println("ID: " + optional.get().getId());
			System.out.println("Nombre: " + optional.get().getNombre());
			System.out.println("Descripcion: " + optional.get().getDescripcion());

		}else {

			System.out.println("Categoria no encontrada");

		}
	}
	
	@SuppressWarnings("unused")
	private void modificar() {

		Optional<Categoria> optional = repoCategoria.findById(1);

		if(optional.isPresent()) {

			Categoria catTemp = optional.get();

			catTemp.setNombre("Caminatas en el Volcan");
			catTemp.setDescripcion("Exigentes caminatas para aventureros");

			repoCategoria.save(catTemp);

			System.out.println("Categoria actualizada:");
			System.out.println(catTemp);

		}else {

			System.out.println("Categoria no encontrada");

		}

	}

	@SuppressWarnings("unused")
	private void eliminarTodo() {
		repoCategoria.deleteAll();
			System.out.println("Se han eliminado todas las entidades");
	}
	
	@SuppressWarnings("unused")
	private void encontrarPorIds() {

	    List<Integer> ids = new LinkedList<Integer>();

	    ids.add(1);
	    ids.add(3);
	    ids.add(6);

	    Iterable<Categoria> categoria = repoCategoria.findAllById(ids);

	    for (Categoria cat : categoria)
	        System.out.println(cat.getNombre() + " " + cat.getDescripcion());
	}

	@SuppressWarnings("unused")
	private void buscarTodos() {

	    Iterable<Categoria> categoria = repoCategoria.findAll();

	    for (Categoria cat : categoria)
	        System.out.println(cat.getNombre() + " " + cat.getDescripcion());
	}

	@SuppressWarnings("unused")
	private void existeId() {

	    boolean existe = repoCategoria.existsById(4);

	    System.out.println("La categoria existe: " + existe);
	}

	
	private List<Categoria> getCategoria() {

	    List<Categoria> lista = new LinkedList<Categoria>();

	    Categoria cat1 = new Categoria();
	    cat1.setNombre("Trips en la playa");
	    cat1.setDescripcion("Paseos en la playa...");

	    Categoria cat2 = new Categoria();
	    cat2.setNombre("Trips en la Ciudad");
	    cat2.setDescripcion("Paseos en la Ciudad...");

	    lista.add(cat1);
	    lista.add(cat2);

	    return lista;
	}

	@SuppressWarnings("unused")
	private void guardarTodas() {

	    List<Categoria> lista = getCategoria();

	    repoCategoria.saveAll(lista);
	}

	@SuppressWarnings("unused")
	private void buscarTodosJpa() {

	    List<Categoria> lista = repoCategoria.findAll();

	    for (Categoria cat : lista)
	        System.out.println(cat.getId() + " " + cat.getNombre());
	}

	@SuppressWarnings("unused")
	private void borrarEnBatch() {

	    repoCategoria.deleteAllInBatch();
	}

	@SuppressWarnings("unused")
	private void buscarTodosOrdenados() {

	    List<Categoria> lista = repoCategoria.findAll(Sort.by("nombre"));

	    for (Categoria cat : lista)
	        System.out.println(cat.getId() + " " + cat.getNombre());
	}

	@SuppressWarnings("unused")
	private void buscarTodoEnPaginacion() {

	    Page<Categoria> page = repoCategoria.findAll(PageRequest.of(0, 5));

	    System.out.println("Total Categorias: " + page.getTotalElements());
	    System.out.println("Total paginas: " + page.getTotalPages());

	    for (Categoria cat : page)
	        System.out.println(cat.getId() + " " + cat.getNombre());
	}
	
	
	@SuppressWarnings("unused")
	private void guardarTrip() {
	    Trip trip = new Trip();
	    trip.setNombre("Caminatas en la playa");
	    trip.setDescripcion("Bonitas caminatas en la playa San Marcelino");
	    trip.setFecha(new Date());
	    trip.setCosto(15.0);
	    trip.setEstatus("Aprobada");
	    trip.setDestacado(0);
	    trip.setImagen("trip1.png");
	    trip.setDescripcion("Esta es una descripcion larga!!!");
	    trip.setDetalles("Detalles del trip");
	    
	    Categoria categoria = new Categoria();
	    categoria.setId(1);
	    trip.setCategoria(categoria);

	    repoTrip.save(trip);
	}
	
	
	private List<Perfil> getListaPerfiles() {

	    List<Perfil> lista = new LinkedList<Perfil>();
	    Perfil perfil1 = new Perfil();
	    perfil1.setNombre("SuperAdministrador");

	    Perfil perfil2 = new Perfil();
	    perfil2.setNombre("Admin");

	    Perfil perfil3 = new Perfil();
	    perfil3.setNombre("visitante");

	    lista.add(perfil1);
	    lista.add(perfil2);
	    lista.add(perfil3);

	    return lista;
	}
	
	
	@SuppressWarnings("unused")
	private void crearPrefiles() {

	    repoPerfil.saveAll(getListaPerfiles());

	}
	
	
	@SuppressWarnings("unused")
	private void crearUsuarioConDosPerfiles() {

	    Usuario usuario = new Usuario();
	    usuario.setNombre("Cesar Sanchez");
	    usuario.setEmail("correo@correo.com");
	    usuario.setUsername("csanchez");
	    usuario.setPassword("123");
	    usuario.setEstatus("Activo");

	    Perfil perfil1 = new Perfil();
	    perfil1.setId(1);

	    Perfil perfil2 = new Perfil();
	    perfil2.setId(2);

	    usuario.agregarPerfil(perfil1);
	    usuario.agregarPerfil(perfil2);

	    repoUsuario.save(usuario);
	}
	
	@SuppressWarnings("unused")
	private void getUsuario() {
	    Optional<Usuario> usuario = repoUsuario.findById(1);
	    if (usuario.isPresent()) {
	        Usuario usu = usuario.get();
	        System.out.println("Usuario: " + usu.getNombre());
	        System.out.println("Perfiles del Usuario:");
	        for (Perfil p : usu.getPerfiles()) {
	            System.out.println(p.getNombre());
	        }
	    } else {
	        System.out.println("Usuario sin perfiles");
	    }
	}
	
	
	@SuppressWarnings("unused")
	private void buscarTripPorEstatus() {
	    List<Trip> lista = repoTrip.findByEstatus("Aprobada");
	    for (Trip t : lista) {
	        System.out.println(t.getId() + ": " + t.getNombre() + " Estatus: " + t.getEstatus());
	    }
	}
	
	
	@SuppressWarnings("unused")
	private void buscarTripEntreCosto() {
	    List<Trip> lista = repoTrip.findByCostoBetween(10, 20);
	    
	    for (Trip t : lista) {
	        System.out.println(t.getId() + ": " + t.getNombre() + " Estatus: " + t.getEstatus() + " Costo: " + t.getCosto());
	    }
	}
	
}