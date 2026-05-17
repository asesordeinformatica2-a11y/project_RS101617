package packPPAL.service;

import java.util.List;

import packPPAL.model.Trip;

public interface ITripService {
	List<Trip> buscarTodos();
	Trip buscarPorId(Integer idTrip);
	
	void guardar(Trip trip);
}
