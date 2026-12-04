# MyCheva Rust REST API Reference

All endpoints below are mounted under `/api` (see `src/routes/api.rs`, `src/http/presenters.rs`, and `src/http/requests.rs`).

---

## 1. Headers, Formats & Error Payloads

### Request Headers
- `Accept: application/json`
- Protected endpoints: `Authorization: Bearer <token>`

### Value Conventions
- **Timestamps** (`created_at`, `updated_at`, `deadline`): RFC 3339 UTC string (e.g. `"2026-12-04T10:15:30Z"`).
- **Event date & time**: `date` is `"YYYY-MM-DD"`, `time` is `"HH:MM"`.
- **File URLs** (`profile_url`, `image_url`, `files[].url`): relative path `"/storage/..."` (prepend your API origin, e.g. `https://my-chevalier.sendiko.dev` + `"/storage/..."`).
- **Multipart array uploads** (`submissions` and `modules`): attach files using the field name **`files[]`** (up to 10 files, max 25 MB per file, 50 MB total per request).

### Standard Error Responses

- **`401 Unauthorized`** (missing, invalid, or expired Bearer token):
  ```json
  { "message": "Unauthenticated." }
  ```
- **`403 Forbidden`** (policy, RBAC, or division-scoping denial):
  ```json
  { "message": "Anda hanya dapat melihat pertemuan divisi Anda." }
  ```
- **`404 Not Found`** (missing model ID or unknown route):
    - Missing model route parameter returns `404` JSON `{ "message": "..." }`.
    - Unknown `/api/*` paths return `404` with an empty body.
- **`413 Payload Too Large`**:
    - Upload exceeded route limit (`10 MB` profile photo, `15 MB` announcements, `50 MB` assignments/submissions/modules).
- **`422 Unprocessable Entity`** (validation failure, invalid login credentials, or duplicate submission):
  ```json
  {
    "message": "The username field is required. (and 1 more error)",
    "errors": {
      "username": ["The username field is required."],
      "password": ["The password field is required."]
    }
  }
  ```

---

## 2. `Paginator<T>` Envelope

