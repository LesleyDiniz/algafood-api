package com.diniz.algafood.domain.event;

import com.diniz.algafood.domain.model.Pedido;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PedidoConfirmadoEvent {
	private Pedido pedido;
}
