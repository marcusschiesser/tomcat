<%@ page contentType="text/plain; charset=UTF-8" %>
scheme=<%= request.getScheme() %>
secure=<%= request.isSecure() %>
serverName=<%= request.getServerName() %>
serverPort=<%= request.getServerPort() %>
requestURI=<%= request.getRequestURI() %>
requestURL=<%= request.getRequestURL().toString() %>
remoteAddr=<%= request.getRemoteAddr() %>
host=<%= request.getHeader("Host") %>
