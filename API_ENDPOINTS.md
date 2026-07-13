# Sistem Akademik RESTful API - Endpoints Documentation

This document lists all the endpoints available in the Sistem Akademik (Academic Management System) RESTful API. The base URL for the local development server is `http://localhost:8080`.

---

## Table of Contents
1. [Users](#1-users)
2. [Mahasiswa (Students)](#2-mahasiswa-students)
3. [Dosen (Lecturers)](#3-dosen-lecturers)
4. [Mata Kuliah (Courses)](#4-mata-kuliah-courses)
5. [Kelas (Class Offerings)](#5-kelas-class-offerings)
6. [Registrasi MK (Course Registrations)](#6-registrasi-mk-course-registrations)

---

## 1. Users

Handles user accounts and credentials. Controlled by [UserController.java](file:///D:/kuliah/ws/demo/src/main/java/com/example/demo/controller/UserController.java).

| Method | Endpoint | Description | Parameters | Request Body | Responses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`GET`** | `/api/users` | Retrieve all users | None | None | `200 OK` (Array of `User`) |
| **`POST`** | `/api/users` | Create a new user | None | `UserDTO` (required) | `201 Created` (`User`) <br>`400 Bad Request` |
| **`GET`** | `/api/users/{id}` | Get user details by ID | `id` (Path, Long) | None | `200 OK` (`User`) <br>`404 Not Found` |
| **`DELETE`** | `/api/users/{id}` | Delete user by ID | `id` (Path, Long) | None | `204 No Content` <br>`404 Not Found` |

---

## 2. Mahasiswa (Students)

Handles student profile management. Controlled by [MahasiswaController.java](file:///D:/kuliah/ws/demo/src/main/java/com/example/demo/controller/MahasiswaController.java).

| Method | Endpoint | Description | Parameters | Request Body | Responses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`GET`** | `/api/mahasiswa` | Retrieve all students | None | None | `200 OK` (Array of `Mahasiswa`) |
| **`POST`** | `/api/mahasiswa` | Create a student record | None | `MahasiswaDTO` (required) | `201 Created` (`Mahasiswa`) <br>`400 Bad Request` |
| **`GET`** | `/api/mahasiswa/{id}` | Get student details by ID | `id` (Path, Long) | None | `200 OK` (`Mahasiswa`) <br>`404 Not Found` |
| **`PUT`** | `/api/mahasiswa/{id}` | Update student details | `id` (Path, Long) | `MahasiswaDTO` (required) | `200 OK` (`Mahasiswa`) <br>`404 Not Found` |
| **`DELETE`** | `/api/mahasiswa/{id}` | Delete student record | `id` (Path, Long) | None | `204 No Content` |
| **`GET`** | `/api/mahasiswa/nim/{nim}` | Get student by National Student Number (NIM) | `nim` (Path, String) | None | `200 OK` (`Mahasiswa`) <br>`404 Not Found` |

---

## 3. Dosen (Lecturers)

Handles lecturer profile management. Controlled by [DosenController.java](file:///D:/kuliah/ws/demo/src/main/java/com/example/demo/controller/DosenController.java).

| Method | Endpoint | Description | Parameters | Request Body | Responses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`GET`** | `/api/dosen` | Retrieve all lecturers | None | None | `200 OK` (Array of `Dosen`) |
| **`POST`** | `/api/dosen` | Create a lecturer record | None | `DosenDTO` (required) | `201 Created` (`Dosen`) |
| **`GET`** | `/api/dosen/{id}` | Get lecturer details by ID | `id` (Path, Long) | None | `200 OK` (`Dosen`) |
| **`PUT`** | `/api/dosen/{id}` | Update lecturer details | `id` (Path, Long) | `DosenDTO` (required) | `200 OK` (`Dosen`) |
| **`DELETE`** | `/api/dosen/{id}` | Delete lecturer record | `id` (Path, Long) | None | `204 No Content` |
| **`GET`** | `/api/dosen/nidn/{nidn}` | Get lecturer details by NIDN | `nidn` (Path, String) | None | `200 OK` (`Dosen`) |

---

## 4. Mata Kuliah (Courses)

Handles university courses management. Controlled by [MataKuliahController.java](file:///D:/kuliah/ws/demo/src/main/java/com/example/demo/controller/MataKuliahController.java).

| Method | Endpoint | Description | Parameters | Request Body | Responses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`GET`** | `/api/mata-kuliah` | Retrieve all courses | None | None | `200 OK` (Array of `MataKuliah`) |
| **`POST`** | `/api/mata-kuliah` | Create a new course record | None | `MataKuliahDTO` (required) | `201 Created` (`MataKuliah`) |
| **`GET`** | `/api/mata-kuliah/{id}` | Get course details by ID | `id` (Path, Long) | None | `200 OK` (`MataKuliah`) |
| **`PUT`** | `/api/mata-kuliah/{id}` | Update course details | `id` (Path, Long) | `MataKuliahDTO` (required) | `200 OK` (`MataKuliah`) |
| **`DELETE`** | `/api/mata-kuliah/{id}` | Delete course record | `id` (Path, Long) | None | `204 No Content` |
| **`GET`** | `/api/mata-kuliah/kode/{kodeMk}` | Get course details by course code (Kode MK) | `kodeMk` (Path, String) | None | `200 OK` (`MataKuliah`) |

---

## 5. Kelas (Class Offerings)

Handles class sections offered for courses in a specific semester. Controlled by [KelasController.java](file:///D:/kuliah/ws/demo/src/main/java/com/example/demo/controller/KelasController.java).

| Method | Endpoint | Description | Parameters | Request Body | Responses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`GET`** | `/api/kelas` | Retrieve classes (optionally filtered by academic year) | `tahunAjaran` (Query, String, optional, e.g. `2025/2026`) | None | `200 OK` (Array of `Kelas`) |
| **`POST`** | `/api/kelas` | Create a new class offering | None | `KelasDTO` (required) | `201 Created` (`Kelas`) |
| **`GET`** | `/api/kelas/{id}` | Get class details by ID | `id` (Path, Long) | None | `200 OK` (`Kelas`) |
| **`PUT`** | `/api/kelas/{id}` | Update class details | `id` (Path, Long) | `KelasDTO` (required) | `200 OK` (`Kelas`) |
| **`DELETE`** | `/api/kelas/{id}` | Delete class offering | `id` (Path, Long) | None | `204 No Content` |
| **`GET`** | `/api/kelas/dosen/{dosenId}` | Get classes taught by a specific lecturer | `dosenId` (Path, Long) | None | `200 OK` (Array of `Kelas`) |
| **`GET`** | `/api/kelas/mata-kuliah/{mataKuliahId}` | Get classes offering a specific course | `mataKuliahId` (Path, Long) | None | `200 OK` (Array of `Kelas`) |

---

## 6. Registrasi MK (Course Registrations)

Handles student enrollment in classes, approvals, and grading. Controlled by [RegistrasiMKController.java](file:///D:/kuliah/ws/demo/src/main/java/com/example/demo/controller/RegistrasiMKController.java).

| Method | Endpoint | Description | Parameters | Request Body | Responses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`GET`** | `/api/registrasi-mk` | Retrieve all course registrations | None | None | `200 OK` (Array of `RegistrasiMK`) |
| **`POST`** | `/api/registrasi-mk` | Submit a new course registration request | None | `RegistrasiMKDTO` (required) | `201 Created` (`RegistrasiMK`) |
| **`GET`** | `/api/registrasi-mk/{id}` | Get registration details by ID | `id` (Path, Long) | None | `200 OK` (`RegistrasiMK`) |
| **`DELETE`** | `/api/registrasi-mk/{id}` | Cancel or remove registration | `id` (Path, Long) | None | `204 No Content` |
| **`GET`** | `/api/registrasi-mk/mahasiswa/{mahasiswaId}` | Get all registrations submitted by a specific student | `mahasiswaId` (Path, Long) | None | `200 OK` (Array of `RegistrasiMK`) |
| **`GET`** | `/api/registrasi-mk/kelas/{kelasId}` | Get all student registrations in a specific class | `kelasId` (Path, Long) | None | `200 OK` (Array of `RegistrasiMK`) |
| **`GET`** | `/api/registrasi-mk/dosen/{dosenId}` | Get registrations for classes taught by a specific lecturer | `dosenId` (Path, Long) | None | `200 OK` (Array of `RegistrasiMK`) |
| **`PATCH`** | `/api/registrasi-mk/{id}/status` | Update registration approval status | `id` (Path, Long)<br>`status` (Query, String, required, e.g. `APPROVED`) | None | `200 OK` (`RegistrasiMK`) |
| **`PATCH`** | `/api/registrasi-mk/{id}/nilai` | Update course final grade for a student registration | `id` (Path, Long)<br>`nilai` (Query, String, required, e.g. `A`) | None | `200 OK` (`RegistrasiMK`) |
