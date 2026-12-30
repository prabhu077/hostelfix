# HostelFix — Hostel Complaint & Maintenance Tracker

One-night, 4-member college project. React + Vite frontend, Java Spring Boot backend.

## Problem statement
In college hostels, students report maintenance problems such as water leakage, fan failure, electrical faults, and cleaning issues verbally or through registers. Complaints are often missed, duplicated, or delayed because there is no proper tracking system. HostelFix is a web application where students can raise complaints with category and priority, the warden can assign them to technicians, and technicians can update the work status. A dashboard shows pending, in-progress, resolved, and high-priority complaints, helping the hostel administration resolve issues faster and transparently.

## Features
- Raise, edit, delete complaints
- Search by room/problem; filter by status, priority, category
- Warden assigns technician; technician starts and resolves work
- Status flow: PENDING → ASSIGNED → IN_PROGRESS → RESOLVED
- Dashboard counts; duplicate-complaint and invalid-status checks
- Role switcher: Student / Warden / Technician (demo login replacement)

## Run it (fastest way — no database setup)
Backend uses an H2 file database by default, with seed data loaded automatically.

Terminal 1:
```bash
cd backend
mvn spring-boot:run
```
Terminal 2:
```bash
cd frontend
npm install
npm run dev
```
Open http://localhost:5173

## Run with MySQL instead
Create database `hostelfix`, set DB_USERNAME / DB_PASSWORD if needed, then:
```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```
Schema and seed SQL are in `database/`.

## Folder map
- `frontend/` React UI (Member 1 + 2)
- `backend/` Spring Boot APIs (Member 3 + 4)
- `database/` MySQL schema + seed
- `docs/` API contract, team tasks, workflow pipeline, demo script
- `.github/workflows/ci.yml` automatic build check on every push/PR
