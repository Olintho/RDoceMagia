package br.com.orei.rdocemagia.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.orei.rdocemagia.controller.page.PageWrapper;
import br.com.orei.rdocemagia.model.Categoria;
import br.com.orei.rdocemagia.repository.Categorias;
import br.com.orei.rdocemagia.repository.filter.CategoriaFilter;
import br.com.orei.rdocemagia.service.CadastroCategoriaService;
import br.com.orei.rdocemagia.service.exception.CategoriaJaCadastradaException;

@Controller
@RequestMapping("/categorias")
public class CategoriasController {
	

	@Autowired
	private Categorias categorias;
	
	@Autowired
	private CadastroCategoriaService cadastroCategoriaService;

	@RequestMapping("/novo")
	public ModelAndView novo(Categoria categoria) {
		return new ModelAndView("categoria/CadastroCategoria");
	}
	

	@RequestMapping(value = "/novo", method = RequestMethod.POST)
	public ModelAndView cadastrar(@Valid Categoria categoria, BindingResult result, RedirectAttributes attributes) {

		if (result.hasErrors()) {
			return novo(categoria);
		}

		try {
			cadastroCategoriaService.salvar(categoria);
		} catch (CategoriaJaCadastradaException e) {
			result.rejectValue("descricao", e.getMessage(), e.getMessage());
			return novo(categoria);
		}

		attributes.addFlashAttribute("mensagem", "Categoria cadastrada com sucesso");
		return new ModelAndView("redirect:/categorias/novo");
	}
	
	@RequestMapping(method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE}) 
	public @ResponseBody ResponseEntity<?> salvar(@RequestBody @Valid Categoria categoria, BindingResult result) {
		
		if (result.hasErrors()) {
			return ResponseEntity.badRequest().body(result.getFieldError("descricao").getDefaultMessage());
		}
		
		cadastroCategoriaService.salvar(categoria);
		
		return ResponseEntity.ok(categoria);
	}

	@RequestMapping
	public ModelAndView pesquisar(CategoriaFilter categoriaFilter, BindingResult result,
			@PageableDefault(size = 10) Pageable pageable, HttpServletRequest httpServletRequest) {
		
		ModelAndView mv = new ModelAndView("categoria/PesquisaCategoria");
		PageWrapper<Categoria> paginaWrapper = new PageWrapper<>(categorias.filtrar(categoriaFilter, pageable),	httpServletRequest);
		mv.addObject("pagina", paginaWrapper);
		return mv;
		
	}
}
