package br.com.orei.rdocemagia.model;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.springframework.util.StringUtils;

@Entity
@Table(name = "produto")
public class Produto implements Serializable {

	// HEREIN OSJ: campos de mascara devem respeitar a formatação esperada (Saldo, Preços, Pesos, Medidas)
	// Em cadastros e pesquisas 
	private static final long serialVersionUID = 1L;

	private Long id;
		
	// V2 Definir se ese código deve ser único
	private Long codigoProduto; // Código EAN 
	
	private String codigoProdutoInterno; // Código interno da empresa, geralmente interleave 2 de 5
	
	private String codigoFornecedor; // Código do fabricante, muito útil como referência
	
	
	private String descricao;
	private String descricaoCompleta;
	private String observacao;

	// TODO Tags -> Definir qual o caracter separador durante o cadastro
	private Tag tag;

	private Categoria categoria;
	
	/* DOC-OSJ Os campos referente a quantidade (amount), peso (weight), preço (decimal), medida (measure) 
	 * estao relacionados com  a variacoes de RDoceMagia.MaskMoney 
	 */
	
	private String unidadeMedida;
	private BigDecimal saldo = BigDecimal.ZERO;
	private BigDecimal custoProduto = BigDecimal.ZERO;
	private BigDecimal markup = BigDecimal.ZERO;
	private BigDecimal precoVenda = BigDecimal.ZERO;
	private BigDecimal pesoBruto;
	private BigDecimal pesoLiquido;
	private BigDecimal altura;
	private BigDecimal largura;
	private BigDecimal profundidade;
	private String foto;
	private String contentType;

	/** Getters and Setters **/

