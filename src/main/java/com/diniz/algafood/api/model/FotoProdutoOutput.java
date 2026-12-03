package com.diniz.algafood.api.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FotoProdutoOutput {
	
	private String nomeArquivo;
	private String descricao;
	private String contentType;
	private Long tamanho;
}
