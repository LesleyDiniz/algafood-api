package com.diniz.algafood.infrastructure.service.report;

import java.util.HashMap;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.diniz.algafood.domain.filter.VendaDiariaFilter;
import com.diniz.algafood.domain.service.VendaQueryService;
import com.diniz.algafood.domain.service.VendaReportService;

import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class PdfVendaReportService implements VendaReportService {
	
	@Autowired
	private VendaQueryService vendaQueryService;

	@Override
	public byte[] emitirVendasDiarias(VendaDiariaFilter filtro, String timeOffset) {
		
		try {
			var inputStream = this.getClass().getResourceAsStream("/relatorios/vendas-diarias.jasper");
			var parametros = new HashMap<String, Object>();
			Locale locale = new Locale.Builder()
					.setLanguage("pt")
					.setRegion("BR")
					.build();
			parametros.put("REPORT_LOCALE", locale);
			
			var vendaDiarias = vendaQueryService.consultarVendasDiarias(filtro, timeOffset);		
			var dataSource = new JRBeanCollectionDataSource(vendaDiarias);
			
			var jasperPrint = JasperFillManager.fillReport(inputStream, parametros, dataSource);
			
			return JasperExportManager.exportReportToPdf(jasperPrint);
			
		} catch (Exception e) {
			throw new ReportException("Não foi possível emitir o relatório de vendas diárias", e);
		}
		
	}
	
}
