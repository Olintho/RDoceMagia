package br.com.orei.rdocemagia.repository.filter;

import java.math.BigDecimal;

import br.com.orei.rdocemagia.model.Categoria;

public class ProdutoFilter {
	
	// HEREIN OSJ: campos de mascara devem respeitar a formatação esperada (Saldo, Preços, Pesos, Medidas)
	private Long codigoProduto;  
	private String descricao;
	private String observacao;
	private Categoria categoria;
	private BigDecimal saldoDe = BigDecimal.ZERO;
	private BigDecimal saldoAte = BigDecimal.ZERO;
	private BigDecimal precoVendaDe = BigDecimal.ZERO;
	private BigDecimal precoVendaAte = BigDecimal.ZERO;

	public Long getCodigoProduto() {
		return codigoProduto;
	}
	public void setCodigoProduto(Long codigoProduto) {
		this.codigoProduto = codigoProduto;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public String getObservacao() {
		return observacao;
	}
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
	public Categoria getCategoria() {
		return categoria;
	}
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	public BigDecimal getSaldoDe() {
		return saldoDe;
	}
	public void setSaldoDe(BigDecimal saldoDe) {
		this.saldoDe = saldoDe;
	}
	public BigDecimal getSaldoAte() {
		return saldoAte;
	}
	public void setSaldoAte(BigDecimal saldoAte) {
		this.saldoAte = saldoAte;
	}
	public BigDecimal getPrecoVendaDe() {
		return precoVendaDe;
	}
	public void setPrecoVendaDe(BigDecimal precoVendaDe) {
		this.precoVendaDe = precoVendaDe;
	}
	public BigDecimal getPrecoVendaAte() {
		return precoVendaAte;
	}
	public void setPrecoVendaAte(BigDecimal precoVendaAte) {
		this.precoVendaAte = precoVendaAte;
	}



}
