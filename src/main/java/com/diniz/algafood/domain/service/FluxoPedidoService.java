package com.diniz.algafood.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.diniz.algafood.domain.repository.PedidoRepository;

import jakarta.transaction.Transactional;

@Service
public class FluxoPedidoService {

	@Autowired
	private EmissaoPedidoService emissaoPedido;
	
	@Autowired
	private PedidoRepository pedidoRepository;
		
	@Transactional
	public void confirmar(String codigoPedido) {
		var pedido = emissaoPedido.buscarOuFalhar(codigoPedido);		
		pedido.confirmar();
	
		pedidoRepository.save(pedido);
	}
	
	@Transactional
	public void entregar(String codigoPedido) {
		var pedido = emissaoPedido.buscarOuFalhar(codigoPedido);
		pedido.entregar();
	}
	
	@Transactional
	public void cancelar(String codigoPedido) {
		var pedido = emissaoPedido.buscarOuFalhar(codigoPedido);
		pedido.cancelar();

		pedidoRepository.save(pedido);
	}
}
