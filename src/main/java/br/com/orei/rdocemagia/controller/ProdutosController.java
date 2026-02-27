package br.com.orei.rdocemagia.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.orei.rdocemagia.controller.page.PageWrapper;
import br.com.orei.rdocemagia.model.Produto;
import br.com.orei.rdocemagia.repository.Categorias;
import br.com.orei.rdocemagia.repository.Produtos;
import br.com.orei.rdocemagia.repository.filter.ProdutoFilter;
import br.com.orei.rdocemagia.service.CadastroProdutoService;

@Controller
@RequestMapping("/produtos")
public class ProdutosController {

	@Autowired
	private Categorias categorias;

	@Autowired
	private CadastroProdutoService cadastroProdutoService;

	@Autowired
	private Produtos produtos;

	@RequestMapping("/novo")
	public ModelAndView novo(Produto produto) {

		ModelAndView mv =new ModelAndView("produto/CadastroProduto");
		mv.addObject("categorias", categorias.findAll());
		produto.setCodigoProduto(produtos.getMaxCodigoProduto());
		return mv;
		
	}

	@RequestMapping(value = "/novo", method = RequestMethod.POST)
	public ModelAndView cadastrar(@Valid Produto produto, BindingResult result, Model model, RedirectAttributes attributes) {
		if (result.hasErrors()) {
			return novo(produto);
		}

		cadastroProdutoService.salvar(produto);
		attributes.addFlashAttribute("mensagem", "Produto cadastrado com sucesso: " + produto.getCodigoProduto());
		return new ModelAndView("redirect:/produtos/novo");
	}
	
	@GetMapping
	public ModelAndView pesquisar(ProdutoFilter produtoFilter, BindingResult result, @PageableDefault(size = 10) Pageable pageable,
			HttpServletRequest httpServletRequest) {
		
		ModelAndView mv = new ModelAndView("produto/PesquisaProduto");
		mv.addObject("categorias", categorias.findAll());
		
		PageWrapper<Produto> paginaWrapper = new PageWrapper<>(produtos.filtrar(produtoFilter, pageable), httpServletRequest);
		mv.addObject("pagina", paginaWrapper);

		return mv;
	}

}
