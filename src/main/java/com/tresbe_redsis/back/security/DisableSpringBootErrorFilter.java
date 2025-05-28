package com.tresbe_redsis.back.security;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.support.ErrorPageFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DisableSpringBootErrorFilter {


    @Bean
    FilterRegistrationBean<ErrorPageFilter> disableErrorPageFilter() {
		FilterRegistrationBean<ErrorPageFilter> registrationBean = new FilterRegistrationBean<>();
		registrationBean.setFilter(new ErrorPageFilter());
		registrationBean.setEnabled(false); // Deshabilita el filtro de páginas de error de Spring Boot
		return registrationBean;
	}

}
