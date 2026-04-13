# Finding 2: Absolute-Form Authority Override

Severity: Medium

## Goal

Show that Apache accepts absolute-form request targets and forwards them so that Tomcat exposes the authority from the request target to the application, even when the `Host` header says something else.

## Components

- Tomcat on `127.0.0.1:18080`
- Apache httpd on `127.0.0.1:28080`
- a diagnostic endpoint that prints request metadata

## Files in this folder

- [tomcat-server.xml](./tomcat-server.xml)
- [apache-httpd.conf](./apache-httpd.conf)
- [meta.jsp](./meta.jsp)

## Minimal app layout

Create a ROOT webapp with `meta.jsp` from [meta.jsp](./meta.jsp).

## Reproduction

Send an absolute-form request target with a different authority than the `Host` header:

```sh
printf 'GET http://attacker.test/meta.jsp HTTP/1.1\r\nHost: good.example\r\n\r\n' | nc 127.0.0.1 28080
```

Expected result:

- the backend-visible authority should remain aligned with the validated host policy
- `serverName` should remain `good.example` or another server-side configured canonical host
- `requestURL` should not switch to `http://attacker.test/meta.jsp`
- `host` should not be rewritten from the absolute-form authority

Observed in the live testbed:

```text
serverName=attacker.test
serverPort=80
requestURL=http://attacker.test/meta.jsp
host=attacker.test
```

## Additional verified variant

```sh
printf 'GET http://127.0.0.1:18080/meta.jsp HTTP/1.1\r\nHost: good.example\r\n\r\n' | nc 127.0.0.1 28080
```

Expected result:

- the backend-visible authority should remain aligned with `Host: good.example` or with a server-side configured canonical host
- backend-private authority `127.0.0.1:18080` should not become the application-visible request authority
- `requestURL` should not expose the backend listener address

Observed:

```text
serverName=127.0.0.1
serverPort=18080
requestURL=http://127.0.0.1:18080/meta.jsp
host=127.0.0.1:18080
```

## Why this matters

Applications behind Apache may consume attacker-controlled or backend-private authority data from servlet request metadata, which can affect redirect generation, callback URLs, password-reset links, logging, and host-based security logic.
