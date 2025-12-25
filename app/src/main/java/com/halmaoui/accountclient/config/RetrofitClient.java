package com.halmaoui.accountclient.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

/**
 * Configure and provide Retrofit client instances.
 * Author: Halmaoui Abdellah
 */
public class RetrofitClient {
    private static Retrofit retrofitInstance = null;
    private static String activeFormat = null;
    private static final String BASE_URL = "http://10.0.2.2:8082/";

    /**
     * Gets a Retrofit client for the specified serialization format.
     * 
     * @param serializationType "JSON" or "XML"
     * @return A Retrofit instance
     */
    public static Retrofit getClient(String serializationType) {
        if (retrofitInstance == null || !serializationType.equals(activeFormat)) {
            activeFormat = serializationType;
            Retrofit.Builder builder = new Retrofit.Builder()
                    .baseUrl(BASE_URL);

            if ("JSON".equals(serializationType)) {
                builder.addConverterFactory(GsonConverterFactory.create());
            } else if ("XML".equals(serializationType)) {
                builder.addConverterFactory(SimpleXmlConverterFactory.createNonStrict());
            }

            retrofitInstance = builder.build();
        }
        return retrofitInstance;
    }
}