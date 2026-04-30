# Public Housing District Info

Java Spring Boot + React + MySQL 기반 공공데이터 API 목업 프로젝트입니다.

## 구조

- `backend/` : Spring Boot 백엔드
- `frontend/` : React + Vite 프론트엔드

## 실행

### 1. 백엔드

1. MySQL에 데이터베이스 생성
   - `public_housing_db`
2. `backend/src/main/resources/application.yml`에서 DB 설정 확인
3. `backend` 폴더에서 실행
   - `./mvnw spring-boot:run` 또는 `mvn spring-boot:run`

### 2. 프론트엔드

`frontend` 폴더에서 실행

```bash
npm install
npm run dev
```

## API 예시

- `GET /api/public-housing/districts?page=1&size=10`

## 공공데이터 연동

- `backend/src/main/java/com/example/publichousing/service/PublicDataService.java`에서 `public-data.api.url`과 `public-data.api.key`를 설정합니다.
- 실제 공공데이터 OpenAPI URL과 인증키로 교체하세요.