	/**
	 * @return the id
	 */
	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}


	/**
	 * @return the codigoProduto
	 */
	@Column(name = "cod_prod")
	public Long getCodigoProduto() {
		return codigoProduto;
	}

	public void setCodigoProduto(Long codigoProduto) {
		this.codigoProduto = codigoProduto;
	}

	
	/**
	 * @return the codigoProdutoInterno
	 */
	@Column(name = "cod_prod_interno")
	@Size(max = 18, message = "Código inválido")
	public String getCodigoProdutoInterno() {
		return codigoProdutoInterno;
	}

	/**
	 * @param codigoProdutoInterno the codigoProdutoInterno to set
	 */
	public void setCodigoProdutoInterno(String codigoProdutoInterno) {
		this.codigoProdutoInterno = codigoProdutoInterno;
	}

	/**
	 * @return the codigoFornecedor
	 */
	@Column(name = "cod_prod_fornec")
	@Size(max = 18, message = "Código muito grande")
	public String getCodigoFornecedor() {
		return codigoFornecedor;
	}

	/**
	 * @param codigoFornecedor the codigoFornecedor to set
	 */
	public void setCodigoFornecedor(String codigoFornecedor) {
		this.codigoFornecedor = codigoFornecedor;
	}

	/**
	 * @return the descricao
	 */
	@NotBlank(message = "Descrição deve ser preenchida")
	@Size(min = 4, max = 128, message = "Descrição inválida, deve conter entre 4 e 128 caracteres")
	@Column(name = "descricao")
	public String getDescricao() {
		return descricao;
	}

	/**
	 * @param descricao the descricao to set
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * @return the descricaoCompleta
	 */
	@Size(max = 1024)
	@Column(name = "descricao_completa")
	@Size(max = 1024, message = "Descrição inválida (muito comprida)")
	public String getDescricaoCompleta() {
		return descricaoCompleta;
	}

	/**
	 * @param descricaoCompleta the descricaoCompleta to set
	 */
	public void setDescricaoCompleta(String descricaoCompleta) {
		this.descricaoCompleta = descricaoCompleta;
	}

	/**
	 * @return the observacao
	 */
	@Size(max = 1024)
	@Column(name = "observacao")
	@Size(max = 1024, message = "Observação inválida (muito comprida)")
	public String getObservacao() {
		return observacao;
	}

	/**
	 * @param observacao the observacao to set
	 */
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	@Transient
	//@JoinColumn(name = "codprod_codtag")
	public Tag getTag() {
		return tag;
	}

	public void setTag(Tag tag) {
		this.tag = tag;
	}

	@ManyToOne
	@JoinColumn(name = "id_categoria")
	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	/**
	 * @return the unidadeMedida
	 */
	@Column(name = "unidade_medida")
	@Size(max = 5, message = "Unidade de medida inválida (máximo 5 caracters, ex.: UN, PC, KG)")
	@NotBlank(message = "Unidade de Medida não pode estar em branco (ex.: UN, PC, KG)")
	public String getUnidadeMedida() {
		return unidadeMedida;
		
		// TODO OSJ: Ajustar tamanho na view,  3 colunas no máximo
	}

	/**
	 * @param unidadeMedida the unidadeMedida to set
	 */
	public void setUnidadeMedida(String unidadeMedida) {
		this.unidadeMedida = unidadeMedida;
	}

	/**
	 * @return the saldo
	 */
	@Column(name = "saldo")
	@DecimalMax(value = "999999999", message = "Saldo em estoque inválido")
	public BigDecimal getSaldo() {
		return saldo;
		
		// TODO OSJ: Formatar para 3 casas decimais na view (html)
	}

	/**
	 * @param saldo the saldo to set
	 */
	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

	/**
	 * @return the custoProduto
	 */
	@Column(name = "custo_produto")
	@DecimalMax(value = "9999999", message = "Custo do produto inválido")
	public BigDecimal getCustoProduto() {
		return custoProduto;
	}

	/**
	 * @param custoProduto the custoProduto to set
	 */
	public void setCustoProduto(BigDecimal custoProduto) {
		this.custoProduto = custoProduto;
	}

	/**
	 * @return the markup
	 */
	@Column(name = "markup")
	@DecimalMax(value = "9999", message = "Markup inválido")
	public BigDecimal getMarkup() {
		return markup;
	}

	/**
	 * @param markup the markup to set
	 */
	public void setMarkup(BigDecimal markup) {
		this.markup = markup;
	}

	/**
	 * @return the precoVenda
	 */
	@Column(name = "preco_venda")
	@DecimalMax(value = "9999999", message = "Preço de venda inválido")
	public BigDecimal getPrecoVenda() {
		return precoVenda;
	}

	/**
	 * @param precoVenda the precoVenda to set
	 */
	public void setPrecoVenda(BigDecimal precoVenda) {
		this.precoVenda = precoVenda;
	}

	/**
	 * @return the pesoBruto
	 */
	@Column(name = "peso_bruto")
	@DecimalMax(value = "9999999", message = "Peso Bruto inválido")
	public BigDecimal getPesoBruto() {
		return pesoBruto;
	}

	/**
	 * @param pesoBruto the pesoBruto to set
	 */
	public void setPesoBruto(BigDecimal pesoBruto) {
		this.pesoBruto = pesoBruto;
	}

	/**
	 * @return the pesoLiquido
	 */
	@Column(name = "peso_liquido")
	@DecimalMax(value = "9999999", message = "Peso líquido inválido")
	public BigDecimal getPesoLiquido() {
		return pesoLiquido;
	}

	/**
	 * @param pesoLiquido the pesoLiquido to set
	 */
	public void setPesoLiquido(BigDecimal pesoLiquido) {
		this.pesoLiquido = pesoLiquido;
	}

	/**
	 * @return the altura
	 */
	@Column(name = "altura")
	@DecimalMin(value = "0", message = "Medida inválida (altura)")
	@DecimalMax(value = "9999999", message = "Medida inválida (altura)")
	public BigDecimal getAltura() {
		return altura;
	}

	/**
	 * @param altura the altura to set
	 */
	public void setAltura(BigDecimal altura) {
		this.altura = altura;
	}

	/**
	 * @return the largura
	 */
	@Column(name = "largura")
	@DecimalMin(value = "0", message = "Medida inválida (largura)")
	@DecimalMax(value = "9999999", message = "Medida inválida (largura)")
	public BigDecimal getLargura() {
		return largura;
	}

	/**
	 * @param largura the largura to set
	 */
	public void setLargura(BigDecimal largura) {
		this.largura = largura;
	}

	/**
	 * @return the profundidade
	 */
	@Column(name = "profundidade")
	@DecimalMin(value = "0", message = "Medida inválida (profundidade)")
	@DecimalMax(value = "9999999", message = "Medida inválida (profundidade)")
	public BigDecimal getProfundidade() {
		return profundidade;
	}

	/**
	 * @param profundidade the profundidade to set
	 */
	public void setProfundidade(BigDecimal profundidade) {
		this.profundidade = profundidade;
	}
	
	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	@Column(name = "content_type")
	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}

	@Transient
	public String getFotoOuMock() {
		return !StringUtils.isEmpty(foto) ? foto : "foto-mock.png";
	}
	
	/** Fim Getters and Setters **/
	
	
	@PrePersist @PreUpdate
	private void prePersisteUpdate() {
		unidadeMedida = unidadeMedida.toUpperCase();	
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Produto other = (Produto) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	
	
}
