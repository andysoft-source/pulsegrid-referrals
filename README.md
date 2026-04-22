# PulseGrid PG03

Small referral intake system for the PG03 assessment.

## What is included

- React + TypeScript frontend
- Kotlin + Spring Boot backend
- Docker Compose setup
- Clean referral creation flow with basic validation

## Run locally

```bash
docker compose up --build
```

- Frontend: http://localhost:3000
- Backend: http://localhost:8080
- Health: http://localhost:8080/health

## Local dev

If you want to run the apps separately:

- Frontend: `cd frontend && npm install && npm run dev`
- Backend: `cd backend && mvn spring-boot:run`

The Vite dev server proxies `/api` to `http://localhost:8080`.

## Tests

- Backend tests: `mvn test` from `backend/`

## Approach

- The login screen is a lightweight gate, not real authentication.
- The dashboard focuses on referral creation.
- The backend keeps referral handling simple and realistic.
- The system uses an in-memory store because persistence is not required by the brief.
- The UI uses a dark clinical palette with glassy cards to feel more like a healthcare operations tool than a generic form app.
- The in-memory store starts with a couple of sample referrals so the dashboard feels alive on first load.
- The dashboard shows the current referral list and the last sync time so the app feels operational during demos.
- The dashboard also summarizes total, urgent, and routine referrals for a quick operational snapshot.
- Success and error messages are exposed with accessible live regions in the UI.

## Referral shape

The referral payload is intentionally close to a practical healthcare intake model:

- `id`
- `patientName`
- `dateOfBirth`
- `reason`
- `priority`
- `status`
- `createdAt`

## API

- `POST /referrals` creates a referral
- `GET /referrals` returns the current in-memory list

### Example request

```bash
curl -X POST http://localhost:8080/referrals \
  -H "Content-Type: application/json" \
  -d '{
    "patientName": "Emily Carter",
    "dateOfBirth": "1987-05-14",
    "reason": "Specialist consultation for persistent knee pain.",
    "priority": "MEDIUM"
  }'
```

### Example response

```json
{
  "message": "Referral created successfully",
  "referral": {
    "id": "ref_123",
    "patientName": "Emily Carter",
    "dateOfBirth": "1987-05-14",
    "reason": "Specialist consultation for persistent knee pain.",
    "priority": "MEDIUM",
    "status": "CREATED",
    "createdAt": "2026-04-22T00:00:00Z"
  }
}
```

Priority uses:

- `LOW`
- `MEDIUM`
- `HIGH`

## User flow

1. Open the login page.
2. Submit the sample credentials.
3. Land on the dashboard.
4. Fill in a referral.
5. Submit to `POST /referrals`.
6. See the new item appear in the recent referral list.

## Assumptions

- No real authentication is required.
- Persistent storage is optional.
- The referral data only needs to be consistent and realistic, not fully FHIR-compliant.
