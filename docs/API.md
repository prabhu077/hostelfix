# API Contract (fix this first — 30 min, full team)
Base URL: `http://localhost:8080/api`

| Method | Endpoint | Work | Owner |
|---|---|---|---|
| GET | /complaints?search=&status=&priority=&category= | List + search + filter | Member 3 |
| POST | /complaints | Add complaint | Member 3 |
| PUT | /complaints/{id} | Edit complaint | Member 3 |
| DELETE | /complaints/{id} | Delete complaint | Member 3 |
| PATCH | /complaints/{id}/assign | Assign technician | Member 4 |
| PATCH | /complaints/{id}/status | Change status | Member 4 |
| GET/POST | /technicians | Technician list/add | Member 4 |
| GET | /dashboard | Dashboard counts | Member 4 |

Complaint JSON:
```json
{ "studentName": "Arun", "roomNo": "A-101", "category": "PLUMBING",
  "description": "Bathroom tap leaking", "priority": "HIGH" }
```
Categories: PLUMBING, ELECTRICAL, CLEANING, FURNITURE, INTERNET, OTHER
Priority: LOW, MEDIUM, HIGH · Status: PENDING, ASSIGNED, IN_PROGRESS, RESOLVED
