package com.exampleOfPrimary.exampleOfQualifer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
/*
 * When to Use @Qualifier:
When you have multiple beans of the same type.
When you want to explicitly control which bean is injected.
@Qualifier will tell Spring, "no matter how many beans you've found, just use the one I tell you.
 */
@Configuration
public class Config {

	@Bean("bean1")
	@Primary
	public BeanInterface bean1() {
		return new Bean1();
	}

	@Bean("bean2")
	public BeanInterface bean2() {
		return new Bean2();
	}

}