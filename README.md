<<<<<<< HEAD
# DS-Final-Project-G9
Final Project for Data Structure of Group 9

---

## demo

簡單的 Spring Boot 範例，包含 Google Custom Search (CSE) 的呼叫範例。

### 如何執行

1. 設定 Google CSE（在 `src/main/resources/application.properties`）：

```
google.cse.enabled=true
google.cse.apiKey=YOUR_API_KEY
google.cse.cx=YOUR_CX_ID
```

2. 使用 Maven 打包並執行：

```powershell
mvn -DskipTests package
java -jar target\demo-0.0.1-SNAPSHOT.jar
```

### 注意事項
- 請不要將真實的 `application.properties` 推到公開的 GitHub，已將其加入 `.gitignore`。

>>>>>>> 8638f77 (Initial commit: demo project with Google CSE service)
