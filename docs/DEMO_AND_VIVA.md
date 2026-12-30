# Demo Script (2 minutes) + Viva Points

## Demo flow
1. Student role: new complaint add pannunga (Room A-102, PLUMBING, HIGH)
2. Dashboard-la Pending + High Priority count increase aaguradha kaatunga
3. Same room + same category marubadiyum add panni duplicate error kaatunga
4. Warden role: technician assign pannunga → status ASSIGNED
5. Technician role: Start Work → IN_PROGRESS, Mark Resolved → RESOLVED
6. Dashboard resolved count update aaguradha kaatunga
7. Search-la room number type panni complaint kandupidinga

## Viva answers
- Architecture: React frontend → REST APIs → Spring Boot service layer → JPA → database
- Why status flow? Complaint life-cycle clear-a track panna; invalid jump block pannuvom
- Duplicate check: same room + category open complaint irundha 409 Conflict
- Edge cases: empty form validation, resolved complaint edit/assign block,
  technician illama IN_PROGRESS block, complaint not found 404
- Future scope: real login (JWT), image upload, SMS/email notification, reports
