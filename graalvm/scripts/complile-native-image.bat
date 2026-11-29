@echo off
if not exist "..\native-image\target\classes" mkdir "..\native-image\target\classes"

javac ^
-d ..\native-image\target\classes ^
..\native-image\src\main\java\ru\kuznetsoviv\graalvm\inative\*.java
if errorlevel 1 exit /b %errorlevel%

call native-image.cmd ^
    -cp "..\native-image\target\classes;..\native-image\src\main\resources" ^
    ru.kuznetsoviv.graalvm.inative.Main ^
    -o ..\native-image\target\native-image-demo
if errorlevel 1 exit /b %errorlevel%

..\native-image\target\native-image-demo.exe

