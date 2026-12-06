# Secure Access-Review Application

A full-stack identity-governance application that lets authorized reviewers certify or revoke user access across systems. Built with a Spring Boot REST API, a React + TypeScript frontend, and PostgreSQL, secured end-to-end with OIDC authentication and role-based access control (RBAC), and backed by an immutable audit trail.

## What it does

Reviewers log in through an OIDC identity provider, see every user's access across systems, and certify or revoke each grant. Every decision is authenticated, authorized by role, and permanently logged for compliance. This mirrors the access-certification workflow used in enterprise identity governance.

## Screenshots

**Authentication gate — the app requires login:**

![Login gate](frontend/screenshots/login-gate.png)

**OIDC login via Auth0 (industry-standard identity provider):**

![Auth0 login](frontend/screenshots/auth0-login.png)

**Authenticated reviewer certifying and revoking access:**

![Working app](frontend/screenshots/app-logged-in.png)

**RBAC enforced at the backend — unauthenticated API requests are rejected with 401:**

![API returns 401 without a token](frontend/screenshots/api-401.png)

**Role-based access control configured in Auth0 (reviewer role with review:access permission):**

![Auth0 RBAC](frontend/screenshots/auth0-rbac.png)

## Architecture

```
Reviewer (browser)
      |  1. log in
      v
Auth0 (OIDC)  --- issues signed JWT with the review:access permission
      |  2. token returned
      v
React + TypeScript frontend
      |  3. API call with Bearer token
      v
Spring Boot REST API
      |  - validates the JWT (signature, issuer, audience)
      |  - enforces RBAC: requires SCOPE_review:access
      v
PostgreSQL  ----  access records
Audit trail  ---  every certify/revoke decision logged
```

## Security design

- **Authentication (OIDC):** users authenticate against Auth0; the app never handles passwords. Auth0 issues a signed JWT.
- **Authorization (RBAC):** the backend validates the JWT and requires the `review:access` permission before allowing any certify or revoke action. Requests without a valid token are rejected with 401; valid tokens lacking the permission are rejected with 403.
- **Least privilege:** the `reviewer` role carries only the single `review:access` permission needed for the task.
- **Audit trail:** every access decision is written to an immutable log with the record, action, actor, and timestamp, supporting compliance and investigation.
- **Secrets management:** the database password is externalized from committed configuration via an environment variable.
- **CORS:** configured centrally in the security filter chain, with preflight requests permitted explicitly.

## STRIDE threat model

| Threat | Risk | Mitigation in this app |
|---|---|---|
| **Spoofing** (pretending to be another user) | Someone accesses the review tool as a reviewer they are not | OIDC authentication via Auth0; every request requires a valid signed JWT |
| **Tampering** (altering data in transit or at rest) | Access decisions or records are modified illegitimately | JWT signature validation; all writes go through the authenticated, authorized API |
| **Repudiation** (denying an action was taken) | A reviewer denies revoking access | Immutable audit trail logs the actor, action, and timestamp of every decision |
| **Information disclosure** (exposing data) | Access records leak to unauthorized parties | API rejects unauthenticated requests (401); CORS restricts origins; secrets kept out of version control |
| **Denial of service** | API overwhelmed | Out of scope for this demo; noted as a production hardening step (rate limiting, WAF) |
| **Elevation of privilege** (gaining unauthorized rights) | A non-reviewer performs reviews | RBAC: the backend requires the `review:access` permission; least-privilege role design |

## Tech stack

- **Backend:** Java 21, Spring Boot, Spring Security (OAuth2 resource server), Spring Data JPA
- **Frontend:** React, TypeScript, Vite, Auth0 React SDK
- **Database:** PostgreSQL (containerized with Docker)
- **Identity:** Auth0 (OIDC, RBAC)

## How to run

Prerequisites: Java 21, Node.js, Docker, and an Auth0 tenant configured with an API and a `reviewer` role.

```
# 1. Start the database
docker start access-review-db

# 2. Start the backend (from the project root)
./gradlew bootRun     # or run AccessReviewApplication from your IDE

# 3. Start the frontend
cd frontend
npm install
npm run dev
```

Set the Auth0 domain, client ID, and audience in `frontend/src/main.tsx`, and the issuer-uri and audience in `src/main/resources/application.properties`.

## What I'd do differently / next steps

- Add an automated security-scanning pipeline (SAST, dependency, and secret scanning) in CI.
- Use Keycloak (self-hosted) as an alternative OIDC provider for a fully self-contained enterprise deployment.
- Add rate limiting and request throttling to address denial-of-service risk.
- Expand RBAC with additional roles (e.g., read-only auditor vs. reviewer) and finer-grained permissions.
- Move secrets to a managed secrets store rather than environment variables.

## Development approach

Built with Spring Boot, React, and Auth0. I used AI coding assistants (GitHub Copilot, Claude) to accelerate development and work through integration challenges, reviewing and understanding every line so I can defend the architecture and security trade-offs. Debugging the OIDC, RBAC, and CORS integration end-to-end deepened my understanding of how authentication and authorization actually work in a real application.
