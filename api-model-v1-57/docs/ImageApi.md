# ImageApi

All URIs are relative to */v1.57*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**buildPrune**](ImageApi.md#buildPrune) | **POST** /build/prune | Delete builder cache |
| [**imageAttestations**](ImageApi.md#imageAttestations) | **GET** /images/{name}/attestations | Get attestation statements for an image |
| [**imageBuild**](ImageApi.md#imageBuild) | **POST** /build | Build an image |
| [**imageCommit**](ImageApi.md#imageCommit) | **POST** /commit | Create a new image from a container |
| [**imageCreate**](ImageApi.md#imageCreate) | **POST** /images/create | Create an image |
| [**imageDelete**](ImageApi.md#imageDelete) | **DELETE** /images/{name} | Remove an image |
| [**imageGet**](ImageApi.md#imageGet) | **GET** /images/{name}/get | Export an image |
| [**imageGetAll**](ImageApi.md#imageGetAll) | **GET** /images/get | Export several images |
| [**imageHistory**](ImageApi.md#imageHistory) | **GET** /images/{name}/history | Get the history of an image |
| [**imageInspect**](ImageApi.md#imageInspect) | **GET** /images/{name}/json | Inspect an image |
| [**imageList**](ImageApi.md#imageList) | **GET** /images/json | List Images |
| [**imageLoad**](ImageApi.md#imageLoad) | **POST** /images/load | Import images |
| [**imagePrune**](ImageApi.md#imagePrune) | **POST** /images/prune | Delete unused images |
| [**imagePush**](ImageApi.md#imagePush) | **POST** /images/{name}/push | Push an image |
| [**imageSearch**](ImageApi.md#imageSearch) | **GET** /images/search | Search images |
| [**imageTag**](ImageApi.md#imageTag) | **POST** /images/{name}/tag | Tag an image |


<a id="buildPrune"></a>
# **buildPrune**
> BuildPruneResponse buildPrune(reservedSpace, maxUsedSpace, minFreeSpace, all, filters)

Delete builder cache

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val reservedSpace : kotlin.Long = 789 // kotlin.Long | Amount of disk space in bytes to keep for cache
val maxUsedSpace : kotlin.Long = 789 // kotlin.Long | Maximum amount of disk space allowed to keep for cache
val minFreeSpace : kotlin.Long = 789 // kotlin.Long | Target amount of free disk space after pruning
val all : kotlin.Boolean = true // kotlin.Boolean | Remove all types of build cache
val filters : kotlin.String = filters_example // kotlin.String | A JSON encoded value of the filters (a `map[string][]string`) to process on the list of build cache objects.  Available filters:  - `until=<timestamp>` remove cache older than `<timestamp>`. The `<timestamp>` can be Unix timestamps, date formatted timestamps, or Go duration strings (e.g. `10m`, `1h30m`) computed relative to the daemon's local time. - `id=<id>` - `parent=<id>` - `type=<string>` - `description=<string>` - `inuse` - `shared` - `private` 
try {
    val result : BuildPruneResponse = apiInstance.buildPrune(reservedSpace, maxUsedSpace, minFreeSpace, all, filters)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#buildPrune")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#buildPrune")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **reservedSpace** | **kotlin.Long**| Amount of disk space in bytes to keep for cache | [optional] |
| **maxUsedSpace** | **kotlin.Long**| Maximum amount of disk space allowed to keep for cache | [optional] |
| **minFreeSpace** | **kotlin.Long**| Target amount of free disk space after pruning | [optional] |
| **all** | **kotlin.Boolean**| Remove all types of build cache | [optional] |
| **filters** | **kotlin.String**| A JSON encoded value of the filters (a &#x60;map[string][]string&#x60;) to process on the list of build cache objects.  Available filters:  - &#x60;until&#x3D;&lt;timestamp&gt;&#x60; remove cache older than &#x60;&lt;timestamp&gt;&#x60;. The &#x60;&lt;timestamp&gt;&#x60; can be Unix timestamps, date formatted timestamps, or Go duration strings (e.g. &#x60;10m&#x60;, &#x60;1h30m&#x60;) computed relative to the daemon&#39;s local time. - &#x60;id&#x3D;&lt;id&gt;&#x60; - &#x60;parent&#x3D;&lt;id&gt;&#x60; - &#x60;type&#x3D;&lt;string&gt;&#x60; - &#x60;description&#x3D;&lt;string&gt;&#x60; - &#x60;inuse&#x60; - &#x60;shared&#x60; - &#x60;private&#x60;  | [optional] |

### Return type

[**BuildPruneResponse**](BuildPruneResponse.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageAttestations"></a>
# **imageAttestations**
> kotlin.collections.MutableList&lt;AttestationStatement&gt; imageAttestations(name, platform, type, statement)

Get attestation statements for an image

Return the in-toto attestation statements attached to the image for the given platform. The daemon locates the attestation manifest(s) that reference the matching platform image manifest, reads their statement layers, and returns the verbatim statement JSON together with layer metadata.  If the image has no attestations an empty array is returned. 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val name : kotlin.String = name_example // kotlin.String | Image name or id
val platform : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | JSON-encoded OCI platform to select the image variant whose attestations to return. If omitted, the daemon's default (host) platform is used.  Only one platform value is currently accepted; passing more than one returns an error. The parameter is declared as an array so the wire shape can accept multiple values in the future without an API version bump.  Example: `{\"os\": \"linux\", \"architecture\": \"amd64\"}`
val type : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | In-toto predicate type URI to filter returned statements. May be repeated to accept any of several predicate types. If omitted, all statements are returned.  Example: `type=https://slsa.dev/provenance/v0.2&type=https://spdx.dev/Document`
val statement : kotlin.Boolean = true // kotlin.Boolean | Include the verbatim in-toto statement body in each returned entry. Defaults to false; when omitted or false, only the descriptor and predicate type are returned and statement blobs are not read.
try {
    val result : kotlin.collections.MutableList<AttestationStatement> = apiInstance.imageAttestations(name, platform, type, statement)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageAttestations")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageAttestations")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**| Image name or id | |
| **platform** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| JSON-encoded OCI platform to select the image variant whose attestations to return. If omitted, the daemon&#39;s default (host) platform is used.  Only one platform value is currently accepted; passing more than one returns an error. The parameter is declared as an array so the wire shape can accept multiple values in the future without an API version bump.  Example: &#x60;{\&quot;os\&quot;: \&quot;linux\&quot;, \&quot;architecture\&quot;: \&quot;amd64\&quot;}&#x60; | [optional] |
| **type** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| In-toto predicate type URI to filter returned statements. May be repeated to accept any of several predicate types. If omitted, all statements are returned.  Example: &#x60;type&#x3D;https://slsa.dev/provenance/v0.2&amp;type&#x3D;https://spdx.dev/Document&#x60; | [optional] |
| **statement** | **kotlin.Boolean**| Include the verbatim in-toto statement body in each returned entry. Defaults to false; when omitted or false, only the descriptor and predicate type are returned and statement blobs are not read. | [optional] [default to false] |

### Return type

[**kotlin.collections.MutableList&lt;AttestationStatement&gt;**](AttestationStatement.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageBuild"></a>
# **imageBuild**
> imageBuild(dockerfile, t, extrahosts, remote, q, nocache, cachefrom, pull, rm, forcerm, memory, memswap, cpushares, cpusetcpus, cpuperiod, cpuquota, buildargs, shmsize, squash, labels, networkmode, xRegistryConfig, platform, target, outputs, version, inputStream)

Build an image

Build an image from a tar archive with a &#x60;Dockerfile&#x60; in it.  The &#x60;Dockerfile&#x60; specifies how the image is built from the tar archive. It is typically in the archive&#39;s root, but can be at a different path or have a different name by specifying the &#x60;dockerfile&#x60; parameter. [See the &#x60;Dockerfile&#x60; reference for more information](https://docs.docker.com/engine/reference/builder/).  The Docker daemon performs a preliminary validation of the &#x60;Dockerfile&#x60; before starting the build, and returns an error if the syntax is incorrect. After that, each instruction is run one-by-one until the ID of the new image is output.  The build is canceled if the client drops the connection by quitting or being killed. 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val dockerfile : kotlin.String = dockerfile_example // kotlin.String | Path within the build context to the `Dockerfile`. This is ignored if `remote` is specified and points to an external `Dockerfile`.
val t : kotlin.String = t_example // kotlin.String | A name and optional tag to apply to the image in the `name:tag` format. If you omit the tag the default `latest` value is assumed. You can provide several `t` parameters.
val extrahosts : kotlin.String = extrahosts_example // kotlin.String | Extra hosts to add to /etc/hosts
val remote : kotlin.String = remote_example // kotlin.String | A Git repository URI or HTTP/HTTPS context URI. If the URI points to a single text file, the file’s contents are placed into a file called `Dockerfile` and the image is built from that file. If the URI points to a tarball, the file is downloaded by the daemon and the contents therein used as the context for the build. If the URI points to a tarball and the `dockerfile` parameter is also specified, there must be a file with the corresponding path inside the tarball.
val q : kotlin.Boolean = true // kotlin.Boolean | Suppress verbose build output.
val nocache : kotlin.Boolean = true // kotlin.Boolean | Do not use the cache when building the image.
val cachefrom : kotlin.String = cachefrom_example // kotlin.String | JSON array of images used for build cache resolution.
val pull : kotlin.String = pull_example // kotlin.String | Attempt to pull the image even if an older image exists locally.
val rm : kotlin.Boolean = true // kotlin.Boolean | Remove intermediate containers after a successful build.
val forcerm : kotlin.Boolean = true // kotlin.Boolean | Always remove intermediate containers, even upon failure.
val memory : kotlin.Long = 789 // kotlin.Long | Set memory limit for build.
val memswap : kotlin.Long = 789 // kotlin.Long | Total memory (memory + swap). Set as `-1` to disable swap.
val cpushares : kotlin.Long = 789 // kotlin.Long | CPU shares (relative weight).
val cpusetcpus : kotlin.String = cpusetcpus_example // kotlin.String | CPUs in which to allow execution (e.g., `0-3`, `0,1`).
val cpuperiod : kotlin.Long = 789 // kotlin.Long | The length of a CPU period in microseconds.
val cpuquota : kotlin.Long = 789 // kotlin.Long | Microseconds of CPU time that the container can get in a CPU period.
val buildargs : kotlin.String = buildargs_example // kotlin.String | JSON map of string pairs for build-time variables. Users pass these values at build-time. Docker uses the buildargs as the environment context for commands run via the `Dockerfile` RUN instruction, or for variable expansion in other `Dockerfile` instructions. This is not meant for passing secret values.  For example, the build arg `FOO=bar` would become `{\"FOO\":\"bar\"}` in JSON. This would result in the query parameter `buildargs={\"FOO\":\"bar\"}`. Note that `{\"FOO\":\"bar\"}` should be URI component encoded.  [Read more about the buildargs instruction.](https://docs.docker.com/engine/reference/builder/#arg) 
val shmsize : kotlin.Long = 789 // kotlin.Long | Size of `/dev/shm` in bytes. The size must be greater than 0. If omitted the system uses 64MB.
val squash : kotlin.Boolean = true // kotlin.Boolean | Squash the resulting images layers into a single layer. *(Experimental release only.)*
val labels : kotlin.String = labels_example // kotlin.String | Arbitrary key/value labels to set on the image, as a JSON map of string pairs.
val networkmode : kotlin.String = networkmode_example // kotlin.String | Sets the networking mode for the run commands during build. Supported standard values are: `bridge`, `host`, `none`, and `container:<name|id>`. Any other value is taken as a custom network's name or ID to which this container should connect to. 
val xRegistryConfig : kotlin.String = xRegistryConfig_example // kotlin.String | This is a base64-encoded JSON object with auth configurations for multiple registries that a build may refer to.  The key is a registry URL, and the value is an auth configuration object, [as described in the authentication section](#section/Authentication). For example:  ``` {   \"docker.example.com\": {     \"username\": \"janedoe\",     \"password\": \"hunter2\"   },   \"https://index.docker.io/v1/\": {     \"username\": \"mobydock\",     \"password\": \"conta1n3rize14\"   } } ```  Only the registry domain name (and port if not the default 443) are required. However, for legacy reasons, the Docker Hub registry must be specified with both a `https://` prefix and a `/v1/` suffix even though Docker will prefer to use the v2 registry API. 
val platform : kotlin.String = platform_example // kotlin.String | Platform in the format os[/arch[/variant]]
val target : kotlin.String = target_example // kotlin.String | Target build stage
val outputs : kotlin.String = outputs_example // kotlin.String | BuildKit output configuration in the format of a stringified JSON array of objects. Each object must have two top-level properties: `Type` and `Attrs`. The `Type` property must be set to 'moby'. The `Attrs` property is a map of attributes for the BuildKit output configuration. See https://docs.docker.com/build/exporters/oci-docker/ for more information.  Example:  ``` [{\"Type\":\"moby\",\"Attrs\":{\"type\":\"image\",\"force-compression\":\"true\",\"compression\":\"zstd\"}}] ``` 
val version : kotlin.String = version_example // kotlin.String | Version of the builder backend to use.  - `1` is the first generation classic (deprecated) builder in the Docker daemon (default) - `2` is [BuildKit](https://github.com/moby/buildkit) 
val inputStream : java.io.File = BINARY_DATA_HERE // java.io.File | A tar archive compressed with one of the following algorithms: identity (no compression), gzip, bzip2, xz.
try {
    apiInstance.imageBuild(dockerfile, t, extrahosts, remote, q, nocache, cachefrom, pull, rm, forcerm, memory, memswap, cpushares, cpusetcpus, cpuperiod, cpuquota, buildargs, shmsize, squash, labels, networkmode, xRegistryConfig, platform, target, outputs, version, inputStream)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageBuild")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageBuild")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dockerfile** | **kotlin.String**| Path within the build context to the &#x60;Dockerfile&#x60;. This is ignored if &#x60;remote&#x60; is specified and points to an external &#x60;Dockerfile&#x60;. | [optional] [default to &quot;Dockerfile&quot;] |
| **t** | **kotlin.String**| A name and optional tag to apply to the image in the &#x60;name:tag&#x60; format. If you omit the tag the default &#x60;latest&#x60; value is assumed. You can provide several &#x60;t&#x60; parameters. | [optional] |
| **extrahosts** | **kotlin.String**| Extra hosts to add to /etc/hosts | [optional] |
| **remote** | **kotlin.String**| A Git repository URI or HTTP/HTTPS context URI. If the URI points to a single text file, the file’s contents are placed into a file called &#x60;Dockerfile&#x60; and the image is built from that file. If the URI points to a tarball, the file is downloaded by the daemon and the contents therein used as the context for the build. If the URI points to a tarball and the &#x60;dockerfile&#x60; parameter is also specified, there must be a file with the corresponding path inside the tarball. | [optional] |
| **q** | **kotlin.Boolean**| Suppress verbose build output. | [optional] [default to false] |
| **nocache** | **kotlin.Boolean**| Do not use the cache when building the image. | [optional] [default to false] |
| **cachefrom** | **kotlin.String**| JSON array of images used for build cache resolution. | [optional] |
| **pull** | **kotlin.String**| Attempt to pull the image even if an older image exists locally. | [optional] |
| **rm** | **kotlin.Boolean**| Remove intermediate containers after a successful build. | [optional] [default to true] |
| **forcerm** | **kotlin.Boolean**| Always remove intermediate containers, even upon failure. | [optional] [default to false] |
| **memory** | **kotlin.Long**| Set memory limit for build. | [optional] |
| **memswap** | **kotlin.Long**| Total memory (memory + swap). Set as &#x60;-1&#x60; to disable swap. | [optional] |
| **cpushares** | **kotlin.Long**| CPU shares (relative weight). | [optional] |
| **cpusetcpus** | **kotlin.String**| CPUs in which to allow execution (e.g., &#x60;0-3&#x60;, &#x60;0,1&#x60;). | [optional] |
| **cpuperiod** | **kotlin.Long**| The length of a CPU period in microseconds. | [optional] |
| **cpuquota** | **kotlin.Long**| Microseconds of CPU time that the container can get in a CPU period. | [optional] |
| **buildargs** | **kotlin.String**| JSON map of string pairs for build-time variables. Users pass these values at build-time. Docker uses the buildargs as the environment context for commands run via the &#x60;Dockerfile&#x60; RUN instruction, or for variable expansion in other &#x60;Dockerfile&#x60; instructions. This is not meant for passing secret values.  For example, the build arg &#x60;FOO&#x3D;bar&#x60; would become &#x60;{\&quot;FOO\&quot;:\&quot;bar\&quot;}&#x60; in JSON. This would result in the query parameter &#x60;buildargs&#x3D;{\&quot;FOO\&quot;:\&quot;bar\&quot;}&#x60;. Note that &#x60;{\&quot;FOO\&quot;:\&quot;bar\&quot;}&#x60; should be URI component encoded.  [Read more about the buildargs instruction.](https://docs.docker.com/engine/reference/builder/#arg)  | [optional] |
| **shmsize** | **kotlin.Long**| Size of &#x60;/dev/shm&#x60; in bytes. The size must be greater than 0. If omitted the system uses 64MB. | [optional] |
| **squash** | **kotlin.Boolean**| Squash the resulting images layers into a single layer. *(Experimental release only.)* | [optional] |
| **labels** | **kotlin.String**| Arbitrary key/value labels to set on the image, as a JSON map of string pairs. | [optional] |
| **networkmode** | **kotlin.String**| Sets the networking mode for the run commands during build. Supported standard values are: &#x60;bridge&#x60;, &#x60;host&#x60;, &#x60;none&#x60;, and &#x60;container:&lt;name|id&gt;&#x60;. Any other value is taken as a custom network&#39;s name or ID to which this container should connect to.  | [optional] |
| **xRegistryConfig** | **kotlin.String**| This is a base64-encoded JSON object with auth configurations for multiple registries that a build may refer to.  The key is a registry URL, and the value is an auth configuration object, [as described in the authentication section](#section/Authentication). For example:  &#x60;&#x60;&#x60; {   \&quot;docker.example.com\&quot;: {     \&quot;username\&quot;: \&quot;janedoe\&quot;,     \&quot;password\&quot;: \&quot;hunter2\&quot;   },   \&quot;https://index.docker.io/v1/\&quot;: {     \&quot;username\&quot;: \&quot;mobydock\&quot;,     \&quot;password\&quot;: \&quot;conta1n3rize14\&quot;   } } &#x60;&#x60;&#x60;  Only the registry domain name (and port if not the default 443) are required. However, for legacy reasons, the Docker Hub registry must be specified with both a &#x60;https://&#x60; prefix and a &#x60;/v1/&#x60; suffix even though Docker will prefer to use the v2 registry API.  | [optional] |
| **platform** | **kotlin.String**| Platform in the format os[/arch[/variant]] | [optional] [default to &quot;&quot;] |
| **target** | **kotlin.String**| Target build stage | [optional] [default to &quot;&quot;] |
| **outputs** | **kotlin.String**| BuildKit output configuration in the format of a stringified JSON array of objects. Each object must have two top-level properties: &#x60;Type&#x60; and &#x60;Attrs&#x60;. The &#x60;Type&#x60; property must be set to &#39;moby&#39;. The &#x60;Attrs&#x60; property is a map of attributes for the BuildKit output configuration. See https://docs.docker.com/build/exporters/oci-docker/ for more information.  Example:  &#x60;&#x60;&#x60; [{\&quot;Type\&quot;:\&quot;moby\&quot;,\&quot;Attrs\&quot;:{\&quot;type\&quot;:\&quot;image\&quot;,\&quot;force-compression\&quot;:\&quot;true\&quot;,\&quot;compression\&quot;:\&quot;zstd\&quot;}}] &#x60;&#x60;&#x60;  | [optional] [default to &quot;&quot;] |
| **version** | **kotlin.String**| Version of the builder backend to use.  - &#x60;1&#x60; is the first generation classic (deprecated) builder in the Docker daemon (default) - &#x60;2&#x60; is [BuildKit](https://github.com/moby/buildkit)  | [optional] [default to Version._1] [enum: 1, 2] |
| **inputStream** | **java.io.File**| A tar archive compressed with one of the following algorithms: identity (no compression), gzip, bzip2, xz. | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/octet-stream
 - **Accept**: application/json

<a id="imageCommit"></a>
# **imageCommit**
> IDResponse imageCommit(container, repo, tag, comment, author, pause, changes, containerConfig)

Create a new image from a container

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val container : kotlin.String = container_example // kotlin.String | The ID or name of the container to commit
val repo : kotlin.String = repo_example // kotlin.String | Repository name for the created image
val tag : kotlin.String = tag_example // kotlin.String | Tag name for the create image
val comment : kotlin.String = comment_example // kotlin.String | Commit message
val author : kotlin.String = author_example // kotlin.String | Author of the image (e.g., `John Hannibal Smith <hannibal@a-team.com>`)
val pause : kotlin.Boolean = true // kotlin.Boolean | Whether to pause the container before committing
val changes : kotlin.String = changes_example // kotlin.String | `Dockerfile` instructions to apply while committing
val containerConfig : ContainerConfig =  // ContainerConfig | The container configuration
try {
    val result : IDResponse = apiInstance.imageCommit(container, repo, tag, comment, author, pause, changes, containerConfig)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageCommit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageCommit")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **container** | **kotlin.String**| The ID or name of the container to commit | [optional] |
| **repo** | **kotlin.String**| Repository name for the created image | [optional] |
| **tag** | **kotlin.String**| Tag name for the create image | [optional] |
| **comment** | **kotlin.String**| Commit message | [optional] |
| **author** | **kotlin.String**| Author of the image (e.g., &#x60;John Hannibal Smith &lt;hannibal@a-team.com&gt;&#x60;) | [optional] |
| **pause** | **kotlin.Boolean**| Whether to pause the container before committing | [optional] [default to true] |
| **changes** | **kotlin.String**| &#x60;Dockerfile&#x60; instructions to apply while committing | [optional] |
| **containerConfig** | [**ContainerConfig**](ContainerConfig.md)| The container configuration | [optional] |

### Return type

[**IDResponse**](IDResponse.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="imageCreate"></a>
# **imageCreate**
> imageCreate(fromImage, fromSrc, repo, tag, message, xRegistryAuth, changes, platform, inputImage)

Create an image

Pull or import an image.

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val fromImage : kotlin.String = fromImage_example // kotlin.String | Name of the image to pull. If the name includes a tag or digest, specific behavior applies:  - If only `fromImage` includes a tag, that tag is used. - If both `fromImage` and `tag` are provided, `tag` takes precedence. - If `fromImage` includes a digest, the image is pulled by digest, and `tag` is ignored. - If neither a tag nor digest is specified, all tags are pulled. 
val fromSrc : kotlin.String = fromSrc_example // kotlin.String | Source to import. The value may be a URL from which the image can be retrieved or `-` to read the image from the request body. This parameter may only be used when importing an image.
val repo : kotlin.String = repo_example // kotlin.String | Repository name given to an image when it is imported. The repo may include a tag. This parameter may only be used when importing an image.
val tag : kotlin.String = tag_example // kotlin.String | Tag or digest. If empty when pulling an image, this causes all tags for the given image to be pulled.
val message : kotlin.String = message_example // kotlin.String | Set commit message for imported image.
val xRegistryAuth : kotlin.String = xRegistryAuth_example // kotlin.String | A base64url-encoded auth configuration.  Refer to the [authentication section](#section/Authentication) for details. 
val changes : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | Apply `Dockerfile` instructions to the image that is created, for example: `changes=ENV DEBUG=true`. Note that `ENV DEBUG=true` should be URI component encoded. Repeat the parameter to apply multiple instructions.  Supported `Dockerfile` instructions: `CMD`|`ENTRYPOINT`|`ENV`|`EXPOSE`|`ONBUILD`|`USER`|`VOLUME`|`WORKDIR` 
val platform : kotlin.String = platform_example // kotlin.String | Platform in the format os[/arch[/variant]].  When used in combination with the `fromImage` option, the daemon checks if the given image is present in the local image cache with the given OS and Architecture, and otherwise attempts to pull the image. If the option is not set, the host's native OS and Architecture are used. If the given image does not exist in the local image cache, the daemon attempts to pull the image with the host's native OS and Architecture. If the given image does exists in the local image cache, but its OS or architecture does not match, a warning is produced.  When used with the `fromSrc` option to import an image from an archive, this option sets the platform information for the imported image. If the option is not set, the host's native OS and Architecture are used for the imported image. 
val inputImage : kotlin.String = inputImage_example // kotlin.String | Image content if the value `-` has been specified in fromSrc query parameter
try {
    apiInstance.imageCreate(fromImage, fromSrc, repo, tag, message, xRegistryAuth, changes, platform, inputImage)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **fromImage** | **kotlin.String**| Name of the image to pull. If the name includes a tag or digest, specific behavior applies:  - If only &#x60;fromImage&#x60; includes a tag, that tag is used. - If both &#x60;fromImage&#x60; and &#x60;tag&#x60; are provided, &#x60;tag&#x60; takes precedence. - If &#x60;fromImage&#x60; includes a digest, the image is pulled by digest, and &#x60;tag&#x60; is ignored. - If neither a tag nor digest is specified, all tags are pulled.  | [optional] |
| **fromSrc** | **kotlin.String**| Source to import. The value may be a URL from which the image can be retrieved or &#x60;-&#x60; to read the image from the request body. This parameter may only be used when importing an image. | [optional] |
| **repo** | **kotlin.String**| Repository name given to an image when it is imported. The repo may include a tag. This parameter may only be used when importing an image. | [optional] |
| **tag** | **kotlin.String**| Tag or digest. If empty when pulling an image, this causes all tags for the given image to be pulled. | [optional] |
| **message** | **kotlin.String**| Set commit message for imported image. | [optional] |
| **xRegistryAuth** | **kotlin.String**| A base64url-encoded auth configuration.  Refer to the [authentication section](#section/Authentication) for details.  | [optional] |
| **changes** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| Apply &#x60;Dockerfile&#x60; instructions to the image that is created, for example: &#x60;changes&#x3D;ENV DEBUG&#x3D;true&#x60;. Note that &#x60;ENV DEBUG&#x3D;true&#x60; should be URI component encoded. Repeat the parameter to apply multiple instructions.  Supported &#x60;Dockerfile&#x60; instructions: &#x60;CMD&#x60;|&#x60;ENTRYPOINT&#x60;|&#x60;ENV&#x60;|&#x60;EXPOSE&#x60;|&#x60;ONBUILD&#x60;|&#x60;USER&#x60;|&#x60;VOLUME&#x60;|&#x60;WORKDIR&#x60;  | [optional] |
| **platform** | **kotlin.String**| Platform in the format os[/arch[/variant]].  When used in combination with the &#x60;fromImage&#x60; option, the daemon checks if the given image is present in the local image cache with the given OS and Architecture, and otherwise attempts to pull the image. If the option is not set, the host&#39;s native OS and Architecture are used. If the given image does not exist in the local image cache, the daemon attempts to pull the image with the host&#39;s native OS and Architecture. If the given image does exists in the local image cache, but its OS or architecture does not match, a warning is produced.  When used with the &#x60;fromSrc&#x60; option to import an image from an archive, this option sets the platform information for the imported image. If the option is not set, the host&#39;s native OS and Architecture are used for the imported image.  | [optional] [default to &quot;&quot;] |
| **inputImage** | **kotlin.String**| Image content if the value &#x60;-&#x60; has been specified in fromSrc query parameter | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: text/plain
 - **Accept**: application/json

<a id="imageDelete"></a>
# **imageDelete**
> kotlin.collections.MutableList&lt;ImageDeleteResponseItem&gt; imageDelete(name, force, noprune, platforms)

Remove an image

Remove an image, along with any untagged parent images that were referenced by that image.  Images can&#39;t be removed if they have descendant images, are being used by a running container or are being used by a build. 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val name : kotlin.String = name_example // kotlin.String | Image name or ID
val force : kotlin.Boolean = true // kotlin.Boolean | Remove the image even if it is being used by stopped containers or has other tags
val noprune : kotlin.Boolean = true // kotlin.Boolean | Do not delete untagged parent images
val platforms : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | Select platform-specific content to delete. Repeat the parameter to select multiple platforms. Each platform is a OCI platform encoded as a JSON string. 
try {
    val result : kotlin.collections.MutableList<ImageDeleteResponseItem> = apiInstance.imageDelete(name, force, noprune, platforms)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**| Image name or ID | |
| **force** | **kotlin.Boolean**| Remove the image even if it is being used by stopped containers or has other tags | [optional] [default to false] |
| **noprune** | **kotlin.Boolean**| Do not delete untagged parent images | [optional] [default to false] |
| **platforms** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| Select platform-specific content to delete. Repeat the parameter to select multiple platforms. Each platform is a OCI platform encoded as a JSON string.  | [optional] |

### Return type

[**kotlin.collections.MutableList&lt;ImageDeleteResponseItem&gt;**](ImageDeleteResponseItem.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageGet"></a>
# **imageGet**
> java.io.File imageGet(name, platform)

Export an image

Get a tarball containing all images and metadata for a repository.  If &#x60;name&#x60; is a specific name and tag (e.g. &#x60;ubuntu:latest&#x60;), then only that image (and its parents) are returned. If &#x60;name&#x60; is an image ID, similarly only that image (and its parents) are returned, but with the exclusion of the &#x60;repositories&#x60; file in the tarball, as there were no image names referenced.  ### Image tarball format  An image tarball contains [Content as defined in the OCI Image Layout Specification](https://github.com/opencontainers/image-spec/blob/v1.1.1/image-layout.md#content).  Additionally, includes the manifest.json file associated with a backwards compatible docker save format.  If the tarball defines a repository, the tarball should also include a &#x60;repositories&#x60; file at the root that contains a list of repository and tag names mapped to layer IDs.  &#x60;&#x60;&#x60;json {   \&quot;hello-world\&quot;: {     \&quot;latest\&quot;: \&quot;565a9d68a73f6706862bfe8409a7f659776d4d60a8d096eb4a3cbce6999cc2a1\&quot;   } } &#x60;&#x60;&#x60; 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val name : kotlin.String = name_example // kotlin.String | Image name or ID
val platform : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | JSON encoded OCI platform describing a platform which will be used to select a platform-specific image to be saved if the image is multi-platform. If not provided, the full multi-platform image will be saved.  Example: `{\"os\": \"linux\", \"architecture\": \"arm\", \"variant\": \"v5\"}` 
try {
    val result : java.io.File = apiInstance.imageGet(name, platform)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**| Image name or ID | |
| **platform** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| JSON encoded OCI platform describing a platform which will be used to select a platform-specific image to be saved if the image is multi-platform. If not provided, the full multi-platform image will be saved.  Example: &#x60;{\&quot;os\&quot;: \&quot;linux\&quot;, \&quot;architecture\&quot;: \&quot;arm\&quot;, \&quot;variant\&quot;: \&quot;v5\&quot;}&#x60;  | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageGetAll"></a>
# **imageGetAll**
> java.io.File imageGetAll(names, platform)

Export several images

Get a tarball containing all images and metadata for several image repositories.  For each value of the &#x60;names&#x60; parameter: if it is a specific name and tag (e.g. &#x60;ubuntu:latest&#x60;), then only that image (and its parents) are returned; if it is an image ID, similarly only that image (and its parents) are returned and there would be no names referenced in the &#39;repositories&#39; file for this image ID.  For details on the format, see the [export image endpoint](#operation/ImageGet). 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val names : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | Image names to filter by. Repeat the parameter for multiple images.
val platform : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | JSON encoded OCI platform(s) which will be used to select the platform-specific image(s) to be saved if the image is multi-platform. If not provided, the full multi-platform image will be saved.  Example: `{\"os\": \"linux\", \"architecture\": \"arm\", \"variant\": \"v5\"}` 
try {
    val result : java.io.File = apiInstance.imageGetAll(names, platform)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageGetAll")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageGetAll")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **names** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| Image names to filter by. Repeat the parameter for multiple images. | [optional] |
| **platform** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| JSON encoded OCI platform(s) which will be used to select the platform-specific image(s) to be saved if the image is multi-platform. If not provided, the full multi-platform image will be saved.  Example: &#x60;{\&quot;os\&quot;: \&quot;linux\&quot;, \&quot;architecture\&quot;: \&quot;arm\&quot;, \&quot;variant\&quot;: \&quot;v5\&quot;}&#x60;  | [optional] |

### Return type

[**java.io.File**](java.io.File.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageHistory"></a>
# **imageHistory**
> kotlin.collections.MutableList&lt;ImageHistoryResponseItem&gt; imageHistory(name, platform)

Get the history of an image

Return parent layers of an image.

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val name : kotlin.String = name_example // kotlin.String | Image name or ID
val platform : kotlin.String = platform_example // kotlin.String | JSON-encoded OCI platform to select the platform-variant. If omitted, it defaults to any locally available platform, prioritizing the daemon's host platform.  If the daemon provides a multi-platform image store, this selects the platform-variant to show the history for. If the image is a single-platform image, or if the multi-platform image does not provide a variant matching the given platform, an error is returned.  Example: `{\"os\": \"linux\", \"architecture\": \"arm\", \"variant\": \"v5\"}` 
try {
    val result : kotlin.collections.MutableList<ImageHistoryResponseItem> = apiInstance.imageHistory(name, platform)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageHistory")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageHistory")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**| Image name or ID | |
| **platform** | **kotlin.String**| JSON-encoded OCI platform to select the platform-variant. If omitted, it defaults to any locally available platform, prioritizing the daemon&#39;s host platform.  If the daemon provides a multi-platform image store, this selects the platform-variant to show the history for. If the image is a single-platform image, or if the multi-platform image does not provide a variant matching the given platform, an error is returned.  Example: &#x60;{\&quot;os\&quot;: \&quot;linux\&quot;, \&quot;architecture\&quot;: \&quot;arm\&quot;, \&quot;variant\&quot;: \&quot;v5\&quot;}&#x60;  | [optional] |

### Return type

[**kotlin.collections.MutableList&lt;ImageHistoryResponseItem&gt;**](ImageHistoryResponseItem.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageInspect"></a>
# **imageInspect**
> ImageInspect imageInspect(name, manifests, platform)

Inspect an image

Return low-level information about an image.

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val name : kotlin.String = name_example // kotlin.String | Image name or id
val manifests : kotlin.Boolean = true // kotlin.Boolean | Include Manifests in the image summary.  The `manifests` and `platform` options are mutually exclusive, and an error is produced if both are set.
val platform : kotlin.String = platform_example // kotlin.String | JSON-encoded OCI platform to select the platform-variant. If omitted, it defaults to any locally available platform, prioritizing the daemon's host platform.  If the daemon provides a multi-platform image store, this selects the platform-variant to show inspect. If the image is a single-platform image, or if the multi-platform image does not provide a variant matching the given platform, an error is returned.  The `platform` and `manifests` options are mutually exclusive, and an error is produced if both are set.  Example: `{\"os\": \"linux\", \"architecture\": \"arm\", \"variant\": \"v5\"}`
try {
    val result : ImageInspect = apiInstance.imageInspect(name, manifests, platform)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageInspect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageInspect")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**| Image name or id | |
| **manifests** | **kotlin.Boolean**| Include Manifests in the image summary.  The &#x60;manifests&#x60; and &#x60;platform&#x60; options are mutually exclusive, and an error is produced if both are set. | [optional] [default to false] |
| **platform** | **kotlin.String**| JSON-encoded OCI platform to select the platform-variant. If omitted, it defaults to any locally available platform, prioritizing the daemon&#39;s host platform.  If the daemon provides a multi-platform image store, this selects the platform-variant to show inspect. If the image is a single-platform image, or if the multi-platform image does not provide a variant matching the given platform, an error is returned.  The &#x60;platform&#x60; and &#x60;manifests&#x60; options are mutually exclusive, and an error is produced if both are set.  Example: &#x60;{\&quot;os\&quot;: \&quot;linux\&quot;, \&quot;architecture\&quot;: \&quot;arm\&quot;, \&quot;variant\&quot;: \&quot;v5\&quot;}&#x60; | [optional] |

### Return type

[**ImageInspect**](ImageInspect.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageList"></a>
# **imageList**
> kotlin.collections.MutableList&lt;ImageSummary&gt; imageList(all, filters, sharedSize, digests, manifests, identity)

List Images

Returns a list of images on the server. Note that it uses a different, smaller representation of an image than inspecting a single image.

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val all : kotlin.Boolean = true // kotlin.Boolean | Show all images. Only images from a final layer (no children) are shown by default.
val filters : kotlin.String = filters_example // kotlin.String | A JSON encoded value of the filters (a `map[string][]string`) to process on the images list.  Available filters:  - `before`=(`<image-name>[:<tag>]`,  `<image id>` or `<image@digest>`) - `dangling=true` - `label=key` or `label=\"key=value\"` of an image label - `reference`=(`<image-name>[:<tag>]`) - `since`=(`<image-name>[:<tag>]`,  `<image id>` or `<image@digest>`) - `until=<timestamp>` 
val sharedSize : kotlin.Boolean = true // kotlin.Boolean | Compute and show shared size as a `SharedSize` field on each image.
val digests : kotlin.Boolean = true // kotlin.Boolean | Show digest information as a `RepoDigests` field on each image.
val manifests : kotlin.Boolean = true // kotlin.Boolean | Include `Manifests` in the image summary.
val identity : kotlin.Boolean = true // kotlin.Boolean | Include `Identity` in each manifest summary. Requires `manifests=1`.
try {
    val result : kotlin.collections.MutableList<ImageSummary> = apiInstance.imageList(all, filters, sharedSize, digests, manifests, identity)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **all** | **kotlin.Boolean**| Show all images. Only images from a final layer (no children) are shown by default. | [optional] [default to false] |
| **filters** | **kotlin.String**| A JSON encoded value of the filters (a &#x60;map[string][]string&#x60;) to process on the images list.  Available filters:  - &#x60;before&#x60;&#x3D;(&#x60;&lt;image-name&gt;[:&lt;tag&gt;]&#x60;,  &#x60;&lt;image id&gt;&#x60; or &#x60;&lt;image@digest&gt;&#x60;) - &#x60;dangling&#x3D;true&#x60; - &#x60;label&#x3D;key&#x60; or &#x60;label&#x3D;\&quot;key&#x3D;value\&quot;&#x60; of an image label - &#x60;reference&#x60;&#x3D;(&#x60;&lt;image-name&gt;[:&lt;tag&gt;]&#x60;) - &#x60;since&#x60;&#x3D;(&#x60;&lt;image-name&gt;[:&lt;tag&gt;]&#x60;,  &#x60;&lt;image id&gt;&#x60; or &#x60;&lt;image@digest&gt;&#x60;) - &#x60;until&#x3D;&lt;timestamp&gt;&#x60;  | [optional] |
| **sharedSize** | **kotlin.Boolean**| Compute and show shared size as a &#x60;SharedSize&#x60; field on each image. | [optional] [default to false] |
| **digests** | **kotlin.Boolean**| Show digest information as a &#x60;RepoDigests&#x60; field on each image. | [optional] [default to false] |
| **manifests** | **kotlin.Boolean**| Include &#x60;Manifests&#x60; in the image summary. | [optional] [default to false] |
| **identity** | **kotlin.Boolean**| Include &#x60;Identity&#x60; in each manifest summary. Requires &#x60;manifests&#x3D;1&#x60;. | [optional] [default to false] |

### Return type

[**kotlin.collections.MutableList&lt;ImageSummary&gt;**](ImageSummary.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageLoad"></a>
# **imageLoad**
> imageLoad(quiet, platform, imagesTarball)

Import images

Load a set of images and tags into a repository.  For details on the format, see the [export image endpoint](#operation/ImageGet). 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val quiet : kotlin.Boolean = true // kotlin.Boolean | Suppress progress details during load.
val platform : kotlin.collections.MutableList<kotlin.String> =  // kotlin.collections.MutableList<kotlin.String> | JSON encoded OCI platform(s) which will be used to select the platform-specific image(s) to load if the image is multi-platform. If not provided, the full multi-platform image will be loaded.  Example: `{\"os\": \"linux\", \"architecture\": \"arm\", \"variant\": \"v5\"}` 
val imagesTarball : java.io.File = BINARY_DATA_HERE // java.io.File | Tar archive containing images
try {
    apiInstance.imageLoad(quiet, platform, imagesTarball)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageLoad")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageLoad")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **quiet** | **kotlin.Boolean**| Suppress progress details during load. | [optional] [default to false] |
| **platform** | [**kotlin.collections.MutableList&lt;kotlin.String&gt;**](kotlin.String.md)| JSON encoded OCI platform(s) which will be used to select the platform-specific image(s) to load if the image is multi-platform. If not provided, the full multi-platform image will be loaded.  Example: &#x60;{\&quot;os\&quot;: \&quot;linux\&quot;, \&quot;architecture\&quot;: \&quot;arm\&quot;, \&quot;variant\&quot;: \&quot;v5\&quot;}&#x60;  | [optional] |
| **imagesTarball** | **java.io.File**| Tar archive containing images | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imagePrune"></a>
# **imagePrune**
> ImagePruneResponse imagePrune(filters)

Delete unused images

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val filters : kotlin.String = filters_example // kotlin.String | Filters to process on the prune list, encoded as JSON (a `map[string][]string`). Available filters:  - `dangling=<boolean>` When set to `true` (or `1`), prune only    unused *and* untagged images. When set to `false`    (or `0`), all unused images are pruned. - `until=<string>` Prune images created before this timestamp. The `<timestamp>` can be Unix timestamps, date formatted timestamps, or Go duration strings (e.g. `10m`, `1h30m`) computed relative to the daemon machine’s time. - `label` (`label=<key>`, `label=<key>=<value>`, `label!=<key>`, or `label!=<key>=<value>`) Prune images with (or without, in case `label!=...` is used) the specified labels. 
try {
    val result : ImagePruneResponse = apiInstance.imagePrune(filters)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imagePrune")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imagePrune")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **filters** | **kotlin.String**| Filters to process on the prune list, encoded as JSON (a &#x60;map[string][]string&#x60;). Available filters:  - &#x60;dangling&#x3D;&lt;boolean&gt;&#x60; When set to &#x60;true&#x60; (or &#x60;1&#x60;), prune only    unused *and* untagged images. When set to &#x60;false&#x60;    (or &#x60;0&#x60;), all unused images are pruned. - &#x60;until&#x3D;&lt;string&gt;&#x60; Prune images created before this timestamp. The &#x60;&lt;timestamp&gt;&#x60; can be Unix timestamps, date formatted timestamps, or Go duration strings (e.g. &#x60;10m&#x60;, &#x60;1h30m&#x60;) computed relative to the daemon machine’s time. - &#x60;label&#x60; (&#x60;label&#x3D;&lt;key&gt;&#x60;, &#x60;label&#x3D;&lt;key&gt;&#x3D;&lt;value&gt;&#x60;, &#x60;label!&#x3D;&lt;key&gt;&#x60;, or &#x60;label!&#x3D;&lt;key&gt;&#x3D;&lt;value&gt;&#x60;) Prune images with (or without, in case &#x60;label!&#x3D;...&#x60; is used) the specified labels.  | [optional] |

### Return type

[**ImagePruneResponse**](ImagePruneResponse.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imagePush"></a>
# **imagePush**
> imagePush(name, xRegistryAuth, tag, platform)

Push an image

Push an image to a registry.  If you wish to push an image on to a private registry, that image must already have a tag which references the registry. For example, &#x60;registry.example.com/myimage:latest&#x60;.  The push is cancelled if the HTTP connection is closed. 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val name : kotlin.String = name_example // kotlin.String | Name of the image to push. For example, `registry.example.com/myimage`. The image must be present in the local image store with the same name.  The name should be provided without tag; if a tag is provided, it is ignored. For example, `registry.example.com/myimage:latest` is considered equivalent to `registry.example.com/myimage`.  Use the `tag` parameter to specify the tag to push. 
val xRegistryAuth : kotlin.String = xRegistryAuth_example // kotlin.String | A base64url-encoded auth configuration.  Refer to the [authentication section](#section/Authentication) for details. 
val tag : kotlin.String = tag_example // kotlin.String | Tag of the image to push. For example, `latest`. If no tag is provided, all tags of the given image that are present in the local image store are pushed. 
val platform : kotlin.String = platform_example // kotlin.String | JSON-encoded OCI platform to select the platform-variant to push. If not provided, all available variants will attempt to be pushed.  If the daemon provides a multi-platform image store, this selects the platform-variant to push to the registry. If the image is a single-platform image, or if the multi-platform image does not provide a variant matching the given platform, an error is returned.  Example: `{\"os\": \"linux\", \"architecture\": \"arm\", \"variant\": \"v5\"}` 
try {
    apiInstance.imagePush(name, xRegistryAuth, tag, platform)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imagePush")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imagePush")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**| Name of the image to push. For example, &#x60;registry.example.com/myimage&#x60;. The image must be present in the local image store with the same name.  The name should be provided without tag; if a tag is provided, it is ignored. For example, &#x60;registry.example.com/myimage:latest&#x60; is considered equivalent to &#x60;registry.example.com/myimage&#x60;.  Use the &#x60;tag&#x60; parameter to specify the tag to push.  | |
| **xRegistryAuth** | **kotlin.String**| A base64url-encoded auth configuration.  Refer to the [authentication section](#section/Authentication) for details.  | |
| **tag** | **kotlin.String**| Tag of the image to push. For example, &#x60;latest&#x60;. If no tag is provided, all tags of the given image that are present in the local image store are pushed.  | [optional] |
| **platform** | **kotlin.String**| JSON-encoded OCI platform to select the platform-variant to push. If not provided, all available variants will attempt to be pushed.  If the daemon provides a multi-platform image store, this selects the platform-variant to push to the registry. If the image is a single-platform image, or if the multi-platform image does not provide a variant matching the given platform, an error is returned.  Example: &#x60;{\&quot;os\&quot;: \&quot;linux\&quot;, \&quot;architecture\&quot;: \&quot;arm\&quot;, \&quot;variant\&quot;: \&quot;v5\&quot;}&#x60;  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, text/plain

<a id="imageSearch"></a>
# **imageSearch**
> kotlin.collections.MutableList&lt;ImageSearchResponseItem&gt; imageSearch(term, limit, filters)

Search images

Search for an image on Docker Hub.

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val term : kotlin.String = term_example // kotlin.String | Term to search
val limit : kotlin.Int = 56 // kotlin.Int | Maximum number of results to return
val filters : kotlin.String = filters_example // kotlin.String | A JSON encoded value of the filters (a `map[string][]string`) to process on the images list. Available filters:  - `is-official=(true|false)` - `stars=<number>` Matches images that has at least 'number' stars. 
try {
    val result : kotlin.collections.MutableList<ImageSearchResponseItem> = apiInstance.imageSearch(term, limit, filters)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageSearch")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageSearch")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **term** | **kotlin.String**| Term to search | |
| **limit** | **kotlin.Int**| Maximum number of results to return | [optional] |
| **filters** | **kotlin.String**| A JSON encoded value of the filters (a &#x60;map[string][]string&#x60;) to process on the images list. Available filters:  - &#x60;is-official&#x3D;(true|false)&#x60; - &#x60;stars&#x3D;&lt;number&gt;&#x60; Matches images that has at least &#39;number&#39; stars.  | [optional] |

### Return type

[**kotlin.collections.MutableList&lt;ImageSearchResponseItem&gt;**](ImageSearchResponseItem.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="imageTag"></a>
# **imageTag**
> imageTag(name, repo, tag)

Tag an image

Create a tag that refers to a source image.  This creates an additional reference (tag) to the source image. The tag can include a different repository name and/or tag. If the repository or tag already exists, it will be overwritten. 

### Example
```kotlin
// Import classes:
//import de.gesellix.docker.remote.api.infrastructure.*
//import de.gesellix.docker.remote.api.*

val apiInstance = ImageApi()
val name : kotlin.String = name_example // kotlin.String | Image name or ID to tag.
val repo : kotlin.String = repo_example // kotlin.String | The repository to tag in. For example, `someuser/someimage`.
val tag : kotlin.String = tag_example // kotlin.String | The name of the new tag.
try {
    apiInstance.imageTag(name, repo, tag)
} catch (e: ClientException) {
    println("4xx response calling ImageApi#imageTag")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImageApi#imageTag")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **name** | **kotlin.String**| Image name or ID to tag. | |
| **repo** | **kotlin.String**| The repository to tag in. For example, &#x60;someuser/someimage&#x60;. | [optional] |
| **tag** | **kotlin.String**| The name of the new tag. | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json, text/plain

