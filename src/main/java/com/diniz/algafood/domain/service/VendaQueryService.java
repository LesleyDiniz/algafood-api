package com.diniz.algafood.domain.service;

import java.util.List;

import com.diniz.algafood.domain.filter.VendaDiariaFilter;
import com.diniz.algafood.domain.model.dto.VendaDiaria;

public interface VendaQueryService {
	
	List<VendaDiaria> consultarVendasDiarias(VendaDiariaFilter filtro, String timeOffset);
	
}
