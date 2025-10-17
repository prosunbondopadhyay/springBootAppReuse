@ECHO OFF
@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

SETLOCAL

SET MAVEN_PROJECTBASEDIR=%~dp0
SET WRAPPER_JAR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar
SET WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

IF NOT EXIST "%WRAPPER_JAR%" (
  ECHO Wrapper jar not found: %WRAPPER_JAR%
  ECHO Please run the project once on a machine with Maven installed to download it.
  EXIT /B 1
)

SET JAVA_EXECUTABLE=java
IF DEFINED JAVA_HOME (
  SET JAVA_EXECUTABLE=%JAVA_HOME%\bin\java.exe
)

"%JAVA_EXECUTABLE%" ^
  -Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR% ^
  -classpath "%WRAPPER_JAR%" ^
  %WRAPPER_LAUNCHER% %*

ENDLOCAL
