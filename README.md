# Tiny Diff Java Challenge

## Goal
Implement support for a new `displayName` field on `User` with **tiny, intentional changes**.

## Task
Add support for `displayName`.

Rules:
- `displayName` should be used only in **user-facing output**.
- Internal logic must continue using `name`.
- Keep the diff as small as possible.
- Do not solve this with a broad rename or a large refactor.

## Diff constraint
Use the IntelliJ plugin `DiffLinesCounter` to monitor your change size:
- Plugin: https://plugins.jetbrains.com/plugin/22879-difflinescounter
- Every commit must stay **below 50 changed lines**.

## Candidate guidance
A blind rename is not the correct solution.
The old field and the new field do not mean the same thing.

## Expected behavior
For this code:

```java
User user = new User("internal_jdoe", "John Doe");
user.setDisplayName("Johnny");
```

Expected outcomes:
- profile card title -> `Johnny`
- welcome message -> `Welcome, Johnny!`
- audit log -> `Created user John Doe`
- search key -> `internal_jdoe:john_doe`

If `displayName` is not set, user-facing output should fall back to `name`.

## Running the tests
```bash
mvn test
```

## Suggested commit strategy
1. Add `displayName` support on `User`.
2. Update only the truly user-facing call sites.
3. Run tests and commit while staying below the diff limit.
