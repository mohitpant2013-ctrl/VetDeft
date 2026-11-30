# VetDeft 🐾

VetDeft is an Android-first veterinary practice and pet-parent app.

## Current milestone: 0.2-alpha — profile and workspace foundation
- Java + XML Android application with a blue/white Material UI
- Veterinarian and pet-parent role selection
- Role-specific local profile setup
- Separate veterinarian and pet-parent dashboard layouts
- Profile saved locally on the device with Android SharedPreferences
- Android 7.0+ (API 24)
- GitHub Actions cloud APK build

## Current limitations
- Profiles are local-only; account authentication and cloud sync are not connected.
- Customer, pet, appointment, medical-record and social modules are still under development.
- The AI assistant is a labelled placeholder. No diagnosis or prescribing feature is active.
- Do not enter real patient records until authentication, access control, backups and privacy protections are implemented.

## Build
Push to `main` or run **Actions → Build VetDeft APK → Run workflow**.
Download the `VetDeft-0.2-alpha-debug` artifact from the completed run.

## Product rules
- Only veterinarians create and manage appointments.
- Customers can discover and follow public veterinarian profiles.
- AI features must be educational/administrative support, not autonomous diagnosis or prescribing.
- Clinical decisions remain with the veterinarian.
- Secrets and AI provider keys must never be embedded in the APK.

## Planned milestones
Secure authentication and roles, practice setup, customers and pets, appointment workflow, medical records, public profiles/follows, safe AI assistant, notifications and sync, security and release testing.
