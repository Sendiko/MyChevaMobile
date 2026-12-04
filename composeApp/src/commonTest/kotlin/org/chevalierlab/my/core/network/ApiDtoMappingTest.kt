package org.chevalierlab.my.core.network

import com.mycheva.app.forum.replies.data.dto.PostReplyRequest
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.chevalierlab.my.BASE_URL
import org.chevalierlab.my.announcement.core.data.dto.AnnouncementResponse
import org.chevalierlab.my.announcement.core.data.dto.toDomain
import org.chevalierlab.my.attendance.data.dto.AttendanceRequest
import org.chevalierlab.my.attendance.data.dto.AttendanceResponse
import org.chevalierlab.my.auth.login.data.dto.LoginRequest
import org.chevalierlab.my.auth.login.data.dto.LoginResponse
import org.chevalierlab.my.auth.login.data.dto.toDomain
import org.chevalierlab.my.core.network.utils.resolveStorageUrl
import org.chevalierlab.my.forum.add.data.dto.ForumPostRequest
import org.chevalierlab.my.forum.add.data.dto.ForumPostResponse
import org.chevalierlab.my.forum.core.data.dto.toDomain
import org.chevalierlab.my.forum.main.data.dto.GetForumsResponse
import org.chevalierlab.my.forum.replies.data.dto.GetForumResponse
import org.chevalierlab.my.forum.replies.data.dto.PostReplyResponse
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingResponse
import org.chevalierlab.my.meeting.core.data.dto.GetMeetingsResponse
import org.chevalierlab.my.meeting.core.data.dto.toDomain
import org.chevalierlab.my.profile.data.dto.changepassword.ChangePasswordRequest
import org.chevalierlab.my.profile.data.dto.changeusername.ChangeUsernameRequest
import org.chevalierlab.my.profile.data.dto.changeusername.ChangeUsernameResponse
import org.chevalierlab.my.profile.data.dto.getuser.GetUserResponse
import org.chevalierlab.my.profile.data.dto.getuser.toDomain
import org.chevalierlab.my.roadmap.data.dto.GetRoadMapResponse
import org.chevalierlab.my.roadmap.data.dto.toDomain
import org.chevalierlab.my.splashscreen.data.dto.AppVersionsResponse
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ApiDtoMappingTest {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val expectedOrigin: String
        get() = BASE_URL
            .trimEnd('/')
            .removeSuffix("/api")
            .trimEnd('/')
            .ifBlank { "https://my-chevalier.sendiko.dev" }

    @Test
    fun resolveStorageUrlHandlesRelativeHttpHttpsAndBlankPaths() {
        assertEquals("", resolveStorageUrl(null))
        assertEquals("", resolveStorageUrl("   "))
        assertEquals(
            "$expectedOrigin/storage/photos/abc.png",
            resolveStorageUrl("/storage/photos/abc.png")
        )
        assertEquals(
            "$expectedOrigin/storage/photos/abc.png",
            resolveStorageUrl("storage/photos/abc.png")
        )
        assertEquals(
            "https://cdn.example.com/avatar.png",
            resolveStorageUrl("http://cdn.example.com/avatar.png")
        )
        assertEquals(
            "https://cdn.example.com/avatar.png",
            resolveStorageUrl("https://cdn.example.com/avatar.png")
        )
    }

    @Test
    fun loginRequestAndResponseMatchApiReference() {
        val request = LoginRequest(
            name = "Sendiko",
            password = "secret",
            deviceName = "Pixel",
            fcmToken = "fcm-123"
        )
        val encoded = json.parseToJsonElement(json.encodeToString(request)).jsonObject
        assertEquals("Sendiko", encoded["username"]?.jsonPrimitive?.content)
        assertEquals("secret", encoded["password"]?.jsonPrimitive?.content)
        assertEquals("Pixel", encoded["device_name"]?.jsonPrimitive?.content)
        assertEquals("fcm-123", encoded["fcm_token"]?.jsonPrimitive?.content)

        val payload = """
            {
              "token": "plain-token-abc",
              "user": {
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
              },
              "menus": [
                {
                  "id": 1,
                  "slug": "attendances",
                  "name": "Presensi",
                  "path": "/dashboard/attendances",
                  "sort_order": 1
                }
              ]
            }
        """.trimIndent()

        val response = json.decodeFromString<LoginResponse>(payload)
        assertEquals(1, response.menus.size)
        assertEquals("attendances", response.menus.first().slug)

        val domain = response.toDomain()
        assertEquals(1, domain.id)
        assertEquals("Sendiko", domain.name)
        assertEquals("$expectedOrigin/storage/photos/abc.png", domain.profileUrl)
        assertEquals("plain-token-abc", domain.token)
    }

    @Test
    fun appVersionsResponseDeserializesListAndUsesLatestVersion() {
        val payload = """
            {
              "data": [
                {
                  "id": 1,
                  "ios_ver": "0.9.0",
                  "android_ver": "0.9.0",
                  "created_at": "2026-12-01T10:00:00Z",
                  "updated_at": "2026-12-01T10:00:00Z"
                },
                {
                  "id": 2,
                  "ios_ver": "1.0.0",
                  "android_ver": "1.0.1",
                  "created_at": "2026-12-04T10:00:00Z",
                  "updated_at": "2026-12-04T10:00:00Z"
                }
              ]
            }
        """.trimIndent()

        val domain = json.decodeFromString<AppVersionsResponse>(payload).toDomain()
        assertEquals("1.0.1", domain.androidVersion)
        assertEquals("1.0.0", domain.iosVersion)
    }

    @Test
    fun profileDtosMatchApiReferenceAndMapToUserDomain() {
        val userPayload = """
            {
              "data": {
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
            }
        """.trimIndent()

        val user = json.decodeFromString<GetUserResponse>(userPayload).user.toDomain()
        assertEquals(2, user.id)
        assertEquals("raka", user.name)
        assertEquals("", user.profileUrl)
        assertEquals("Raka Pratama", user.data.fullName)
        assertEquals("607062400001", user.data.nim)
        assertEquals("raka@chevalierlabsas.org", user.data.email)
        assertEquals("D3 RPLA", user.data.major)
        assertEquals("FIT", user.data.faculty)
        assertEquals(4, user.data.division.id)
        assertEquals("Web Development", user.data.division.name)

        val usernameReq = json.parseToJsonElement(
            json.encodeToString(
                ChangeUsernameRequest(
                    name = "raka_new",
                    fullName = "Raka Pratama",
                    email = "raka@chevalierlabsas.org",
                    divisionId = 4
                )
            )
        ).jsonObject
        assertEquals("raka_new", usernameReq["username"]?.jsonPrimitive?.content)
        assertEquals("Raka Pratama", usernameReq["full_name"]?.jsonPrimitive?.content)
        assertEquals("raka@chevalierlabsas.org", usernameReq["email"]?.jsonPrimitive?.content)

        val updateRespPayload = """
            {
              "user": {
                "id": 2,
                "username": "raka_new",
                "full_name": "Raka Pratama",
                "email": "raka@chevalierlabsas.org",
                "nim": "607062400001",
                "faculty": "FIT",
                "major": "D3 RPLA",
                "profile_url": "/storage/photos/raka.png",
                "role_id": 10,
                "role_name": "Student",
                "division_id": 4,
                "division_name": "Web Development",
                "is_core": false,
                "is_mentor": false,
                "is_student": true
              }
            }
        """.trimIndent()
        val updateResp = json.decodeFromString<ChangeUsernameResponse>(updateRespPayload)
        assertEquals("raka_new", updateResp.user.username)
        assertTrue(updateResp.message.isNotBlank())

        val passReq = json.parseToJsonElement(
            json.encodeToString(
                ChangePasswordRequest(
                    oldPassword = "old",
                    password = "newPassword123",
                    passwordConfirmation = "newPassword123"
                )
            )
        ).jsonObject
        assertEquals("old", passReq["current_password"]?.jsonPrimitive?.content)
        assertEquals("newPassword123", passReq["password"]?.jsonPrimitive?.content)
        assertEquals("newPassword123", passReq["password_confirmation"]?.jsonPrimitive?.content)
    }

    @Test
    fun eventsAndAttendanceDtosDecodePaginatorAndMapToDomain() {
        val eventsPayload = """
            {
              "current_page": 1,
              "data": [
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
              ],
              "last_page": 1,
              "per_page": 100,
              "total": 1
            }
        """.trimIndent()

        val meetings = json.decodeFromString<GetMeetingsResponse>(eventsPayload).data.map { it.toDomain() }
        assertEquals(1, meetings.size)
        val meeting = meetings.first()
        assertEquals("1", meeting.id)
        assertEquals(4, meeting.divisionId)
        assertEquals("Workshop Rust", meeting.name)
        assertEquals("Pengenalan Axum", meeting.description)
        assertEquals("onsite", meeting.type)
        assertEquals("FIT Lab 3", meeting.place)
        assertEquals("2026-12-20", meeting.date)
        assertEquals("19:00", meeting.time)

        val singleEventPayload = """
            {
              "data": {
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
              },
              "attendances": [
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
              ]
            }
        """.trimIndent()

        val detail = json.decodeFromString<GetMeetingResponse>(singleEventPayload)
        assertEquals("Workshop Rust", detail.event.toDomain().name)
        assertEquals(1, detail.attendances.size)
        assertEquals("present", detail.attendances.first().status)

        val attendanceReq = json.parseToJsonElement(
            json.encodeToString(AttendanceRequest(eventId = 1, userId = 2, status = "present"))
        ).jsonObject
        assertEquals("1", attendanceReq["event_id"]?.jsonPrimitive?.content)
        assertEquals("2", attendanceReq["user_id"]?.jsonPrimitive?.content)
        assertEquals("present", attendanceReq["status"]?.jsonPrimitive?.content)

        val attendanceRespPayload = """
            {
              "data": {
                "id": 1,
                "user_id": 2,
                "event_id": 1,
                "status": "present",
                "user": null,
                "event": null,
                "created_at": "2026-12-04T10:00:00Z",
                "updated_at": "2026-12-04T10:00:00Z"
              }
            }
        """.trimIndent()
        val attendanceResp = json.decodeFromString<AttendanceResponse>(attendanceRespPayload)
        assertEquals("present", attendanceResp.data.status)
        assertTrue(attendanceResp.message.isNotBlank())
    }

    @Test
    fun roadmapsAndAnnouncementsDecodeAndMapNullableAuthors() {
        val roadmapPayload = """
            {
              "current_page": 1,
              "data": [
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
              ],
              "last_page": 1,
              "per_page": 100,
              "total": 1
            }
        """.trimIndent()

        val roadmaps = json.decodeFromString<GetRoadMapResponse>(roadmapPayload).data.map { it.toDomain() }
        assertEquals(1, roadmaps.size)
        assertEquals(4, roadmaps.first().divisionId)
        assertEquals("Dasar Rust", roadmaps.first().title)
        assertEquals("Ownership & Borrowing", roadmaps.first().desc)

        val announcementsPayload = """
            {
              "data": [
                {
                  "id": 1,
                  "user_id": 1,
                  "title": "Rilis MyCheva",
                  "content": "Selamat datang...",
                  "image_url": "/storage/announcements/abc.png",
                  "author": null,
                  "created_at": "2026-12-04T10:00:00Z",
                  "updated_at": "2026-12-04T10:00:00Z"
                },
                {
                  "id": 2,
                  "user_id": 1,
                  "title": "Tanpa Gambar",
                  "content": "Konten pengumuman",
                  "image_url": null,
                  "author": {
                    "id": 1,
                    "username": "sendiko",
                    "full_name": "Sendiko",
                    "email": "sendiko@chevalierlabsas.org",
                    "profile_url": "/storage/photos/sendiko.png",
                    "role_id": 1,
                    "division_id": 6
                  },
                  "created_at": "2026-12-04T10:05:00Z",
                  "updated_at": "2026-12-04T10:05:00Z"
                }
              ]
            }
        """.trimIndent()

        val announcements = json.decodeFromString<AnnouncementResponse>(announcementsPayload)
            .announcements
            .map { it.toDomain() }

        assertEquals(2, announcements.size)
        assertEquals("Chevalier Lab", announcements[0].username)
        assertEquals("", announcements[0].profileUrl)
        assertEquals("$expectedOrigin/storage/announcements/abc.png", announcements[0].imageUrl)
        assertEquals("Sendiko", announcements[1].username)
        assertEquals("$expectedOrigin/storage/photos/sendiko.png", announcements[1].profileUrl)
        assertEquals("", announcements[1].imageUrl)
    }

    @Test
    fun forumsAndRepliesDtosDecodePaginatorAndRequests() {
        val forumsPayload = """
            {
              "current_page": 1,
              "data": [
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
              ],
              "last_page": 1,
              "per_page": 100,
              "total": 1
            }
        """.trimIndent()

        val forums = json.decodeFromString<GetForumsResponse>(forumsPayload).data.map { it.toDomain() }
        assertEquals(1, forums.size)
        assertEquals("1", forums.first().id)
        assertEquals("anggota", forums.first().user.name)
        assertEquals("3", forums.first().comment)

        val forumDetailPayload = """
            {
              "data": {
                "id": 1,
                "user_id": 2,
                "content": "Pertanyaan...",
                "author": {
                  "id": 2,
                  "username": "raka",
                  "full_name": "Raka Pratama",
                  "email": "raka@chevalierlabsas.org",
                  "profile_url": "/storage/photos/raka.png",
                  "division_id": 4
                },
                "replies_count": 1,
                "replies": [],
                "created_at": "2026-12-04T10:00:00Z",
                "updated_at": "2026-12-04T10:00:00Z"
              },
              "replies": {
                "current_page": 1,
                "data": [
                  {
                    "id": 10,
                    "user_id": 1,
                    "forum_id": 1,
                    "content": "Balasan...",
                    "author": null,
                    "created_at": "2026-12-04T10:02:00Z",
                    "updated_at": "2026-12-04T10:02:00Z"
                  }
                ],
                "last_page": 1,
                "per_page": 100,
                "total": 1
              }
            }
        """.trimIndent()

        val detail = json.decodeFromString<GetForumResponse>(forumDetailPayload)
        assertEquals("raka", detail.forumItems.toDomain().user.name)
        assertEquals(
            "$expectedOrigin/storage/photos/raka.png",
            detail.forumItems.toDomain().profileUrl
        )
        assertEquals(1, detail.replies.data.size)
        assertEquals("Balasan...", detail.replies.data.first().toDomain().content)

        val forumPostReq = json.parseToJsonElement(
            json.encodeToString(ForumPostRequest(content = "Halo forum"))
        ).jsonObject
        assertEquals("Halo forum", forumPostReq["content"]?.jsonPrimitive?.content)

        val forumPostResp = json.decodeFromString<ForumPostResponse>(
            """
            {
              "data": {
                "id": 99,
                "user_id": 2,
                "content": "Halo forum",
                "author": null,
                "replies_count": 0,
                "replies": [],
                "created_at": "2026-12-04T10:10:00Z",
                "updated_at": "2026-12-04T10:10:00Z"
              }
            }
            """.trimIndent()
        )
        assertEquals(99, forumPostResp.data.id)
        assertTrue(forumPostResp.message.isNotBlank())

        val replyReq = json.parseToJsonElement(
            json.encodeToString(PostReplyRequest(content = "Setuju"))
        ).jsonObject
        assertEquals("Setuju", replyReq["content"]?.jsonPrimitive?.content)

        val replyResp = json.decodeFromString<PostReplyResponse>(
            """
            {
              "data": {
                "id": 11,
                "user_id": 2,
                "forum_id": 99,
                "content": "Setuju",
                "author": null,
                "created_at": "2026-12-04T10:11:00Z",
                "updated_at": "2026-12-04T10:11:00Z"
              }
            }
            """.trimIndent()
        )
        assertNotNull(replyResp.data)
        assertEquals("Setuju", replyResp.data.content)
        assertTrue(replyResp.message.isNotBlank())
    }
}
