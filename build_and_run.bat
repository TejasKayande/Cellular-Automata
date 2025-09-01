
@echo off
setlocal

cd /D "%~dp0"

if not exist "bin" (mkdir bin)

pushd bin

call javac -d . ../src\*.java

if errorlevel 1 (
    echo Compilation failed!
    popd
    exit /b 1
)

call java Main

popd
endlocal
