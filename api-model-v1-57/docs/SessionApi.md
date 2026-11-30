# SessionApi

All URIs are relative to */v1.57*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**session**](SessionApi.md#session) | **POST** /session | Initialize interactive session |


<a id="session"></a>
# **session**
> session()

Initialize interactive session

Start a new interactive session with a server. Session allows server to call back to the client for advanced capabilities.  &gt; **Deprecated**: This endpoint is deprecated and will be removed in a future version. &gt; Server should support gRPC directly on the listening socket.  ### Hijacking  This endpoint hijacks the HTTP connection to HTTP2 transport that allows the client to expose gPRC services on that connection.  For example, the client sends this request to upgrade the connection:  &#x60;&#x60;&#x60; POST /session HTTP/1.1 Upgrade: h2c Connection: Upgrade &#x60;&#x60;&#x60;  The Docker daemon responds with a &#x60;101 UPGRADED&#x60; response follow with the raw stream:  &#x60;&#x60;&#x60; HTTP/1.1 101 UPGRADED Connection: Upgrade Upgrade: h2c &#x60;&#x60;&#x60; 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = SessionApi()
try {
    apiInstance.session()
} catch (e: ClientException) {
    println("4xx response calling SessionApi#session")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SessionApi#session")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

