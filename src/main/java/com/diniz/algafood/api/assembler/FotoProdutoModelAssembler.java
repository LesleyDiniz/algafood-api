package com.diniz.algafood.api.assembler;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.diniz.algafood.api.model.FotoProdutoOutput;
import com.diniz.algafood.domain.model.FotoProduto;

@Component
public class FotoProdutoModelAssembler {

	@Autowired
	private ModelMapper modelMapper;

	public FotoProdutoOutput toModel(FotoProduto fotoProduto) {
		return modelMapper.map(fotoProduto, FotoProdutoOutput.class);
	}
}
