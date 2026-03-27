package com.shrinetours.api.service.impl;

import com.google.cloud.bigquery.*;
import com.shrinetours.api.config.BigQueryProperties;
import com.shrinetours.api.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl implements AnalyticsService {
	private final ObjectProvider<BigQuery> bigQueryProvider;
	private final BigQueryProperties properties;

	@Override
	public void track(String eventName, Map<String, Object> payload) {
		if (!properties.isEnabled())
			return;
		BigQuery bigQuery = bigQueryProvider.getIfAvailable();
		if (bigQuery == null)
			return;
		Map<String, Object> row = new HashMap<>();
		row.put("event_name", eventName);
		row.put("payload", payload.toString());
		row.put("created_at", System.currentTimeMillis());
		InsertAllRequest request = InsertAllRequest
				.newBuilder(TableId.of(properties.getDataset(), properties.getTable())).addRow(row).build();
		bigQuery.insertAll(request);
	}
}
