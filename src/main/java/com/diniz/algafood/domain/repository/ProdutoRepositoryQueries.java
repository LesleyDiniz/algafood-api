package com.diniz.algafood.domain.repository;

import com.diniz.algafood.domain.model.FotoProduto;

public interface ProdutoRepositoryQueries {

	FotoProduto save(FotoProduto fotoProduto);
	
	void delete(FotoProduto fotoProduto);
}
