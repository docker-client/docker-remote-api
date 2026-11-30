
# ImageManifestSummaryImageData

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **platform** | [**OCIPlatform**](OCIPlatform.md) | OCI platform of the image. This will be the platform specified in the manifest descriptor from the index/manifest list. If it&#39;s not available, it will be obtained from the image config.  |  |
| **containers** | **kotlin.collections.MutableList&lt;kotlin.String&gt;** | The IDs of the containers that are using this image.  |  |
| **propertySize** | [**ImageManifestSummaryImageDataSize**](ImageManifestSummaryImageDataSize.md) |  |  |
| **identity** | [**Identity**](Identity.md) | Identity holds information about the identity and origin of this image. For image list responses, this can duplicate Build/Pull fields across image manifests, because those parts are image-level metadata.  |  [optional] |



