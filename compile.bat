@echo off
chcp 65001 >nul
echo ========================================
echo   Ürün Yönetim Sistemi - Sadece Derleme
echo ========================================

REM JavaFX SDK yolunu buraya yazın
SET JAVAFX_PATH=C:\javafx-sdk-21\lib

REM Çıktı klasörünü oluştur
if not exist "out" mkdir out

echo.
echo Derleniyor...

REM Tüm Java dosyalarını derle
javac --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml -encoding UTF-8 -d out ^
    src\datastructures\*.java ^
    src\models\*.java ^
    src\services\*.java ^
    src\ui\*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [HATA] Derleme basarisiz!
    pause
    exit /b 1
)

echo.
echo [BASARILI] Derleme tamamlandi!
echo Calistirmak icin: run.bat
pause
