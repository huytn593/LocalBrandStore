# Testing Workspace

Thu muc `testing/` chua toan bo cong cu va kich ban kiem thu tu dong cua du an.

## Cong cu

- `Vitest`: unit test nhanh cho cac utility/module ben `frontend/src`.
- `Newman`: chay API regression tu Postman collection.
- `Playwright`: E2E test cho luong dang nhap, gio hang, admin.

## Cai dat

```powershell
npm install --prefix testing
```

Neu thu muc nay duoc copy hoac giai nen ma khong co `node_modules`, `reports` hoac `results` do dang bi `.gitignore`, do la binh thuong. Chay `npm install --prefix testing`, sau do chay lai test thi Playwright/Vitest/Newman se tu tao cac thu muc can thiet.

## Cach chay

```powershell
npm run test:unit --prefix testing
npm run test:api --prefix testing
npm run test:e2e --prefix testing
npm run test:e2e:report --prefix testing
```

## Yeu cau truoc khi chay

- `Vitest`: khong can server.
- `Newman`: backend phai chay tai `http://localhost:8080`.
- `Playwright`: se tu khoi dong backend va frontend trong luc test.
- Report Playwright duoc ghi vao `testing/reports/playwright/index.html`.
