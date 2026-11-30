
# Mount

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **target** | **kotlin.String** | Container path. |  [optional] |
| **source** | **kotlin.String** | Mount source (e.g. a volume name, a host path). The source cannot be specified when using &#x60;Type&#x3D;tmpfs&#x60;. For &#x60;Type&#x3D;bind&#x60;, the source path must either exist, or the &#x60;CreateMountpoint&#x60; must be set to &#x60;true&#x60; to create the source path on the host if missing.  For &#x60;Type&#x3D;npipe&#x60;, the pipe must exist prior to creating the container. |  [optional] |
| **type** | [**MountType**](MountType.md) | The mount type. Available types:  - &#x60;bind&#x60; Mounts a file or directory from the host into the container. The &#x60;Source&#x60; must exist prior to creating the container. - &#x60;cluster&#x60; a Swarm cluster volume - &#x60;image&#x60; Mounts an image. - &#x60;npipe&#x60; Mounts a named pipe from the host into the container. The &#x60;Source&#x60; must exist prior to creating the container. - &#x60;tmpfs&#x60; Create a tmpfs with the given options. The mount &#x60;Source&#x60; cannot be specified for tmpfs. - &#x60;volume&#x60; Creates a volume with the given name and options (or uses a pre-existing volume with the same name and options). These are **not** removed when the container is removed.  |  [optional] |
| **readOnly** | **kotlin.Boolean** | Whether the mount should be read-only. |  [optional] |
| **consistency** | **kotlin.String** | The consistency requirement for the mount: &#x60;default&#x60;, &#x60;consistent&#x60;, &#x60;cached&#x60;, or &#x60;delegated&#x60;. |  [optional] |
| **bindOptions** | [**MountBindOptions**](MountBindOptions.md) |  |  [optional] |
| **volumeOptions** | [**MountVolumeOptions**](MountVolumeOptions.md) |  |  [optional] |
| **imageOptions** | [**MountImageOptions**](MountImageOptions.md) |  |  [optional] |
| **tmpfsOptions** | [**MountTmpfsOptions**](MountTmpfsOptions.md) |  |  [optional] |



