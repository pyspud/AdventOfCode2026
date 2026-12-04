@ECHO off
SET JAVA_HOME=D:\packages\jdk\jdk-28
SET PATH=D:\packages\jdk\jdk-28\bin;%PATH%
CALL .\mvnw.cmd verify
IF  errorlevel 1 (
    CALL .\mvnw.cmd otr4j:htmlreport
) ELSE (
    CALL .\mvnw.cmd otr4j:htmlreport exec:exec
)
