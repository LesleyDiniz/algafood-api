package com.diniz.algafood.core.email;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.diniz.algafood.domain.service.EnvioEmailService;
import com.diniz.algafood.infrastructure.service.email.FakeEnvioEmailService;
import com.diniz.algafood.infrastructure.service.email.SandBoxEnvioEmailService;
import com.diniz.algafood.infrastructure.service.email.SmtpEnvioEmailService;

@Configuration
public class EmailConfig {

	@Bean
	public EnvioEmailService envioEmailService(EmailProperties emailProperties) {
		
		switch (emailProperties.getTipo()) {
			case SMTP:
				return new SmtpEnvioEmailService();
			case Sandbox:
				return new SandBoxEnvioEmailService();
			default:
				return new FakeEnvioEmailService();
		}
	}
}
