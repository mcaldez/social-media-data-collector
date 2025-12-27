package com.mcaldez.brandagent.collector.config;

import com.mcaldez.brandagent.collector.swagger.SwaggerExamples;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerMethod;

@Configuration
public class SwaggerConfig {

    @Bean
    public OperationCustomizer globalResponsesCustomizer() {
        return (Operation operation, HandlerMethod handlerMethod) -> {
            ApiResponse badRequest = new ApiResponse()
                    .description("Invalid or missing parameter")
                    .content(new Content().addMediaType("application/json",
                            new MediaType().example(SwaggerExamples.ERROR_MISSING_PARAM)));

            ApiResponse notFound = new ApiResponse()
                    .description("Resource not found")
                    .content(new Content().addMediaType("application/json",
                            new MediaType().example(SwaggerExamples.ERROR_CHANNEL_NOT_FOUND)));

            ApiResponse internalError = new ApiResponse()
                    .description("Internal server error")
                    .content(new Content().addMediaType("application/json",
                            new MediaType().example(SwaggerExamples.ERROR_INTERNAL_SERVER)));

            operation.getResponses().addApiResponse("400", badRequest);
            operation.getResponses().addApiResponse("404", notFound);
            operation.getResponses().addApiResponse("500", internalError);

            return operation;
        };
    }

    @Bean
    public OpenAPI brandAgentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("DataCollector API")
                        .description("API for collecting and analyzing YouTube channel metrics\n")
                        .version("v0.1"))
                .externalDocs(new ExternalDocumentation()
                        .description("Repository GitHub")
                        .url("https://github.com/mcaldez/DataCollector"));

    }
}
