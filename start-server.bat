@echo off
echo Starting Spring Boot Application...
echo.
echo IMPORTANT: DO NOT CLOSE THIS WINDOW!
echo The server needs to keep running for the APIs to work.
echo.
echo Once you see "Started EcommerceApplication" message, 
echo you can access the API at: http://localhost:8080/api
echo.
echo Press Ctrl+C to stop the server when you're done.
echo.

set JAVA_HOME=C:\Users\Abdul Basith\.jdk\jdk-17.0.16
set PATH=%JAVA_HOME%\bin;%PATH%

cd /d "C:\Users\Abdul Basith\Desktop\JavaPro"
"C:\Users\Abdul Basith\.maven\maven-3.9.12\bin\mvn.cmd" spring-boot:run

pause
