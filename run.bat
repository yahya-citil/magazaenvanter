@echo off
chcp 65001 >nul
echo ========================================
echo   Ürün Yönetim Sistemi
echo ========================================
echo.

SET MAVEN_REPO=%USERPROFILE%\.m2\repository\org\openjfx
SET FX_VERSION=21.0.1

SET MODULE_PATH=%MAVEN_REPO%\javafx-base\%FX_VERSION%\javafx-base-%FX_VERSION%-win.jar
SET MODULE_PATH=%MODULE_PATH%;%MAVEN_REPO%\javafx-controls\%FX_VERSION%\javafx-controls-%FX_VERSION%-win.jar
SET MODULE_PATH=%MODULE_PATH%;%MAVEN_REPO%\javafx-graphics\%FX_VERSION%\javafx-graphics-%FX_VERSION%-win.jar
SET MODULE_PATH=%MODULE_PATH%;%MAVEN_REPO%\javafx-fxml\%FX_VERSION%\javafx-fxml-%FX_VERSION%-win.jar

if not exist "out" mkdir out

echo [1/2] Derleniyor...
javac --module-path "%MODULE_PATH%" --add-modules javafx.controls,javafx.fxml -encoding UTF-8 -d out src\datastructures\*.java src\models\*.java src\services\*.java src\ui\*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [HATA] Derleme basarisiz!
    pause
    exit /b 1
)

echo [2/2] Baslatiliyor...
echo.

java --module-path "%MODULE_PATH%" --add-modules javafx.controls,javafx.fxml -cp out ui.MainApp

pause
