package com.shrinetours.api.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.bigquery.BigQuery;
import com.google.cloud.bigquery.BigQueryOptions;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.io.FileInputStream;

@Configuration
public class BigQueryConfig {
	@Bean
	@ConditionalOnProperty(prefix = "app.bigquery", name = "enabled", havingValue = "true")
	public BigQuery bigQuery(BigQueryProperties properties) throws Exception {
		GoogleCredentials credentials = GoogleCredentials
				.fromStream(new FileInputStream(properties.getCredentialsPath()));
		return BigQueryOptions.newBuilder().setProjectId(properties.getProjectId()).setCredentials(credentials).build()
				.getService();
	}
}
