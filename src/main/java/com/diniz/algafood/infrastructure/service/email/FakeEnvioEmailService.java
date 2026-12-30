package com.diniz.algafood.infrastructure.service.email;

import com.diniz.algafood.domain.service.EnvioEmailService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FakeEnvioEmailService implements EnvioEmailService {

	@Override
	public void enviar(Mensagem mensagem) {

		log.info("E-mail enviado com sucesso!");
	}

}
