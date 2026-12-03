package com.diniz.algafood.domain.service;

import java.io.InputStream;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.diniz.algafood.domain.exception.FotoProdutoNaoEncontradaException;
import com.diniz.algafood.domain.model.FotoProduto;
import com.diniz.algafood.domain.repository.ProdutoRepository;
import com.diniz.algafood.domain.service.FotoStorageService.NovaFoto;

@Service
public class CatalogoFotoProdutoService {

	@Autowired
	private ProdutoRepository produtoRepository;
	
	@Autowired
	private FotoStorageService fotoStorage;
	
	public FotoProduto buscarOuFalhar(Long restauranteId, Long produtoId) {
		return produtoRepository.findFotoById(restauranteId, produtoId)
				.orElseThrow(() -> new FotoProdutoNaoEncontradaException(restauranteId, produtoId));
	}
	
	@Transactional
	public FotoProduto salvar(FotoProduto foto, InputStream dadosArquivo) {		
		
		String nomeArquivoExistente = null;
		String novoNomeArquivo = fotoStorage.gerarNomeArquivoUnico(foto.getNomeArquivo());
		foto.setNomeArquivo(novoNomeArquivo);
		
		Optional<FotoProduto> fotoExistente = produtoRepository
				.findFotoById(foto.getRestauranteId(), foto.getProduto().getId());
		
		if (fotoExistente.isPresent()) {
			nomeArquivoExistente = fotoExistente.get().getNomeArquivo();
			produtoRepository.delete(fotoExistente.get());
		}
		
		foto = produtoRepository.save(foto);
		
		var novaFoto = NovaFoto.builder()
				.nomeArquivo(foto.getNomeArquivo())
				.contentType(foto.getContentType())
				.inputStream(dadosArquivo)
				.build();
				
		fotoStorage.substituir(nomeArquivoExistente,  novaFoto);
		
		return foto;
	}
	
	@Transactional
	public void excluir(Long restauranteId, Long produtoId) {
		FotoProduto foto = buscarOuFalhar(restauranteId, produtoId);
		
		produtoRepository.delete(foto);
		produtoRepository.flush();
		
		fotoStorage.remover(foto.getNomeArquivo());
	}
}