Returned directly by paginated `GET` endpoints (`users`, `events`, `attendances`, `roadmaps`, `forums`, and `forums/{forum}`'s `replies`):

```json
{
  "current_page": 1,
  "data": [],
  "first_page_url": "http://.../api/events?page=1",
  "from": 1,
  "last_page": 3,
  "last_page_url": "http://.../api/events?page=3",
  "links": [
    { "url": null, "label": "&laquo; Previous", "active": false },
    { "url": "http://.../api/events?page=1", "label": "1", "active": true }
  ],
  "next_page_url": "http://.../api/events?page=2",
  "path": "http://.../api/events",
  "per_page": 15,
  "prev_page_url": null,
  "to": 15,
  "total": 42
}
```

---

## 3. Shared DTO Schemas

### `AuthUser`
```json
{
  "id": 1,
  "username": "Sendiko",
  "full_name": "Sendiko",
  "email": "sendiko@chevalierlabsas.org",
  "nim": "607062330084",
  "faculty": "Fakultas Ilmu Terapan",
  "major": "D3 Rekayasa Perangkat Lunak Aplikasi",
  "profile_url": "/storage/photos/abc.png",
  "role_id": 1,
  "role_name": "Devs",
  "division_id": 6,
  "division_name": "ALL",
  "is_core": true,
  "is_mentor": false,
  "is_student": false
}
```

### `Menu`
```json
{
  "id": 1,
  "slug": "attendances",
  "name": "Presensi",
  "path": "/dashboard/attendances",
  "sort_order": 1
}
```

### `User`
```json
{
  "id": 2,
  "username": "raka",
  "full_name": "Raka Pratama",
  "email": "raka@chevalierlabsas.org",
  "nim": "607062400001",
  "faculty": "FIT",
  "major": "D3 RPLA",
  "profile_url": null,
  "role_id": 10,
  "role_name": "Student",
  "division_id": 4,
  "division_name": "Web Development",
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

### `Role`
```json
{
  "id": 1,
  "name": "Devs",
  "menu_ids": [1, 2, 3],
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

### `Division`
```json
{
  "id": 4,
  "name": "Web Development",
  "users_count": 12,
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```
*(Note: `users_count` is `null` on `GET /api/divisions/{id}` and `PUT /api/divisions/{id}`.)*

### `Event`
`event_type`: `"online" | "onsite"`
```json
{
  "id": 1,
  "division_id": 4,
  "division_name": "Web Development",
  "name": "Workshop Rust",
  "description": "Pengenalan Axum",
  "event_type": "onsite",
  "details": "FIT Lab 3",
  "date": "2026-12-20",
  "time": "19:00",
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

### `Attendance`
`status`: `"present" | "absent" | "excused" | "sick"`
```json
{
  "id": 1,
  "user_id": 2,
  "event_id": 1,
  "status": "present",
  "user": null,
  "event": null,
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```
*(When eager-loaded, `user` is `User` and `event` is `Event`.)*

### `Roadmap`
```json
{
  "id": 1,
  "division_id": 4,
  "division_name": "Web Development",
  "title": "Dasar Rust",
  "description": "Ownership & Borrowing",
  "sort_order": 1,
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

### `Announcement`
```json
{
  "id": 1,
  "user_id": 1,
  "title": "Rilis MyCheva",
  "content": "Selamat datang...",
  "image_url": "/storage/announcements/abc.png",
  "author": null,
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```
*(When eager-loaded, `author` is `User`.)*

### `Reply` & `Forum`
```json
// Reply
{
  "id": 1,
  "user_id": 2,
  "forum_id": 1,
  "content": "Balasan...",
  "author": null,
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}

// Forum
{
  "id": 1,
  "user_id": 2,
  "content": "Pertanyaan...",
  "author": null,
  "replies_count": 3,
  "replies": [],
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

### `File`
```json
{
  "id": 1,
  "original_name": "slides.pdf",
  "url": "/storage/modules/abc.pdf",
  "created_at": "2026-12-04T10:00:00Z"
}
```

### `Assignment` & `Submission`
```json
// Assignment
{
  "id": 1,
  "division_id": 4,
  "division_name": "Web Development",
  "title": "Tugas 1",
  "detail": "Markdown detail...",
  "deadline": "2026-12-25T12:00:00Z",
  "image_url": null,
  "submissions_count": 5,
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}

// Submission
{
  "id": 1,
  "user_id": 2,
  "assignment_id": 1,
  "content": "Jawaban...",
  "score": 95,
  "editable": false,
  "user": null,
  "files": [],
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

### `Module`
```json
{
  "id": 1,
  "division_id": 4,
  "division_name": "Web Development",
  "event_id": 1,
  "event_name": "Workshop Rust",
  "title": "Modul 1",
  "description": "Materi...",
  "starter_url": "https://github.com/...",
  "files": [],
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

### `AppVersion`
```json
{
  "id": 1,
  "ios_ver": "1.0.0",
  "android_ver": "1.0.0",
  "created_at": "2026-12-04T10:00:00Z",
  "updated_at": "2026-12-04T10:00:00Z"
}
```

---

## 4. Endpoints

### Public & Authentication
| Method | Path | Request | Success Response |
| --- | --- | --- | --- |
| `GET` | `/api/health` | — | `200` `{ "status": "ok", "app": "MyCheva", "version": "0.1.5" }` |
| `POST` | `/api/auth/register` | JSON `{ username, full_name, email, password, password_confirmation, nim?, faculty?, major?, division_id?, fcm_token? }` | `201` `{ "token": "<plain>", "user": AuthUser, "menus": Menu[] }` |
| `POST` | `/api/auth/login` | JSON `{ username, password, device_name?, fcm_token? }` (`username` accepts username or email) | `200` `{ "token": "<plain>", "user": AuthUser, "menus": Menu[] }` |
| `POST` | `/api/auth/logout` | Bearer auth | `204` *(empty)* |
| `GET` | `/api/auth/me` | Bearer auth | `200` `{ "user": AuthUser, "menus": Menu[] }` |
| `GET` | `/api/menus` | Bearer auth | `200` `{ "data": Menu[] }` |

### Profile & FCM Tokens
| Method | Path | Request | Success Response |
| --- | --- | --- | --- |
| `PUT` | `/api/profile` | JSON `{ username, full_name, email, nim?, faculty?, major?, division_id? }` | `200` `{ "user": AuthUser }` |
| `PUT` | `/api/profile/password` | JSON `{ current_password, password, password_confirmation }` | `204` *(empty)* |
| `POST` | `/api/profile/photo` | Multipart `photo` (image ≤ 5 MB) | `200` `{ "profile_url": "/storage/...", "user": AuthUser }` |
| `POST` | `/api/fcm-tokens` | JSON `{ fcm_token }` | `201` `{ "data": { id, user_id, fcm_token, created_at, updated_at } }` |
| `DELETE` | `/api/fcm-tokens` | JSON `{ fcm_token }` | `204` *(empty)* |

### Users, Roles, Divisions & App Versions
| Method | Path | Request / Query | Success Response |
| --- | --- | --- | --- |
| `GET` | `/api/users` | Query: `students?`, `division_id?`, `search?`, `per_page?` | `200` `Paginator<User>` |
| `GET` | `/api/users/{user}` | — | `200` `{ "data": User }` |
| `POST` | `/api/users` | JSON `{ username, full_name, email, role_id, password, password_confirmation, nim?, faculty?, major?, division_id? }` | `201` `{ "data": User }` |
| `PUT` | `/api/users/{user}` | JSON `{ username, full_name, email, role_id, password?, password_confirmation?, nim?, faculty?, major?, division_id? }` | `200` `{ "data": User }` |
| `DELETE` | `/api/users/{user}` | — | `204` *(empty)* |
| `GET` | `/api/roles` | — | `200` `{ "data": Role[] }` |
| `GET` | `/api/roles/{role}` | — | `200` `{ "data": Role }` |
| `POST` | `/api/roles` | JSON `{ name, menu_ids?: number[] }` | `201` `{ "data": Role }` |
| `PUT` | `/api/roles/{role}` | JSON `{ name, menu_ids?: number[] }` | `200` `{ "data": Role }` |
| `DELETE` | `/api/roles/{role}` | — | `204` *(empty)* |
| `GET` | `/api/divisions` | — | `200` `{ "data": Division[] }` |
| `GET` | `/api/divisions/{division}` | — | `200` `{ "data": Division, "users": User[] }` |
| `POST` | `/api/divisions` | JSON `{ name }` | `201` `{ "data": Division }` |
| `PUT` | `/api/divisions/{division}` | JSON `{ name }` | `200` `{ "data": Division }` |
| `DELETE` | `/api/divisions/{division}` | — | `204` *(empty)* |
| `GET` | `/api/app-versions` | — | `200` `{ "data": AppVersion[] }` |
| `GET` | `/api/app-versions/{app_version}` | — | `200` `{ "data": AppVersion }` |
| `POST` | `/api/app-versions` | JSON `{ ios_ver, android_ver }` | `201` `{ "data": AppVersion }` |
| `PUT` | `/api/app-versions/{app_version}` | JSON `{ ios_ver, android_ver }` | `200` `{ "data": AppVersion }` |
| `DELETE` | `/api/app-versions/{app_version}` | — | `204` *(empty)* |

### Events, Attendances, Roadmaps & Announcements
| Method | Path | Request / Query | Success Response |
| --- | --- | --- | --- |
| `GET` | `/api/events` | Query: `division_id?`, `event_type?`, `search?`, `per_page?` | `200` `Paginator<Event>` |
| `GET` | `/api/events/{event}` | — | `200` `{ "data": Event, "attendances": Attendance[] }` |
| `POST` | `/api/events` | JSON `{ division_id, name, description, event_type, details, date, time }` | `201` `{ "data": Event }` |
| `PUT` | `/api/events/{event}` | JSON `{ division_id, name, description, event_type, details, date, time }` | `200` `{ "data": Event }` |
| `DELETE` | `/api/events/{event}` | — | `204` *(empty)* |
| `GET` | `/api/attendances` | Query: `event_id?`, `user_id?`, `status?`, `per_page?` | `200` `Paginator<Attendance>` |
| `GET` | `/api/attendances/{attendance}` | — | `200` `{ "data": Attendance }` |
| `POST` | `/api/attendances` | JSON `{ user_id, event_id, status }` | `201` `{ "data": Attendance }` |
| `PUT` | `/api/attendances/{attendance}` | JSON `{ status }` | `200` `{ "data": Attendance }` |
| `DELETE` | `/api/attendances/{attendance}` | — | `204` *(empty)* |
| `GET` | `/api/roadmaps` | Query: `division_id?`, `search?`, `per_page?` | `200` `Paginator<Roadmap>` |
| `GET` | `/api/roadmaps/{roadmap}` | — | `200` `{ "data": Roadmap }` |
| `POST` | `/api/roadmaps` | JSON `{ division_id, title, description, sort_order? }` | `201` `{ "data": Roadmap }` |
| `PUT` | `/api/roadmaps/{roadmap}` | JSON `{ division_id, title, description, sort_order? }` | `200` `{ "data": Roadmap }` |
| `DELETE` | `/api/roadmaps/{roadmap}` | — | `204` *(empty)* |
| `GET` | `/api/announcements` | — | `200` `{ "data": Announcement[] }` |
| `GET` | `/api/announcements/latest` | — | `200` `{ "data": Announcement \| null }` |
| `GET` | `/api/announcements/{announcement}` | — | `200` `{ "data": Announcement }` |
| `POST` | `/api/announcements` | Multipart/JSON `{ title, content, image? }` | `201` `{ "data": Announcement }` |
| `PUT` | `/api/announcements/{announcement}` | Multipart/JSON `{ title, content, image? }` | `200` `{ "data": Announcement }` |
| `DELETE` | `/api/announcements/{announcement}` | — | `204` *(empty)* |

### Forums & Replies
| Method | Path | Request / Query | Success Response |
| --- | --- | --- | --- |
| `GET` | `/api/forums` | Query: `per_page?` | `200` `Paginator<Forum>` |
| `GET` | `/api/forums/popular` | — | `200` `{ "data": Forum[] }` |
| `GET` | `/api/forums/{forum}` | Query: `per_page?` (paginates replies) | `200` `{ "data": Forum, "replies": Paginator<Reply> }` |
| `POST` | `/api/forums` | JSON `{ content }` | `201` `{ "data": Forum }` |
| `PUT` | `/api/forums/{forum}` | JSON `{ content }` | `200` `{ "data": Forum }` |
| `DELETE` | `/api/forums/{forum}` | — | `204` *(empty)* |
| `GET` | `/api/forums/{forum}/replies` | Query: `per_page?` | `200` `Paginator<Reply>` |
| `POST` | `/api/forums/{forum}/replies` | JSON `{ content }` | `201` `{ "data": Reply }` |
| `GET` | `/api/replies/{reply}` | — | `200` `{ "data": Reply }` |
| `PUT` | `/api/replies/{reply}` | JSON `{ content }` | `200` `{ "data": Reply }` |
| `DELETE` | `/api/replies/{reply}` | — | `204` *(empty)* |

### Assignments, Submissions & Modules
| Method | Path | Request / Query | Success Response |
| --- | --- | --- | --- |
| `GET` | `/api/assignments` | Query: `division_id?` | `200` `{ "data": Assignment[] }` |
| `GET` | `/api/assignments/{assignment}` | — | `200` `{ "data": Assignment, "submissions": Submission[] }` |
| `POST` | `/api/assignments` | Multipart/JSON `{ division_id, title, detail, deadline, image? }` | `201` `{ "data": Assignment }` |
| `PUT` | `/api/assignments/{assignment}` | Multipart/JSON `{ division_id, title, detail, deadline, image? }` | `200` `{ "data": Assignment }` |
| `DELETE` | `/api/assignments/{assignment}` | — | `204` *(empty)* |
| `GET` | `/api/submissions` | Query: `assignment_id?`, `user_id?` | `200` `{ "data": Submission[] }` |
| `GET` | `/api/submissions/{submission}` | — | `200` `{ "data": Submission }` |
| `POST` | `/api/submissions` | Multipart/JSON `{ assignment_id, content, files[]? }` | `201` `{ "data": Submission }` |
| `PUT` | `/api/submissions/{submission}` | Multipart/JSON `{ content, files[]? }` | `200` `{ "data": Submission }` |
| `PUT` | `/api/submissions/{submission}/score` | JSON `{ score }` (`0..=100`) | `200` `{ "data": Submission }` |
| `DELETE` | `/api/submissions/{submission}` | — | `204` *(empty)* |
| `GET` | `/api/modules` | Query: `division_id?`, `event_id?` | `200` `{ "data": Module[] }` |
| `GET` | `/api/modules/{module}` | — | `200` `{ "data": Module }` |
| `POST` | `/api/modules` | Multipart/JSON `{ division_id, event_id?, title, description, starter_url?, files[]? }` | `201` `{ "data": Module }` |
| `PUT` | `/api/modules/{module}` | Multipart/JSON `{ division_id, event_id?, title, description, starter_url?, files[]? }` | `200` `{ "data": Module }` |
| `DELETE` | `/api/modules/{module}` | — | `204` *(empty)* |
| `DELETE` | `/api/modules/{module}/files/{file}` | — | `204` *(empty)* |
