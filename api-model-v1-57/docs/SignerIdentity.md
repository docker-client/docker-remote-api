
# SignerIdentity

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **certificateIssuer** | **kotlin.String** | CertificateIssuer is the certificate issuer. |  [optional] |
| **subjectAlternativeName** | **kotlin.String** | SubjectAlternativeName is the certificate subject alternative name. |  [optional] |
| **issuer** | **kotlin.String** | The OIDC issuer. Should match &#x60;iss&#x60; claim of ID token or, in the case of a federated login like Dex it should match the issuer URL of the upstream issuer. The issuer is not set the extensions are invalid and will fail to render. |  [optional] |
| **buildSignerURI** | **kotlin.String** | Reference to specific build instructions that are responsible for signing. |  [optional] |
| **buildSignerDigest** | **kotlin.String** | Immutable reference to the specific version of the build instructions that is responsible for signing. |  [optional] |
| **runnerEnvironment** | **kotlin.String** | Specifies whether the build took place in platform-hosted cloud infrastructure or customer/self-hosted infrastructure. |  [optional] |
| **sourceRepositoryURI** | **kotlin.String** | Source repository URL that the build was based on. |  [optional] |
| **sourceRepositoryDigest** | **kotlin.String** | Immutable reference to a specific version of the source code that the build was based upon. |  [optional] |
| **sourceRepositoryRef** | **kotlin.String** | Source Repository Ref that the build run was based upon. |  [optional] |
| **sourceRepositoryIdentifier** | **kotlin.String** | Immutable identifier for the source repository the workflow was based upon. |  [optional] |
| **sourceRepositoryOwnerURI** | **kotlin.String** | Source repository owner URL of the owner of the source repository that the build was based on. |  [optional] |
| **sourceRepositoryOwnerIdentifier** | **kotlin.String** | Immutable identifier for the owner of the source repository that the workflow was based upon. |  [optional] |
| **buildConfigURI** | **kotlin.String** | Build Config URL to the top-level/initiating build instructions. |  [optional] |
| **buildConfigDigest** | **kotlin.String** | Immutable reference to the specific version of the top-level/initiating build instructions. |  [optional] |
| **buildTrigger** | **kotlin.String** | Event or action that initiated the build. |  [optional] |
| **runInvocationURI** | **kotlin.String** | Run Invocation URL to uniquely identify the build execution. |  [optional] |
| **sourceRepositoryVisibilityAtSigning** | **kotlin.String** | Source repository visibility at the time of signing the certificate. |  [optional] |



