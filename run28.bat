@echo off
set JAVA_HOME=D:\packages\jdk\jdk-28
set PATH=D:\packages\jdk\jdk-28\bin;%PATH%
.\mvnw.cmd verify otr4j:htmlreport exec:exec -e