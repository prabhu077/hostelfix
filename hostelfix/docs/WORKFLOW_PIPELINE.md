# Organised Working Pipeline

## 1. Branch per member (main-la direct-a work pannaadhinga)
```bash
git checkout -b feature/frontend-ui          # Member 1
git checkout -b feature/frontend-integration # Member 2
git checkout -b feature/complaint-crud       # Member 3
git checkout -b feature/status-dashboard-db  # Member 4
```

## 2. Small commits, clear message
```bash
git add .
git commit -m "feat: add complaint form"
git push origin feature/frontend-ui
```
Commit types: feat (new), fix (bug), docs, style, refactor.

## 3. Pull Request → review → merge
- GitHub-la PR create pannunga, innoru member review pannatum
- `.github/workflows/ci.yml` automatic-a frontend build + backend test run pannum
- CI green + review okay-na mattum `main`-la merge pannunga

## 4. Integration checkpoints (tonight)
- Checkpoint 1 (1 hour): backend start aagudha, seed data varudha
- Checkpoint 2 (3 hours): frontend list backend data kaatudha
- Checkpoint 3 (4 hours): full demo flow — add → assign → start → resolve → dashboard
- Checkpoint 4 (final): fresh clone-la run aagudha-nu test, demo data ready

## 5. Rules
- API contract (docs/API.md) maathina, team-ku sollitu maathunga
- Vera member file-a touch panna munnadi avanga kitta kelunga
- `.env`, passwords, `node_modules`, `target/` commit pannaadhinga (.gitignore ready)
- Bug vandha: error message + step sollunga, guess pannaadhinga
