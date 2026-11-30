# VetDeft Firebase security foundation

This repository includes a **draft Firestore ruleset** in `firestore.rules`.
It is not deployed and has not yet been emulator-tested. Do not connect production
patient data until the rules have passed Firebase Emulator Suite tests and a
veterinary-practice privacy review.

## Intended account and organization model

- New self-service accounts start as `customer`; clients cannot promote themselves.
- A veterinarian's practice role is granted by a practice administrator after
  the practice verifies the veterinarian outside the app.
- A practice is an organization. Its members live at
  `organizations/{orgId}/members/{uid}`.
- Organization creation and its first `practice_admin` membership must be one
  atomic Firestore batch.
- Customer, pet, appointment, medical-record and prescription documents are
  scoped under an organization.
- Appointment creation and updates are restricted to `veterinarian` members only; practice administrators cannot create appointments unless they also hold a veterinarian role.
  Customer accounts can read their own appointment but cannot create or edit it.
- Clinical records are not hard-deleted; archive/retention workflows must be
  implemented before production use.
- Audit logs are server-write-only. AI provider keys must remain on a backend,
  never in the Android application.

## Required validation before production

1. Add Firebase Authentication to the Android app.
2. Deploy rules only to a dedicated development Firebase project first.
3. Add Firebase Emulator Suite tests for owner onboarding, role escalation,
   cross-organization reads, customer isolation, appointment creation and
   clinical-record access.
4. Verify vet credentials and practice invitations in a trusted backend.
5. Add retention, export, backup, consent and incident-response procedures.
6. Only then connect real customer or patient information.

The Android app currently stores only a basic profile locally. These rules are
a backend security starting point, not proof that cloud security is active.
