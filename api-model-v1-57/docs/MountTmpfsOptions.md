
# MountTmpfsOptions

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **sizeBytes** | **kotlin.Long** | The size for the tmpfs mount in bytes. |  [optional] |
| **mode** | **kotlin.Int** | The permission mode for the tmpfs mount in an integer. The value must not be in octal format (e.g. 755) but rather the decimal representation of the octal value (e.g. 493).  |  [optional] |
| **options** | **kotlin.collections.MutableList&lt;kotlin.collections.MutableList&lt;kotlin.String&gt;&gt;** | The options to be passed to the tmpfs mount. An array of arrays. Flag options should be provided as 1-length arrays. Other types should be provided as as 2-length arrays, where the first item is the key and the second the value.  |  [optional] |



