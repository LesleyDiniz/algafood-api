package com.diniz.algafood.infrastructure.service.query;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.diniz.algafood.domain.filter.VendaDiariaFilter;
import com.diniz.algafood.domain.model.Pedido;
import com.diniz.algafood.domain.model.StatusPedido;
import com.diniz.algafood.domain.model.dto.VendaDiaria;
import com.diniz.algafood.domain.service.VendaQueryService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.Predicate;

@Repository
public class VendaQueryServiceImpl implements VendaQueryService {

	@PersistenceContext
	private EntityManager entityManager;
	
	@Override
	public List<VendaDiaria> consultarVendasDiarias(VendaDiariaFilter filtro, String timeOffset) {
		
		var builder = entityManager.getCriteriaBuilder();
		var query = builder.createQuery(VendaDiaria.class);
		var root = query.from(Pedido.class);
		
		var predicates = new ArrayList<Predicate>();
		
		if (filtro.getRestauranteId() != null) {
			predicates.add(builder.equal(root.get("restaurante").get("id"), filtro.getRestauranteId()));
		}
		
		if (filtro.getDataCriacaoInicio() != null) {
			predicates.add(builder.greaterThanOrEqualTo(root.get("dataCriacao"), filtro.getDataCriacaoInicio()));
		}
		
		if (filtro.getDataCriacaoFim() != null) {
			predicates.add(builder.lessThanOrEqualTo(root.get("dataCriacao"), filtro.getDataCriacaoFim()));
		}
		
		predicates.add(builder.in(root.get("status")).value(StatusPedido.CONFIRMADO).value(StatusPedido.ENTREGUE));
		
		query.where(predicates.toArray(new Predicate[0]));
		
		var functionConvertTzDataCriacao = builder.function("convert_tz", Date.class, root.get("dataCriacao"), builder.literal("+00:00"), builder.literal(timeOffset));
		
		var functionDateDataCriacao = builder.function("date", Date.class, functionConvertTzDataCriacao);
		
		var selection = builder.construct(VendaDiaria.class, 
										functionDateDataCriacao,
										builder.count(root.get("id")),
										builder.sum(root.get("valorTotal"))
										);
		
		query.select(selection);
		query.groupBy(functionDateDataCriacao);
		
		
		return entityManager.createQuery(query).getResultList();
	}

}
