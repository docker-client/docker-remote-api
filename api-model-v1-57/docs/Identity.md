
# Identity

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **signature** | [**kotlin.collections.MutableList&lt;SignatureIdentity&gt;**](SignatureIdentity.md) | Signature contains the properties of verified signatures for the image. |  [optional] |
| **pull** | [**kotlin.collections.MutableList&lt;PullIdentity&gt;**](PullIdentity.md) | Pull contains remote location information if image was created via pull. If image was pulled via mirror, this contains the original repository location. After successful push this images also contains the pushed repository location. |  [optional] |
| **build** | [**kotlin.collections.MutableList&lt;BuildIdentity&gt;**](BuildIdentity.md) | Build contains build reference information if image was created via build. |  [optional] |



