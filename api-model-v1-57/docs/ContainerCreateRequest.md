
# ContainerCreateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **hostname** | **kotlin.String** | The hostname to use for the container, as a valid RFC 1123 hostname.  |  [optional] |
| **domainname** | **kotlin.String** | The domain name to use for the container.  |  [optional] |
| **user** | **kotlin.String** | Commands run as this user inside the container. If omitted, commands run as the user specified in the image the container was started from.  Can be either user-name or UID, and optional group-name or GID, separated by a colon (&#x60;&lt;user-name|UID&gt;[&lt;:group-name|GID&gt;]&#x60;). |  [optional] |
| **attachStdin** | **kotlin.Boolean** | Whether to attach to &#x60;stdin&#x60;. |  [optional] |
| **attachStdout** | **kotlin.Boolean** | Whether to attach to &#x60;stdout&#x60;. |  [optional] |
| **attachStderr** | **kotlin.Boolean** | Whether to attach to &#x60;stderr&#x60;. |  [optional] |
| **exposedPorts** | [**kotlin.collections.MutableMap&lt;kotlin.String, kotlin.Any&gt;**](kotlin.Any.md) | An object mapping ports to an empty object in the form:  &#x60;{\&quot;&lt;port&gt;/&lt;tcp|udp|sctp&gt;\&quot;: {}}&#x60;  |  [optional] |
| **tty** | **kotlin.Boolean** | Attach standard streams to a TTY, including &#x60;stdin&#x60; if it is not closed.  |  [optional] |
| **openStdin** | **kotlin.Boolean** | Open &#x60;stdin&#x60; |  [optional] |
| **stdinOnce** | **kotlin.Boolean** | Close &#x60;stdin&#x60; after one attached client disconnects |  [optional] |
| **env** | **kotlin.collections.MutableList&lt;kotlin.String&gt;** | A list of environment variables to set inside the container in the form &#x60;[\&quot;VAR&#x3D;value\&quot;, ...]&#x60;. A variable without &#x60;&#x3D;&#x60; is removed from the environment, rather than to have an empty value.  |  [optional] |
| **cmd** | **kotlin.collections.MutableList&lt;kotlin.String&gt;** | Command to run specified as a string or an array of strings.  |  [optional] |
| **healthcheck** | [**HealthConfig**](HealthConfig.md) |  |  [optional] |
| **argsEscaped** | **kotlin.Boolean** | Command is already escaped (Windows only) |  [optional] |
| **image** | **kotlin.String** | The name (or reference) of the image to use when creating the container, or which was used when the container was created.  |  [optional] |
| **volumes** | [**kotlin.collections.MutableMap&lt;kotlin.String, kotlin.Any&gt;**](kotlin.Any.md) | An object mapping mount point paths inside the container to empty objects.  |  [optional] |
| **workingDir** | **kotlin.String** | The working directory for commands to run in. |  [optional] |
| **entrypoint** | **kotlin.collections.MutableList&lt;kotlin.String&gt;** | The entry point for the container as a string or an array of strings.  If the array consists of exactly one empty string (&#x60;[\&quot;\&quot;]&#x60;) then the entry point is reset to system default (i.e., the entry point used by docker when there is no &#x60;ENTRYPOINT&#x60; instruction in the &#x60;Dockerfile&#x60;).  |  [optional] |
| **networkDisabled** | **kotlin.Boolean** | Disable networking for the container. |  [optional] |
| **onBuild** | **kotlin.collections.MutableList&lt;kotlin.String&gt;** | &#x60;ONBUILD&#x60; metadata that were defined in the image&#39;s &#x60;Dockerfile&#x60;.  |  [optional] |
| **labels** | **kotlin.collections.MutableMap&lt;kotlin.String, kotlin.String&gt;** | User-defined key/value metadata. |  [optional] |
| **stopSignal** | **kotlin.String** | Signal to stop a container as a string or unsigned integer.  |  [optional] |
| **stopTimeout** | **kotlin.Int** | Timeout to stop a container in seconds. If omitted, the daemon-wide default (&#x60;default-stop-timeout&#x60;) is used.  |  [optional] |
| **shell** | **kotlin.collections.MutableList&lt;kotlin.String&gt;** | Shell for when &#x60;RUN&#x60;, &#x60;CMD&#x60;, and &#x60;ENTRYPOINT&#x60; uses a shell.  |  [optional] |
| **hostConfig** | [**HostConfig**](HostConfig.md) |  |  [optional] |
| **networkingConfig** | [**NetworkingConfig**](NetworkingConfig.md) |  |  [optional] |



