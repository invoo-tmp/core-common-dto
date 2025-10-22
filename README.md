# CPAY Common DTO Library

Shared data transfer objects (DTOs) for CPAY microservices. This library provides a centralized location for DTOs that are used across multiple services.

## Status

**Current Status**: Empty library - DTOs will be migrated from core modules

## Purpose

This library serves as a central repository for:
- Request/Response DTOs shared across microservices
- Common data structures used in inter-service communication
- API contract definitions
- Validation rules for shared data models

## Project Structure

```
core-common-dto/
├── src/
│   ├── main/
│   │   ├── kotlin/
│   │   │   └── com/example/cpay/common/dto/
│   │   │       └── (DTO classes will be added here)
│   │   └── resources/
│   └── test/
│       ├── kotlin/
│       │   └── com/example/cpay/common/dto/
│       └── resources/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Installation

### Using Gradle (Kotlin DSL)

```kotlin
repositories {
    maven {
        name = "CodeArtifact"
        url = uri("https://your-domain.d.codeartifact.region.amazonaws.com/maven/your-repo/")
        credentials {
            username = "aws"
            password = System.getenv("CODEARTIFACT_AUTH_TOKEN")
        }
    }
}

dependencies {
    implementation("com.example.cpay:cpay-common-dto:0.0.1-SNAPSHOT")
}
```

### Using Gradle (Groovy)

```groovy
repositories {
    maven {
        name 'CodeArtifact'
        url 'https://your-domain.d.codeartifact.region.amazonaws.com/maven/your-repo/'
        credentials {
            username 'aws'
            password System.getenv('CODEARTIFACT_AUTH_TOKEN')
        }
    }
}

dependencies {
    implementation 'com.example.cpay:cpay-common-dto:0.0.1-SNAPSHOT'
}
```

### Getting CodeArtifact Token

```bash
export CODEARTIFACT_AUTH_TOKEN=$(aws codeartifact get-authorization-token \
  --domain your-domain \
  --query authorizationToken \
  --output text)
```

## Development

### Prerequisites

- JDK 21
- Gradle 8.5+
- AWS CLI (for CodeArtifact access)

### Build

```bash
./gradlew clean build
```

### Run Tests

```bash
./gradlew test
```

### Publish Locally

```bash
./gradlew publishToMavenLocal
```

## Usage Examples

DTOs will be added in future updates. Example usage will be documented here.

### Example DTO Structure (Future)

```kotlin
package com.example.cpay.common.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Email

data class UserRegistrationRequest(
    @field:NotBlank(message = "Email is required")
    @field:Email(message = "Invalid email format")
    val email: String,

    @field:NotBlank(message = "Password is required")
    val password: String,

    val firstName: String?,
    val lastName: String?
)
```

## Publishing

### Automatic Publishing (CI/CD)

The library is automatically published to AWS CodeArtifact via GitHub Actions:

- **Snapshot versions**: Pushed to `main` or `develop` branches → `0.0.1-SNAPSHOT`
- **Release versions**: Tagged with `v*.*.*` (e.g., `v1.0.0`) → `1.0.0`

### Manual Publishing

```bash
# Set environment variables
export CODEARTIFACT_AUTH_TOKEN=$(aws codeartifact get-authorization-token ...)
export CODEARTIFACT_REPOSITORY_URL=https://...
export VERSION=1.0.0

# Publish
./gradlew publish
```

## Required GitHub Secrets

Configure these secrets in your GitHub repository:

1. `AWS_REGION` - AWS region (e.g., `eu-central-1`)
2. `AWS_CODEARTIFACT_DOMAIN` - CodeArtifact domain name
3. `AWS_CODEARTIFACT_REPOSITORY` - CodeArtifact repository name
4. `AWS_ROLE_TO_ASSUME` - AWS IAM role ARN for CodeArtifact access

## Migration Plan

DTOs will be migrated from core modules in phases:

1. Identify commonly used DTOs across microservices
2. Move DTOs to this library
3. Update microservices to use the shared DTOs
4. Remove duplicate DTOs from individual services

## Naming Conventions

- **Package**: `com.example.cpay.common.dto.{domain}`
- **Classes**: PascalCase with descriptive suffixes
  - Requests: `*Request` (e.g., `CreateUserRequest`)
  - Responses: `*Response` (e.g., `UserResponse`)
  - DTOs: `*DTO` (e.g., `UserDTO`)

## Best Practices

- Keep DTOs immutable (use `data class` with `val`)
- Add validation annotations (`@NotBlank`, `@Email`, etc.)
- Document fields with KDoc comments
- Version DTOs carefully to maintain backward compatibility
- Use proper JSON annotations when needed (`@JsonProperty`, `@JsonIgnore`)

## Dependencies

This library includes:
- Spring Boot Starter (minimal)
- Kotlin Reflection
- Jackson for JSON serialization
- Jakarta Validation API
- Kotlin Logging

## Contributing

1. Create a feature branch from `develop`
2. Add your DTOs in appropriate packages
3. Write tests for validation logic
4. Ensure build passes: `./gradlew clean build`
5. Create a pull request

## Versioning

This library follows [Semantic Versioning](https://semver.org/):
- **MAJOR**: Breaking changes to DTOs
- **MINOR**: New DTOs or backward-compatible changes
- **PATCH**: Bug fixes or documentation updates

## License

Proprietary - CPAY Development Team

## Support

For issues or questions, contact the CPAY Development Team.
