---
name: android-toss-app
description: Use when changing Android app code, architecture, Compose UI, ViewModel, UseCase, Repository, DI, networking, tests, or project documentation for the Toss test Android app.
---

# Android Toss App Skill

Use this skill for Android app work in this repository.

## Required Checks

- Read `AGENTS.md` first.
- For Android code changes, follow `.agents/rules/android-architecture.md`.
- For tests, verification, commits, and reporting, follow `.agents/rules/workflow.md`.
- For multi-file feature work, use `.agents/docs/plans/*.md`.
- For structural decisions, write `.agents/docs/decisions/*.md`.

## Boundaries

- App code belongs under `app/`.
- Agent docs, rules, and skills belong under `.agents/`.
- `TossApiService` and DTOs belong in `data/remote` and `data/model`.
- Shared network setup belongs in `core/network`.
