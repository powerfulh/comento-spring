package com.comento.oracleSpringBoot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class SwaggerConfig {
	@Bean
	public Docket api() {
		return new Docket(DocumentationType.SWAGGER_2)
				.apiInfo(apiInfo()).select().apis(RequestHandlerSelectors.basePackage("com.comento.oracleSpringBoot")).paths(PathSelectors.any()).build();
	}
	private ApiInfo apiInfo() {
		return new ApiInfoBuilder().title("Swagger").build();
	}
	@Bean
	public Docket curtainApiGroup() {
		return new Docket(DocumentationType.SWAGGER_2)
				.groupName("curtainApi")
				.select()
				.apis(RequestHandlerSelectors.basePackage(
						"com.comento.oracleSpringBoot.rest.curtain"))
				.paths(PathSelectors.any())
				.build();
	}
	@Bean
	public Docket stockGroup() {
		return new Docket(DocumentationType.SWAGGER_2)
				.groupName("Stock")
				.select()
				.apis(RequestHandlerSelectors.basePackage(
						"com.comento.oracleSpringBoot.rest.stock"))
				.paths(PathSelectors.any())
				.build();
	}
}