# Security Report

This folder contains the current validated security findings for the local Apache httpd to Tomcat test chain, along with the minimal configuration and reproduction steps for each finding.

## Findings

1. High: [URI Rejection Bypass](./finding-1-uri-rejection-bypass/README.md)
   Apache normalizes encoded dot-segment request targets before forwarding them, which defeats Tomcat's `rejectSuspiciousURIs="true"` enforcement for those raw request forms.

2. Medium: [Absolute-Form Authority Override](./finding-2-absolute-form-authority/README.md)
   Apache accepts absolute-form request targets and forwards authority data that Tomcat then exposes to the application, even when it differs from the `Host` header.

## Layout

- [finding-1-uri-rejection-bypass](./finding-1-uri-rejection-bypass/README.md): minimal configs and commands for the URI rejection bypass
- [finding-2-absolute-form-authority](./finding-2-absolute-form-authority/README.md): minimal configs and commands for authority override through absolute-form requests
