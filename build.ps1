$ErrorActionPreference = 'Stop'
$GradleVersion = '8.12'
$Root = Split-Path -Parent $MyInvocation.MyCommand.Path
$Cache = Join-Path $Root '.gradle-bootstrap'
$GradleHome = Join-Path $Cache "gradle-$GradleVersion"
$Zip = Join-Path $Cache "gradle-$GradleVersion-bin.zip"
$Gradle = Join-Path $GradleHome 'bin/gradle.bat'

Write-Host '== Proyect zzdarkking21: compilador ==' -ForegroundColor Cyan
$Java = Get-Command java -ErrorAction SilentlyContinue
if (-not $Java) { throw 'No encuentro Java. Instala Java 21 y vuelve a ejecutar este archivo.' }
$JavaVersion = (& java -version 2>&1 | Select-Object -First 1).ToString()
Write-Host "Java detectado: $JavaVersion"
if (-not (Test-Path $Gradle)) {
    New-Item -ItemType Directory -Force -Path $Cache | Out-Null
    Write-Host "Descargando Gradle $GradleVersion (solo la primera vez)..." -ForegroundColor Yellow
    Invoke-WebRequest "https://services.gradle.org/distributions/gradle-$GradleVersion-bin.zip" -OutFile $Zip
    Expand-Archive -Path $Zip -DestinationPath $Cache -Force
}
Write-Host 'Compilando el mod...' -ForegroundColor Cyan
Push-Location $Root
try { & $Gradle --no-daemon clean build; if ($LASTEXITCODE -ne 0) { throw "Gradle terminó con código $LASTEXITCODE" } }
finally { Pop-Location }
Write-Host "Compilación terminada. Busca el JAR en: $Root\build\libs" -ForegroundColor Green
