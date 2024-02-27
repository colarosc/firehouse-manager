package com.fhm.generic.dao;

import java.util.List;
import java.util.Map;

public interface GenericDAO<T> {
	public List<T> getAllResults(Class<T> type, String nativeQuery, Map<String, Object> parameters);
	public T getSingelResult(Class<T> type, String nativeQuery, Map<String, Object> parameters);
}
