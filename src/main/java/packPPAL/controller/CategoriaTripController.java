package packPPAL.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.ui.Model;
import packPPAL.model.Categoria;
import packPPAL.service.ICategoriaService;

@Controller
@RequestMapping("/categorias")
public class CategoriaTripController {
	
	@Autowired
	private ICategoriaService serviceCategoria;
	
	@GetMapping("/index")
	public String mostrarIndex(Model model) {
		List<Categoria> lista = serviceCategoria.buscarTodos();
		model.addAttribute("categorias",lista);
		return "categorias/listaCategoria";
	}

	@PostMapping("/save")
	public String guardar(Categoria categoria, BindingResult result, RedirectAttributes attributes) {
		if(result.hasErrors()) {
			for(ObjectError error: result.getAllErrors()) {
				System.out.println(error.getDefaultMessage());
			}
			return "categorias/formCategoria";		
		}
		System.out.println("Objeto Categoria: " + categoria);
		serviceCategoria.guardar(categoria);
		attributes.addFlashAttribute("msg", "Registro Guardado");
		return "redirect:/categorias/index";
	}
	
	
	@GetMapping("detalle/{id}")
	public String mostrarDetalle(@PathVariable("id") int idTrip) {
		System.out.println("El ID trip es: " + idTrip);
		return "detalle";
	}
	
	    @GetMapping("/form")
	    public String mostrarFormulario(Model model) {
	       model.addAttribute("categoria", new Categoria());
	        return "categorias/formCategoria";
	    }
	    
	    @GetMapping("/edit/{id}")
	    public String editar(@PathVariable("id") int idCategoria,
	            Model model) {

	        Categoria categoria = serviceCategoria.buscarPorId(idCategoria);

	        model.addAttribute("categoria", categoria);

	        return "categorias/formCategoria";
	    }

	    @GetMapping("/delete/{id}")
	    public String eliminar(@PathVariable("id") int idCategoria,
	            RedirectAttributes attributes) {

	        serviceCategoria.eliminar(idCategoria);

	        attributes.addFlashAttribute("msg",
	                "Categoria eliminada correctamente");

	        return "redirect:/categorias/index";
	    }	    
	}