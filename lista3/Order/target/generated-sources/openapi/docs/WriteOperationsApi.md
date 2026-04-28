# WriteOperationsApi

All URIs are relative to *http://localhost:8081*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**save**](WriteOperationsApi.md#save) | **POST** /orderHistories |  |
| [**update**](WriteOperationsApi.md#update) | **PUT** /orderHistories/{id} |  |



## save

> OrderHistory save(orderHistory)



### Example

```java
// Import classes:
import com.example.demo.client.ApiClient;
import com.example.demo.client.ApiException;
import com.example.demo.client.Configuration;
import com.example.demo.client.models.*;
import com.example.demo.client.api.WriteOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8081");

        WriteOperationsApi apiInstance = new WriteOperationsApi(defaultClient);
        OrderHistory orderHistory = new OrderHistory(); // OrderHistory | 
        try {
            OrderHistory result = apiInstance.save(orderHistory);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WriteOperationsApi#save");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **orderHistory** | [**OrderHistory**](OrderHistory.md)|  | |

### Return type

[**OrderHistory**](OrderHistory.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## update

> OrderHistory update(deliveryStatus, id)



### Example

```java
// Import classes:
import com.example.demo.client.ApiClient;
import com.example.demo.client.ApiException;
import com.example.demo.client.Configuration;
import com.example.demo.client.models.*;
import com.example.demo.client.api.WriteOperationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8081");

        WriteOperationsApi apiInstance = new WriteOperationsApi(defaultClient);
        String deliveryStatus = "deliveryStatus_example"; // String | 
        Long id = 56L; // Long | 
        try {
            OrderHistory result = apiInstance.update(deliveryStatus, id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WriteOperationsApi#update");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **deliveryStatus** | **String**|  | |
| **id** | **Long**|  | |

### Return type

[**OrderHistory**](OrderHistory.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |

