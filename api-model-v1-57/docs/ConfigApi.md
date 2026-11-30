# ConfigApi

All URIs are relative to */v1.57*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**configCreate**](ConfigApi.md#configCreate) | **POST** /configs/create | Create a config |
| [**configDelete**](ConfigApi.md#configDelete) | **DELETE** /configs/{id} | Delete a config |
| [**configInspect**](ConfigApi.md#configInspect) | **GET** /configs/{id} | Inspect a config |
| [**configList**](ConfigApi.md#configList) | **GET** /configs | List configs |
| [**configUpdate**](ConfigApi.md#configUpdate) | **POST** /configs/{id}/update | Update a Config |


<a id="configCreate"></a>
# **configCreate**
> IDResponse configCreate(body)

Create a config

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ConfigApi()
val body : ConfigCreateRequest =  // ConfigCreateRequest | 
try {
    val result : IDResponse = apiInstance.configCreate(body)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ConfigApi#configCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ConfigApi#configCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **body** | [**ConfigCreateRequest**](ConfigCreateRequest.md)|  | [optional] |

### Return type

[**IDResponse**](IDResponse.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="configDelete"></a>
# **configDelete**
> configDelete(id)

Delete a config

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ConfigApi()
val id : kotlin.String = id_example // kotlin.String | ID of the config
try {
    apiInstance.configDelete(id)
} catch (e: ClientException) {
    println("4xx response calling ConfigApi#configDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ConfigApi#configDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| ID of the config | |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="configInspect"></a>
# **configInspect**
> Config configInspect(id)

Inspect a config

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ConfigApi()
val id : kotlin.String = id_example // kotlin.String | ID of the config
try {
    val result : Config = apiInstance.configInspect(id)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ConfigApi#configInspect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ConfigApi#configInspect")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| ID of the config | |

### Return type

[**Config**](Config.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="configList"></a>
# **configList**
> kotlin.collections.MutableList&lt;Config&gt; configList(filters)

List configs

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ConfigApi()
val filters : kotlin.String = filters_example // kotlin.String | A JSON encoded value of the filters (a `map[string][]string`) to process on the configs list.  Available filters:  - `id=<config id>` - `label=<key> or label=<key>=value` - `name=<config name>` matches all or part of a config name (prefix match) 
try {
    val result : kotlin.collections.MutableList<Config> = apiInstance.configList(filters)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ConfigApi#configList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ConfigApi#configList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **filters** | **kotlin.String**| A JSON encoded value of the filters (a &#x60;map[string][]string&#x60;) to process on the configs list.  Available filters:  - &#x60;id&#x3D;&lt;config id&gt;&#x60; - &#x60;label&#x3D;&lt;key&gt; or label&#x3D;&lt;key&gt;&#x3D;value&#x60; - &#x60;name&#x3D;&lt;config name&gt;&#x60; matches all or part of a config name (prefix match)  | [optional] |

### Return type

[**kotlin.collections.MutableList&lt;Config&gt;**](Config.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="configUpdate"></a>
# **configUpdate**
> configUpdate(id, version, body)

Update a Config

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ConfigApi()
val id : kotlin.String = id_example // kotlin.String | The ID or name of the config
val version : kotlin.Long = 789 // kotlin.Long | The version number of the config object being updated. This is required to avoid conflicting writes. 
val body : ConfigSpec =  // ConfigSpec | The spec of the config to update. Currently, only the Labels field can be updated. All other fields must remain unchanged from the [ConfigInspect endpoint](#operation/ConfigInspect) response values. 
try {
    apiInstance.configUpdate(id, version, body)
} catch (e: ClientException) {
    println("4xx response calling ConfigApi#configUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ConfigApi#configUpdate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **id** | **kotlin.String**| The ID or name of the config | |
| **version** | **kotlin.Long**| The version number of the config object being updated. This is required to avoid conflicting writes.  | |
| **body** | [**ConfigSpec**](ConfigSpec.md)| The spec of the config to update. Currently, only the Labels field can be updated. All other fields must remain unchanged from the [ConfigInspect endpoint](#operation/ConfigInspect) response values.  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json, text/plain

