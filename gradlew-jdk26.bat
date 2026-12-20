@echo off
setlocal
set "JAVA_HOME=C:\Users\tadok\.jdks\openjdk-26.0.2.1"
set "PATH=%JAVA_HOME%\bin;%PATH%"
set "JAVA_OPTS=--enable-native-access=ALL-UNNAMED %JAVA_OPTS%"
call "%~dp0gradlew.bat" %*
set "GRADLE_EXIT=%ERRORLEVEL%"
endlocal & exit /b %GRADLE_EXIT%
