$root = Split-Path -Parent $PSScriptRoot
$mvnw = Join-Path $root "mvnw.cmd"

$services = @(
    @{ Name = "wealth-auth-service"; Port = 8081 },
    @{ Name = "wealth-customer-service"; Port = 8082 },
    @{ Name = "wealth-product-service"; Port = 8083 },
    @{ Name = "wealth-portfolio-service"; Port = 8084 },
    @{ Name = "wealth-notification-service"; Port = 8085 },
    @{ Name = "wealth-gateway"; Port = 8080 }
)

foreach ($service in $services) {
    $command = "Set-Location '$root'; & '$mvnw' -pl $($service.Name) -am spring-boot:run '-Dspring-boot.run.profiles=cloud'"
    Start-Process powershell -ArgumentList "-NoExit", "-Command", $command | Out-Null
}

Write-Host "All cloud-profile services are starting in separate PowerShell windows."
Write-Host "Gateway: http://localhost:8080"
Write-Host "Nacos:   http://localhost:8848/nacos"
Write-Host "Zipkin:  http://localhost:9411"
