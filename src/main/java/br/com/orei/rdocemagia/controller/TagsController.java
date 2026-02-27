package br.com.orei.rdocemagia.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.orei.rdocemagia.controller.page.PageWrapper;
import br.com.orei.rdocemagia.model.Tag;
import br.com.orei.rdocemagia.repository.Tags;
import br.com.orei.rdocemagia.repository.filter.TagFilter;
import br.com.orei.rdocemagia.service.CadastroTagService;
import br.com.orei.rdocemagia.service.exception.ImpossivelExcluirEntidadeException;
import br.com.orei.rdocemagia.service.exception.TagJaCadastradaException;

@Controller
@RequestMapping("/tags")
public class TagsController {

	@Autowired
	private Tags tags;

	@Autowired
	private CadastroTagService cadastroTagService;

	@RequestMapping("/nova")
	public ModelAndView nova(Tag tag) {
		ModelAndView mv = new ModelAndView("tag/CadastroTag");

		return mv;
	}

	@RequestMapping(value = "/nova", method = RequestMethod.POST)
	public ModelAndView cadastrar(@Valid Tag tag, BindingResult result, RedirectAttributes attributes) {

		if (result.hasErrors()) {
			return nova(tag);
		}

		try {
			cadastroTagService.salvar(tag);
		} catch (TagJaCadastradaException e) {
			result.rejectValue("descricao", e.getMessage(), e.getMessage());
			return nova(tag);
		}

		attributes.addFlashAttribute("mensagem", "Tag cadastrada com sucesso");
		return new ModelAndView("redirect:/tags/nova");
	}

	@GetMapping
	public ModelAndView pesquisar(TagFilter tagFilter, BindingResult result, @PageableDefault(size = 3) Pageable pageable,
			HttpServletRequest httpServletRequest) {

		ModelAndView mv = new ModelAndView("tag/PesquisaTag");
		PageWrapper<Tag> paginaWrapper = new PageWrapper<>(tags.filtrar(tagFilter, pageable), httpServletRequest);
		mv.addObject("pagina", paginaWrapper);

		return mv;
	}
	
	@DeleteMapping("/{id}")
	public @ResponseBody ResponseEntity<?> excluir(@PathVariable("id") Tag tag) {
		
		System.out.println(">>>" + tag.getId());
		try {
			cadastroTagService.excluir(tag.getId());
		} catch (ImpossivelExcluirEntidadeException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
		return ResponseEntity.ok().build();
	}
	

}
