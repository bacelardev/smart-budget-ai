$ErrorActionPreference = "Stop"

if (-not $env:OPENAI_API_KEY) {
    Write-Host "Defina OPENAI_API_KEY antes de iniciar a aplicação." -ForegroundColor Yellow
    exit 1
}

docker compose up -d
gradle bootRun
