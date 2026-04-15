# Local Brand Online Store

Ung dung thuong mai dien tu full-stack voi Spring Boot cho backend va React/Vite cho frontend.

## Cau truc moi

```text
LocalBrandOnlineStore/
|- backend/   # API Spring Boot, Maven wrapper, uploads, Dockerfile
|- frontend/  # ung dung React/Vite
|- testing/   # Playwright, Vitest, Newman va cac kich ban test
|- package.json
`- README.md
```

## Hai cong cu kiem thu moi da duoc them

1. `Vitest`: unit test nhanh cho cac utility/module frontend.
2. `Newman`: chay API regression test tu Postman collection.

`Playwright` duoc giu lai va chuyen vao `testing/e2e/` de tach rieng khu E2E.

## Cach cai dat

```powershell
npm install --prefix frontend
npm install --prefix testing
```

Neu ban moi clone/giai nen source va chua co cac thu muc bi `.gitignore` bo qua nhu `frontend/node_modules`, `testing/node_modules`, `testing/reports` hay `testing/results`, chi can chay 2 lenh `npm install` o tren. Cac thu muc con thieu se duoc tao lai tu dong khi cai dependencies va chay test.

## Cach chay du an

### Backend

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

### Frontend

```powershell
npm run dev --prefix frontend
```

## Cach chay kiem thu

### Unit test voi Vitest

```powershell
npm run test:unit --prefix testing
```

### API test voi Newman

Backend can dang chay truoc tai `http://localhost:8080`.

```powershell
npm run test:api --prefix testing
```

### E2E test voi Playwright

Playwright se tu khoi dong backend va frontend phuc vu test.

```powershell
npm run test:e2e --prefix testing
```

Mo report HTML sau khi chay:

```powershell
npm --prefix testing run test:e2e:report
```

Hoac tu root:

```powershell
npm run test:e2e:report
```

Report dang nam tai `testing/reports/playwright/index.html`.

## Shortcut tu root

```powershell
npm run backend:dev
npm run frontend:dev
npm run test:unit
npm run test:api
npm run test:e2e
npm run test:e2e:report
npm run zip:source
```
