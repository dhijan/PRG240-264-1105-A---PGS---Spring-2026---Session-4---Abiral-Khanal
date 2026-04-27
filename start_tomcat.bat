@echo off
set "CATALINA_HOME=%~dp0src\main\apache-tomcat-10.1.52"
call "%CATALINA_HOME%\bin\catalina.bat" start
timeout /t 5 /nobreak >nul
start "" "http://localhost:8080/SpringMvcHelloWorld/hello"
