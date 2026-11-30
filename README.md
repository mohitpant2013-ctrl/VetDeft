# VetDeft 🐾

VetDeft is an Android-first veterinary practice and pet-parent app.

## Current milestone: 0.3-alpha — local workflow build
- Java + XML Android application with a refreshed blue/white Material dashboard.
- Veterinarian and pet-parent role selection and editable local profiles.
- Profile phone field and native Call action using Android's dialler (no calls are placed automatically).
- Veterinarians can create and view local appointments.
- Veterinarians can add and view customer entries.
- Pet parents can add and view pet entries.
- Local SQLite storage persists appointment/customer/pet entries across app restarts.
- Android 7.0+ (API 24); APK built by GitHub Actions.

## Important limitations
- This is a local alpha: no sign-in, cloud sync, multi-device sharing, notifications, or remote veterinarian directory.
- Appointment date/time is currently entered as text; status editing, rescheduling and deletion are not implemented yet.
- Customer/pet entries are basic local records, not a complete medical record system.
- The phone field is a manually entered contact number. The Call button opens the Android dialler for user confirmation.
- The AI assistant remains a placeholder. No diagnosis or prescribing feature is active.
- Do not enter real patient records until authentication, access control, backups and privacy protections are implemented and reviewed.

## Build
Push to main or run Actions → Build VetDeft APK → Run workflow.
Download the VetDeft-0.3-alpha-debug artifact from a completed run and unzip it to get app-debug.apk.

## Product rules
- Only veterinarians create and manage appointments.
- Customers can discover and follow public veterinarian profiles (not implemented in this alpha).
- AI features must be educational/administrative support, not autonomous diagnosis or prescribing.
- Clinical decisions remain with the veterinarian.
- Secrets and AI provider keys must never be embedded in the APK.

## Next milestones
Appointment status/rescheduling, richer customer and pet profiles, medical records, public profiles/follows, secure authentication, sync, notifications, safe AI assistant, security testing and release.
