package packPPAL.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;
import org.springframework.stereotype.Service;

import packPPAL.model.Trip;

@Service
public class TripServiceImpl implements ITripService{
	
	List<Trip> lista = null;
	
	public TripServiceImpl() {
		  SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yyy");
		    lista = new LinkedList<Trip>();
		    try {

		        Trip trip1 = new Trip();
		        trip1.setId(1);
		        trip1.setNombre("Rapel en Volcatenando");
		        trip1.setDescripcion("Hacer rapel en los circuitos de Volcatenango");
		        trip1.setFecha(sdf.parse("10-05-2022"));
		        trip1.setCosto(5.0);
		        trip1.setDestacado(1);
		        trip1.setCalificacion(8);
		       
		        trip1.setImagen("trip1.png");

		        Trip trip2 = new Trip();
		        trip2.setId(2);
		        trip2.setNombre("Deslizadero en El picnic");
		        trip2.setDescripcion("Deslizarte en un divertido tobogan sobre la colina");
		        trip2.setFecha(sdf.parse("10-05-2022"));
		        trip2.setCosto(5.0);
		        trip2.setDestacado(1);
		        trip2.setCalificacion(8);
		       
		        trip2.setImagen("trip2.png");

		        Trip trip3 = new Trip();
		        trip3.setId(3);
		        trip3.setNombre("Comida y Flores");
		        trip3.setDescripcion("Disfrutar de un amplio jardin el cual podras comprar");
		        trip3.setFecha(sdf.parse("10-05-2022"));
		        trip3.setCosto(1.0);
		        trip3.setDestacado(2);
		        trip3.setCalificacion(6);
		      
		        trip3.setImagen("trip3.png");

		        Trip trip4 = new Trip();
		        trip4.setId(4);
		        trip4.setNombre("Surf");
		        trip4.setDescripcion("Aprender a Surfear en nuestras maravillosas playas");
		        trip4.setFecha(sdf.parse("01-01-2023"));
		        trip4.setCosto(34.99);
		        trip4.setDestacado(2);
		        trip4.setCalificacion(5);
		       
		        trip4.setImagen("trip4.png");
		        
		        Trip trip5 = new Trip();
		        trip5.setId(5);
		        trip5.setNombre("Caminatas");
		        trip5.setDescripcion("Disfruta hacer senderismo por las montañas chalatecas");
		        trip5.setFecha(sdf.parse("01-02-2023"));
		        trip5.setCosto(1.0);
		        trip5.setDestacado(1);
		        trip5.setCalificacion(9);
		      
		        trip5.setImagen("trip5.png");
		        
		        Trip trip6 = new Trip();
		        trip6.setId(6);
		        trip6.setNombre("Visitas al centro histórico");
		        trip6.setDescripcion("Conoce el centro de la capital de los inicios de El Salvador");
		        trip6.setFecha(sdf.parse("01-06-2023"));
		        trip6.setCosto(14.99);
		        trip6.setDestacado(2);
		        trip6.setCalificacion(4);
		        
		        trip6.setImagen("trip6.png");
		                
		        Trip trip7 = new Trip();
		        trip7.setId(7);
		        trip7.setNombre("Pueblos vivos");
		        trip7.setDescripcion("Disfruta hacer turismo en nuestra ruta de las flores");
		        trip7.setFecha(sdf.parse("01-12-2023"));
		        trip7.setCosto(1.0);
		        trip7.setDestacado(1);
		        trip7.setCalificacion(9);
		        
		        trip7.setImagen("trip7.png");

		        lista.add(trip1);
		        lista.add(trip2);
		        lista.add(trip3);
		        lista.add(trip4);
		        lista.add(trip5);
		        lista.add(trip6);
		        lista.add(trip7);

		    } catch (ParseException e) {
		        System.out.println(e.getMessage());
		    }
		    
	}
	
	@Override
	public List<Trip> buscarTodos(){
		return lista;
	}

	public Trip buscarPorId(Integer idTrip) {
		for(Trip trip: lista)
			if(trip.getId()==idTrip)
				return trip;
		return null;
	}

	@Override
	public void guardar(Trip trip) {
		lista.add(trip);
		
	}
}
