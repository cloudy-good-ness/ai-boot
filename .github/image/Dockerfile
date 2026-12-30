# Runtime image owned by this repository, used only for the CI image scan.
# Built from this repository's own target/ output. It is never published.
FROM registry.access.redhat.com/ubi9/openjdk-25-runtime@sha256:ae20c60e248b8466217a438a910881a627bf6f67f762e4875586a10a01b9b66b

COPY target/tube-service-*.jar /deployments/tube-service.jar

EXPOSE 8080

ARG RELEASE_ID=local
ARG SEMVER=0.0.0
ENV RELEASE_ID=$RELEASE_ID SEMVER=$SEMVER
