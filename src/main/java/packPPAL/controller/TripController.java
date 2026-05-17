package packPPAL.controller;
import packPPAL.model.Categoria;
import packPPAL.model.Trip;
import packPPAL.service.*;
import packPPAL.service.db.TripServiceJpa;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@SuppressWarnings("unused")
@Controller
@RequestMapping("/trips")
public class TripController {

    private final TripServiceJpa servicesTrip;

    @Autowired
    private ICategoriaService serviceCategorias;

    TripController(TripServiceJpa servicesTrip) {
        this.servicesTrip = servicesTrip;
    }

    @GetMapping("/index")
    private String mostrarIndex(Model model) {

        List<Trip> lista = servicesTrip.buscarTodos();
        model.addAttribute("trips", lista);

        return "trips/listTrips";
    }

	@GetMapping("/create")
    public String crear(Trip trip, Model model) {

        List<Categoria> listaCategorias = (List<Categoria>) serviceCategorias.buscarTodas();

        model.addAttribute("categorias", listaCategorias);

        return "trips/formTrip";
    }
	
	@PostMapping("/save")
	public String guardar(Trip trip, RedirectAttributes attributes) {

	    servicesTrip.guardar(trip);

	    attributes.addFlashAttribute("msg", "El trip fue guardado correctamente");

	    return "redirect:/trips/index";
	}

	
	@GetMapping("/edit/{id}")
	public String editar(@PathVariable("id") int idTrip, Model model) {

	    Trip trip = servicesTrip.buscarPorId(idTrip);

	    model.addAttribute("trip", trip);
	    model.addAttribute("categorias", serviceCategorias.buscarTodos());

	    return "trips/formTrip";
	}
	
	@GetMapping("/delete/{id}")
	public String eliminar(@PathVariable("id") int idTrip,
	        RedirectAttributes attributes) {

	    servicesTrip.eliminar(idTrip);

	    attributes.addFlashAttribute("msg",
	            "El Trip fue eliminado correctamente!");

	    return "redirect:/trips/index";
	}
}
