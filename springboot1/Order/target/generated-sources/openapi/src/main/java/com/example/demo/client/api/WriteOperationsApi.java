package com.example.demo.client.api;

import com.example.demo.client.ApiClient;

import com.example.demo.client.model.OrderHistory;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-04-09T18:17:01.969688+02:00[Europe/Warsaw]")
public class WriteOperationsApi {
    private ApiClient apiClient;

    public WriteOperationsApi() {
        this(new ApiClient());
    }

    public WriteOperationsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param orderHistory  (required)
     * @return OrderHistory
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OrderHistory save(OrderHistory orderHistory) throws RestClientException {
        return saveWithHttpInfo(orderHistory).getBody();
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param orderHistory  (required)
     * @return ResponseEntity&lt;OrderHistory&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OrderHistory> saveWithHttpInfo(OrderHistory orderHistory) throws RestClientException {
        Object localVarPostBody = orderHistory;
        
        // verify the required parameter 'orderHistory' is set
        if (orderHistory == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'orderHistory' when calling save");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<OrderHistory> localReturnType = new ParameterizedTypeReference<OrderHistory>() {};
        return apiClient.invokeAPI("/orderHistories", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param deliveryStatus  (required)
     * @param id  (required)
     * @return OrderHistory
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OrderHistory update(String deliveryStatus, Long id) throws RestClientException {
        return updateWithHttpInfo(deliveryStatus, id).getBody();
    }

    /**
     * 
     * 
     * <p><b>200</b> - OK
     * @param deliveryStatus  (required)
     * @param id  (required)
     * @return ResponseEntity&lt;OrderHistory&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OrderHistory> updateWithHttpInfo(String deliveryStatus, Long id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'deliveryStatus' is set
        if (deliveryStatus == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'deliveryStatus' when calling update");
        }
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling update");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "deliveryStatus", deliveryStatus));


        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<OrderHistory> localReturnType = new ParameterizedTypeReference<OrderHistory>() {};
        return apiClient.invokeAPI("/orderHistories/{id}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
