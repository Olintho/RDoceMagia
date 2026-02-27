package br.com.orei.rdocemagia.repository.helper.produto;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import br.com.orei.rdocemagia.model.Produto;
import br.com.orei.rdocemagia.repository.filter.ProdutoFilter;
import br.com.orei.rdocemagia.repository.paginacao.PaginacaoUtil;

public class ProdutosImpl implements ProdutosQueries {

	@PersistenceContext
	private EntityManager manager;

	@Autowired
	private PaginacaoUtil paginacaoUtil;

	@Override
	public Long getMaxCodigoProduto() {

		String jpql = "Select max(codigoProduto) from Produto";
		Long maxCodigoProduto = manager.createQuery(jpql, Long.class).getSingleResult();
		if (maxCodigoProduto != null) {
			return ++maxCodigoProduto;
		} else {
			return 200000L;
		}

	}

	@SuppressWarnings("unchecked")
	@Transactional(readOnly = true)
	@Override
	public Page<Produto> filtrar(ProdutoFilter filtro, Pageable pageable) {

		// V2 OSJ: Resolver este comando depreciado
		@SuppressWarnings("deprecation")
		Criteria criteria = manager.unwrap(Session.class).createCriteria(Produto.class);

		paginacaoUtil.preparar(criteria, pageable);
		adicionarFiltro(filtro, criteria);

		return new PageImpl<>(criteria.list(), pageable, total(filtro));
	}

	@SuppressWarnings("deprecation")
	private Long total(ProdutoFilter filtro) {
		Criteria criteria = manager.unwrap(Session.class).createCriteria(Produto.class);
		adicionarFiltro(filtro, criteria);
		criteria.setProjection(Projections.rowCount());
		return (Long) criteria.uniqueResult();
	}

	private void adicionarFiltro(ProdutoFilter filtro, Criteria criteria) {
		if (filtro != null) {

			/** DESCRIÇÃO **/
			if (!StringUtils.isEmpty(filtro.getDescricao())) {
				criteria.add(Restrictions.ilike("descricao", filtro.getDescricao(), MatchMode.ANYWHERE));
			}

			/** CÓDIGO DO PRODUTO **/
			/**
			 * V2 Verificar se CriteriaQuery resolve este filtro, onde o CODIGO deve ser
			 * usado com LIKE em qualquer lugar Ex. WHERE cod_prod LIKE '%001%'
			 **/
			if (!StringUtils.isEmpty(filtro.getCodigoProduto())) {
				criteria.add(Restrictions.eq("codigoProduto", filtro.getCodigoProduto()));
			}

			/** OBSERVAÇÃO **/
			if (!StringUtils.isEmpty(filtro.getObservacao())) {
				criteria.add(Restrictions.ilike("observacao", filtro.getObservacao(), MatchMode.ANYWHERE));
			}

			/** CATEGORIA **/
			if (isCategoriaPresente(filtro)) {
				criteria.add(Restrictions.eq("categoria", filtro.getCategoria()));

			}
			/** SALDO **/
			if (filtro.getSaldoDe() != null) {
				criteria.add(Restrictions.ge("saldo", filtro.getSaldoDe()));
			}

			if (filtro.getSaldoAte() != null) {
				criteria.add(Restrictions.le("saldo", filtro.getSaldoAte()));
			}

			/** PREÇO DE VENDA **/
			if (filtro.getPrecoVendaDe() != null) {
				criteria.add(Restrictions.ge("precoVenda", filtro.getPrecoVendaDe()));
			}

			if (filtro.getPrecoVendaAte() != null) {
				criteria.add(Restrictions.le("precoVenda", filtro.getPrecoVendaAte()));
			}

		}

	}

	private boolean isCategoriaPresente(ProdutoFilter filtro) {
		return filtro.getCategoria() != null && filtro.getCategoria().getId() != null;
	}

}
