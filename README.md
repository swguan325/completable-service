# completable-service (Java / Spring Boot)

## 執行

1. 需要 JDK 17+ 跟 Maven
2. 啟動專案：
   ```bash
   mvn spring-boot:run
   ```
3. 測 `/login`：
   ```bash
   curl -X POST http://localhost:8080/login              -H "Content-Type: application/json"              -d '{"userId":"user123","password":"pw123"}'
   ```

成功回應範例：
```json
{
  "token": "token-user123-1500998942300",
  "dashboard": {
    "username": "Bruce",
    "balance": 12345.67,
    "cards": [
      { "number": "****-****-****-1234", "brand": "VISA" },
      { "number": "****-****-****-5678", "brand": "Mastercard" }
    ]
  }
}
```

## 重點

- `DashboardService` 使用 `CompletableFuture` + 客製 thread pool (`dashboardExecutor`)
  來同時呼叫下游服務。
  - 信用卡清單 (card service)...Sleep:1500ms
  - 帳戶餘額 (account service)...Sleep:1200ms
  - 使用者名稱 (DB via repo)...Sleep:1000ms