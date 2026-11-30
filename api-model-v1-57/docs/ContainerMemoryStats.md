
# ContainerMemoryStats

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **usage** | **kotlin.Int** | Current &#x60;res_counter&#x60; usage for memory.  This field is Linux-specific and omitted for Windows containers.  |  [optional] |
| **maxUsage** | **kotlin.Int** | Maximum usage ever recorded.  This field is Linux-specific and only supported on cgroups v1. It is omitted when using cgroups v2 and for Windows containers.  |  [optional] |
| **stats** | **kotlin.collections.MutableMap&lt;kotlin.String, kotlin.Int?&gt;** | All the stats exported via memory.stat.  The fields in this object differ between cgroups v1 and v2. On cgroups v1, fields such as &#x60;cache&#x60;, &#x60;rss&#x60;, &#x60;mapped_file&#x60; are available. On cgroups v2, fields such as &#x60;file&#x60;, &#x60;anon&#x60;, &#x60;inactive_file&#x60; are available.  This field is Linux-specific and omitted for Windows containers.  |  [optional] |
| **failcnt** | **kotlin.Int** | Number of times memory usage hits limits.  This field is Linux-specific and only supported on cgroups v1. It is omitted when using cgroups v2 and for Windows containers.  |  [optional] |
| **limit** | **kotlin.Int** | This field is Linux-specific and omitted for Windows containers.  |  [optional] |
| **commitbytes** | **kotlin.Int** | Committed bytes.  This field is Windows-specific and omitted for Linux containers.  |  [optional] |
| **commitpeakbytes** | **kotlin.Int** | Peak committed bytes.  This field is Windows-specific and omitted for Linux containers.  |  [optional] |
| **privateworkingset** | **kotlin.Int** | Private working set.  This field is Windows-specific and omitted for Linux containers.  |  [optional] |



