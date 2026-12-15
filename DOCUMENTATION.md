# DIGITAL MEMORY BOX
## Project Documentation

**Project title:** Digital Memory Box — A Web-Based Personal Memory and Learning Management System  
**Project type:** Academic web application / data-structures demonstration  
**Prepared from:** Project source code and configuration  
**Technology:** Java 17, Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA, Spring Security, and H2 Database  
**Suggested report formatting:** A4 paper, Times New Roman 12 pt, 1.5 line spacing, justified body text, 1-inch margins. Insert page breaks at major chapters if required by the institution. The final number of pages depends on formatting and any cover, certificate, declaration, screenshots, diagrams, and appendices added by the student.

> Replace bracketed fields such as **[Student Name]**, **[Register Number]**, **[Department]**, **[Institution]**, and **[Academic Year]** with the correct details before submission. This documentation describes the implementation found in the supplied project; it does not claim that planned enhancements are already implemented.

---

## TITLE PAGE

# DIGITAL MEMORY BOX
### A Web-Based Application for Securely Organizing Personal Memories and Demonstrating Data Structures

Project report submitted in partial fulfilment of the requirements for the award of the degree / course in **[Course or Programme Name]**.

**Submitted by**  
[Student Name]  
[Register Number]

**Under the guidance of**  
[Guide Name]  
[Designation]

**Department of [Department Name]**  
[Institution Name]  
[University / Board Name]  
[City]

**Academic Year: [20XX–20XX]**

---

## CERTIFICATE

This is to certify that the project report entitled **“Digital Memory Box”** is a record of the project work carried out by **[Student Name]**, bearing register number **[Register Number]**, under my supervision and guidance. The work is submitted in partial fulfilment of the requirements for **[Course / Degree]** at **[Institution Name]** during the academic year **[20XX–20XX]**.

The project report is presented for academic evaluation. The implementation and the report should be reviewed by the project guide and institution before final submission.

**Project Guide:** ____________________  
**Head of Department:** ____________________  
**External Examiner:** ____________________  
**Date:** ____________________  
**Place:** ____________________

---

## DECLARATION

I, **[Student Name]**, declare that the project entitled **“Digital Memory Box”** has been prepared by me as part of the academic requirements for **[Course / Degree]**. The implementation and report are submitted for evaluation to **[Institution Name]**. Wherever external material or technical references have informed this work, they should be acknowledged in the final version according to institutional requirements.

**Signature:** ____________________  
**Name:** [Student Name]  
**Register Number:** [Register Number]  
**Date:** ____________________

---

## ACKNOWLEDGEMENT

I express my sincere gratitude to **[Institution Name]**, the Department of **[Department Name]**, and **[Head of Department]** for providing the academic environment and facilities required to complete this project. I thank my project guide, **[Guide Name]**, for direction, feedback, and support during the planning and implementation of the application.

I also thank the faculty members, classmates, friends, and family members who contributed suggestions and encouragement. Finally, I acknowledge the open-source Java and Spring ecosystem, whose libraries provide the web, persistence, templating, and security foundations used by this project.

---

## ABSTRACT

Digital Memory Box is a server-rendered web application for storing and organizing personal memory items. A registered user can create an account as a student or teacher. A student can keep text notes, password-related records, and photo memories; search and filter the collection; view and delete owned entries; and explore demonstrations of linked lists, stacks, binary trees, graphs, sorting, searching, dynamic programming, backtracking, expression validation, and greedy priority selection. A teacher can publish announcements and remove announcements they created. Announcements are displayed in newest-first order on dashboards.

The application is implemented in Java 17 using Spring Boot. Spring MVC controllers process web requests, Thymeleaf templates render HTML pages, Spring Data JPA repositories access database records, and an H2 file database preserves records across application restarts. Uploaded photos are written to a local uploads directory. User login passwords are encoded with BCrypt through Spring’s password-encoder API. Memory text is passed through a small AES encryption service before storage and decrypted for display.

The project’s academic value lies in connecting familiar data structures and algorithms with a practical web application. The algorithm demonstrations include a custom stack for search history, a linked-list timeline, a binary search tree for title queries, tree traversals, breadth-first and depth-first graph traversals, insertion/quick/merge sorting, linear and binary search comparisons, longest-common-substring similarity, and wildcard pattern generation through backtracking.

The present implementation is suitable as an educational prototype. It has limitations that should be considered before real-world deployment: the security filter currently permits all HTTP requests, application ownership checks are implemented in selected controller paths, the AES key is fixed in source code and uses the platform-default cipher transformation, photo delivery assumes JPEG content, and upload validation is limited. These are documented as current constraints and future improvements rather than presented as completed safeguards.

**Keywords:** Digital memory, Spring Boot, Java, H2, Thymeleaf, JPA, data structures, encryption, search, sorting, graph traversal, web application.

---

## TABLE OF CONTENTS

1. Title of the Project  
2. Introduction  
3. Objective of the Project  
4. Scope of the Project  
5. Software Specifications  
6. Workflow of the Project  
7. Modules of the Project — Phase-Wise Design and Execution  
8. Source Code — Functional Code Structure  
9. Features of the Project  
10. Future Enhancements  
11. Conclusion  
12. Appendix A — Data Dictionary  
13. Appendix B — Route Reference  
14. Appendix C — Algorithm Complexity Summary  
15. Appendix D — Suggested Screenshots and Demonstration Plan

---

# 1. TITLE OF THE PROJECT

## 1.1 Project name

**Digital Memory Box — A Web-Based Application for Securely Organizing Personal Memories and Demonstrating Data Structures**

The short name “Digital Memory Box” expresses the application’s central purpose: to provide a single digital location in which a user can collect personal information and revisit it through a browser. The word “box” suggests a personal container, while “digital” indicates that memories are recorded, persisted, and retrieved using a software system.

## 1.2 Project classification

The project is a Java-based, server-rendered web application. It combines a basic personal information manager with an educational demonstration of data structures and algorithms. The application is not a distributed cloud storage service. Its database and uploaded files are configured as local application data by default.

## 1.3 Project summary

The application accepts user registrations, distinguishes student and teacher roles in its page flow, and presents role-specific dashboards. Students can create memory records of types NOTE, PASSWORD, and PHOTO. Textual content is encrypted before being saved through the memory service. Photo records store a generated filename and a descriptive content value; the image bytes reside in the configured uploads directory. Teachers can publish announcements with either a manually selected priority or an automatically inferred priority based on message text.

The application also includes demonstration pages that make core computer-science concepts visible in the context of memory records. These pages are intended for learning and comparison, not to replace the database’s normal query engine for large-scale production search.

## 1.4 Identity and academic details

The student preparing the final report should enter the institution-specific information on the title page, certificate, and declaration. The project source does not contain the student’s name, register number, guide name, department, institution name, or academic year, so those values must be supplied by the student.

---

# 2. INTRODUCTION

## 2.1 Background

People accumulate small but useful pieces of information every day: reminders, personal notes, account hints, photographs, important dates, and records of experiences. These items are often split between paper, folders, messaging applications, browser bookmarks, and device galleries. When information is spread across unrelated locations, retrieval becomes inconvenient. A person may remember that a note exists but not remember where it was saved or what title was used.

Digital Memory Box addresses this organizational problem through a browser-based collection of titled memory entries. A user signs in, creates a memory with a type and title, and later searches or filters the collection. The application stores records in a database and can keep photo files in a local directory. It also provides a teacher announcement page, giving the project a simple shared communication feature for a classroom-oriented setting.

## 2.2 Motivation

The project is motivated by two complementary goals. The first is practical: demonstrate how a web application can accept, persist, organize, and display user-created records. The second is educational: show how data structures and algorithms can solve or illustrate operations associated with those records.

For example, a stack naturally represents recent search queries because the latest query is placed at the top. A linked list can present a sequence of memories. A tree can be traversed in multiple orders. A graph can represent relationships between memories of the same type. Sorting algorithms can order entries by title, date, or type. Search algorithms can be compared using comparison counts. Dynamic programming can compare titles, and backtracking can explore wildcard patterns.

By connecting these ideas to one application domain, the project can explain not only what an algorithm does in isolation but also where a similar operation could be useful.

## 2.3 Problem statement

The problem considered is the difficulty of keeping different personal memory items in an organized, searchable collection and the difficulty learners may face in relating abstract data-structure concepts to application behavior. A lightweight system is needed to demonstrate account-based access, record creation and retrieval, simple media attachment, role-specific announcements, and visible algorithm demonstrations in one codebase.

## 2.4 Proposed solution

Digital Memory Box provides a web interface backed by Java application logic and a relational database. Spring MVC maps browser requests to controller methods. Controllers call repositories and helper algorithms, then supply data to Thymeleaf templates. The H2 database stores users, memories, and announcements. Local filesystem storage holds uploaded photo files. Utility classes implement the project’s algorithm demonstrations.

The design separates concerns into packages: controllers coordinate requests, models describe persistent entities, repositories perform database access, services encapsulate user and encryption operations, configuration defines security behavior, and data-structure classes hold standalone algorithm logic.

## 2.5 Intended users

### Student user

A student is the primary memory owner. Students create and manage their own memory items, view their dashboard and announcements, and access the algorithm demonstration pages. The code uses a session attribute named `user` to identify the current user in controller logic.

### Teacher user

A teacher uses a separate dashboard to view announcements, post a new announcement, and delete an announcement that belongs to that teacher. Teacher role checks are performed in the dashboard controller flow.

### Project evaluator or learner

A project evaluator can examine the source structure, operate the application, and observe the algorithm demonstrations. The educational pages help illustrate how selected algorithms behave over user-associated memory records.

## 2.6 Existing approach and limitations

Without a centralized tool, individuals may use separate note-taking and file-storage mechanisms. Such tools may not expose how searching, sorting, or graph traversal works internally. In an academic project, a separate algorithm console program can demonstrate those concepts but does not show how they fit into a user-facing application.

Digital Memory Box combines these concerns in one prototype. It should not be interpreted as a replacement for a professional password manager, enterprise learning-management platform, encrypted cloud vault, or backup system. Those products require stronger security, operational controls, and reliability guarantees than are present in this project.

## 2.7 Project approach

The project follows a layered approach:

1. A browser requests a page or submits a form.
2. Spring MVC routes the request to a controller method.
3. The controller obtains the current session user where required.
4. A repository reads or writes persistent entities, or a helper class performs an algorithm operation.
5. The controller adds values to a model and selects a Thymeleaf template or redirects to another route.
6. The server returns rendered HTML or a file response.

This approach keeps HTML presentation separate from Java business operations and enables each algorithm utility to be explained independently.

---

# 3. OBJECTIVE OF THE PROJECT

## 3.1 Primary objective

The primary objective is to design and implement a web application that lets registered users maintain a collection of titled memory items and demonstrates how common data structures and algorithms can be applied to that collection.

## 3.2 Specific objectives

1. Create a server-rendered web application using Java and Spring Boot.
2. Support account registration and login using email and password.
3. Store the user’s full name, email, encoded password, and role.
4. Separate the student dashboard flow from the teacher dashboard flow.
5. Allow students to create NOTE, PASSWORD, and PHOTO memories.
6. Store memory text in encoded form through an encryption helper and decrypt it for authorized display paths.
7. Store uploaded photo files under unique generated names to reduce collisions between original filenames.
8. Allow students to search memories by title and filter visible results by type.
9. Keep a bounded recent-search history using a custom stack implementation.
10. Build a newest-first memory timeline using a custom singly linked list.
11. Demonstrate binary-tree traversals and tree statistics using a list of the current user’s memories.
12. Demonstrate graph construction and breadth-first and depth-first traversals for memories sharing a type.
13. Implement and demonstrate insertion sort, quick sort, and merge sort over memory records.
14. Compare linear and binary search demonstrations using comparison counts and elapsed time values.
15. Identify similar memory titles using longest-common-substring and similarity calculations.
16. Demonstrate wildcard pattern expansion with a bounded backtracking routine.
17. Allow teachers to post announcements and determine priority automatically when requested.
18. Persist database entities in a file-based H2 database across normal application restarts.
19. Organize the source code into understandable packages for controllers, models, repositories, services, configuration, and algorithms.

## 3.3 Learning objectives

The project can be used to study request routing, model-view rendering, dependency injection, entity mapping, repository conventions, session state, form handling, file upload handling, password hashing, symmetric encryption, sorting, searching, traversal, recursion, and basic algorithmic complexity. It provides a concrete example in which the same domain objects pass through web, persistence, and algorithm layers.

## 3.4 Measurable project outputs

The implementation contains three persistent entity classes (`User`, `Memory`, and `Announcement`); four web controllers plus a small test endpoint controller; three repository interfaces; two service classes; a security configuration; and a set of custom data-structure and algorithm classes. Its Thymeleaf views include login, registration, student and teacher dashboards, memory viewing, and several demonstration pages.

---

# 4. SCOPE OF THE PROJECT

## 4.1 Functional scope

### User account functions

The system provides registration, login, session-based user storage, dashboard routing, and logout. The registration service checks for an existing email and saves a new user with a BCrypt-encoded password. The selected role is converted to uppercase before persistence. In the current code, role values are not restricted to a fixed allow-list at the service layer; the expected values are STUDENT and TEACHER.

### Memory functions

Students can create memories with a title and type. NOTE and PASSWORD entries require non-empty content and must pass the bracket-balance check. PASSWORD titles are augmented with a strength score. PHOTO entries can include a file; a generated UUID filename is stored, while an encrypted descriptive string is kept as content. Users can list their memories, search titles, filter results by type, view an entry, and delete their own entry through controller ownership checks.

### Announcement functions

Teachers can create announcements with a title and message. The priority may be entered manually or selected automatically by a greedy keyword heuristic. Announcements are queried in descending creation-time order. A teacher can delete an announcement only if its teacher identifier matches the current teacher identifier.

### Algorithm demonstration functions

The project provides demonstration routes for search, search history, timeline ordering, tree traversals, graph traversals, sorting, search comparison, title similarity, password strength, balanced expressions, and wildcard pattern expansion.

## 4.2 Technical scope

The application is a single Spring Boot web process. It uses server-side HTML rendering through Thymeleaf and stores relational entities through Spring Data JPA. H2 is configured in file mode at `./data/digital_memory_db`. Uploaded files are stored in `./uploads`. The configured web port is 8081. The build is managed by Maven, with wrapper scripts included.

## 4.3 Boundaries and exclusions

The current implementation does not include a REST API contract, a separate frontend single-page application, cloud object storage, production account recovery, email verification, multi-factor authentication, automated backup, configurable data retention, teacher-to-class enrollment mapping, or cross-device synchronization. The application does not implement a dedicated user administration interface. There is no evidence in the source that uploaded images are resized, scanned, or validated against a strict file-type allow-list.

The algorithm demonstrations operate on lists loaded for the current user and generally run in application memory. They are designed for clarity and learning rather than database-scale indexing. The binary-search comparison implementation has limitations for partial matching; it should be understood as a demonstration of a search procedure, not as a complete production search feature.

## 4.4 Assumptions

The application assumes that it is started from a working directory in which relative paths `./data` and `./uploads` are acceptable. It assumes a Java 17 runtime and compatible Maven dependency resolution. It assumes the browser can reach the configured server port. It assumes the templates submit field names expected by the controller methods. The final report author should verify the application’s current run behavior and capture screenshots from the local environment before submitting.

## 4.5 Stakeholders

| Stakeholder | Interest in the project |
|---|---|
| Student user | Store, find, view, and remove personal memory items |
| Teacher user | Share announcements and manage authored announcements |
| Project developer | Maintain understandable application layers and algorithms |
| Project guide | Review design decisions, implementation, and educational outcomes |
| Evaluator | Assess functionality, code organization, and project understanding |

## 4.6 Constraints

The project is constrained by a local H2 database, local disk file storage, a single application instance, and a relatively small set of domain objects. Security and media handling are prototypes. Performance measurements from demonstration pages depend on the current machine, JVM state, list size, and timing noise. The user interface is server rendered, so the browser depends on the server for page generation.

---

# 5. SOFTWARE SPECIFICATIONS

## 5.1 Software and framework stack

| Component | Project configuration / use |
|---|---|
| Programming language | Java 17 |
| Build tool | Maven; Maven Wrapper scripts are present |
| Application framework | Spring Boot 4.1.1 as declared in `pom.xml` |
| Web layer | Spring MVC (`spring-boot-starter-webmvc`) |
| View layer | Thymeleaf (`spring-boot-starter-thymeleaf`) |
| Persistence | Spring Data JPA and Hibernate |
| Database | H2, file-based runtime database |
| Authentication-related libraries | Spring Security and BCrypt password encoder |
| View security integration | Thymeleaf Spring Security 6 extras |
| Monitoring dependency | Spring Boot Actuator |
| Development support | Spring Boot DevTools, optional runtime dependency |
| Boilerplate reduction | Lombok, optional dependency and annotation processor |
| Test dependencies | Spring Boot JPA, Security, Thymeleaf, and Web MVC test starters |

The exact transitive dependency versions are managed through the Spring Boot parent and Maven dependency management. The project should be built with a Java installation compatible with Java 17 and with dependencies available in the local Maven cache or an accessible Maven repository.

## 5.2 Hardware requirements

The source does not define a strict hardware minimum. For demonstration, a modern computer capable of running a Java 17 JVM and a current web browser is sufficient. Available memory and disk space should be adequate for the runtime, H2 database files, uploaded photos, and build output. Actual requirements depend on the number of records, image sizes, and the machine’s operating system.

## 5.3 Runtime configuration

The main configuration file is `src/main/resources/application.properties`.

| Setting | Current value | Meaning |
|---|---|---|
| `server.port` | `8081` | Embedded server listens on port 8081 |
| `spring.datasource.url` | `jdbc:h2:file:./data/digital_memory_db` | Persistent H2 database under the working directory |
| `spring.datasource.username` | `sa` | H2 database username |
| `spring.datasource.password` | blank | H2 password is blank in this development configuration |
| `spring.jpa.hibernate.ddl-auto` | `update` | Hibernate updates schema to match entity mappings |
| `spring.jpa.show-sql` | `true` | SQL statements are printed during operation |
| `spring.h2.console.enabled` | `true` | H2 console is enabled |
| `spring.h2.console.path` | `/h2-console` | H2 console route |
| `spring.thymeleaf.cache` | `false` | Template caching disabled for development |
| `spring.servlet.multipart.max-file-size` | `10MB` | Per-file upload limit |
| `spring.servlet.multipart.max-request-size` | `10MB` | Multipart request limit |
| `file.upload-dir` | `./uploads` | Local upload directory |

The configuration also enables circular references. That option is not needed by the straightforward constructor-injected controllers shown in the source and should be reviewed if the application is hardened.

## 5.4 Database specification

The schema is inferred from three JPA entities:

1. **users** — user identity and login-related fields.
2. **memories** — titled memory items, optional content and file path, type, timestamp, and user relationship.
3. **announcements** — teacher-authored announcement title, message, priority, timestamp, and teacher relationship.

Each entity uses an auto-generated numeric identifier. `User.email` is unique and required. `Memory.user_id` and `Announcement.teacher_id` are required many-to-one relationships. The entity mapping lets Hibernate generate or update the database schema. The H2 file database persists between normal application restarts as long as the same working directory and database path are used.

## 5.5 Development environment

The repository contains `mvnw` and `mvnw.cmd`, allowing a developer to invoke Maven through the wrapper on Unix-like and Windows systems. The `target` directory in the provided workspace contains compiled output, but generated build files should not be treated as the authoritative source. The canonical implementation is under `src/main/java` and `src/main/resources`.

## 5.6 Software architecture

The architecture follows a Model–View–Controller pattern with repository and service layers:

```text
Web Browser
    │ HTTP request / form submission
    ▼
Spring MVC Controllers
    ├── AuthController
    ├── StudentController
    ├── TeacherController
    ├── FileController
    └── TestController
    │
    ├── Services: UserService, EncryptionService
    ├── Repositories: UserRepository, MemoryRepository, AnnouncementRepository
    ├── Algorithm utilities: custom data structures and algorithms
    ▼
JPA / Hibernate ── H2 file database
    │
    └── Local uploads directory for image bytes
    ▼
Thymeleaf templates render HTML responses
```

The controller receives HTTP values, interacts with the relevant service or repository, places output values into a `Model`, and returns a template name or redirect. Thymeleaf combines the model and template to render the response. FileController returns image resources directly as HTTP responses.

## 5.7 Security and privacy specification (current implementation)

User passwords are encoded using `BCryptPasswordEncoder` during registration and checked using `PasswordEncoder.matches` during login. Memory text is passed through an AES cipher before persistence and is decrypted on a memory view path. Controller methods check for a session user and, for memory viewing and deletion, compare the memory owner’s ID with the logged-in student’s ID.

These mechanisms do not amount to production-grade security. `SecurityConfig` currently configures all requests with `permitAll()` and disables CSRF. The controllers rely on their own session checks. The AES key is a constant in source code, and `Cipher.getInstance("AES")` does not specify an authenticated mode or explicit IV strategy. Role values are not fully validated at registration. The H2 console is enabled and frame options are disabled. The file endpoint serves content as JPEG without inspecting the actual media type. The report therefore characterizes the application as an educational prototype and records hardening steps in Section 10.

## 5.8 Build and launch overview

On a machine with Java 17 installed, the project can be built through the Maven wrapper and launched as a Spring Boot application. The application is expected to listen on port 8081. After startup, the user can open the local host address on that port and use the login or registration pages. Exact commands may vary by shell and environment; the wrapper file appropriate to the operating system is included in the repository. The user should keep the application running while using the browser and ensure that the working directory is the project directory so relative database and upload paths resolve as expected.

---

# 6. WORKFLOW OF THE PROJECT

## 6.1 High-level workflow

```text
Start application
      │
      ▼
Open home route ── redirect to login
      │
      ├── New user ── register ── save user with BCrypt password ── login
      │
      └── Existing user ── submit email/password ── verify credentials
                                      │
                         ┌────────────┴────────────┐
                         ▼                         ▼
                 Student dashboard         Teacher dashboard
                  ├─ memories               ├─ announcements
                  ├─ search/filter          ├─ post announcement
                  ├─ add/view/delete        └─ delete own announcement
                  ├─ photo upload
                  └─ algorithm demonstrations
```

## 6.2 Registration workflow

1. The visitor opens `/register` and receives the registration template.
2. The form provides a full name, email, password, and role.
3. A POST request to `/register` is handled by `AuthController`.
4. `UserService.registerUser` checks whether the email already exists.
5. If it exists, a runtime exception is raised and the registration view receives an error message.
6. Otherwise the service constructs a `User`, uppercases the submitted role, encodes the password with BCrypt, and saves the entity through `UserRepository`.
7. The browser is redirected to `/login?registered=true`.

The code should be extended with server-side field validation, email normalization, role allow-list validation, and appropriate error handling before deployment beyond a prototype.

## 6.3 Login and session workflow

1. A visitor opens `/login` and submits email and password.
2. `AuthController.loginUser` looks up the user by email.
3. `UserService.checkPassword` compares the submitted password with the stored BCrypt hash.
4. When the comparison succeeds, the `User` entity is stored in the HTTP session under the key `user`.
5. A teacher is redirected to `/teacher/dashboard`; other roles are redirected to `/student/dashboard` by the current controller logic.
6. Invalid email or password returns a common error message.
7. `/logout` invalidates the session and redirects to login.

## 6.4 Student dashboard workflow

The dashboard reads the `user` session attribute. If no user exists, it redirects to login. If the role is not STUDENT, it redirects to the teacher dashboard. It retrieves memories belonging to the student, constructs a custom linked-list timeline by inserting each retrieved memory at the front, reads the search-history stack from the session if available, and retrieves announcements ordered from newest to oldest. These values are attached to the model and rendered by `student-dashboard.html`.

## 6.5 Create-memory workflow

The student submits a title, type, optional text content, and optional file. The controller creates a `Memory` and associates the current student. For a PHOTO with an uploaded file, it creates the upload directory if needed, extracts the original extension when available, generates a UUID-based filename, writes file bytes, stores the generated filename in `filePath`, and encrypts a descriptive string containing the original filename. For text entries, it requires non-empty content and checks bracket balance. For PASSWORD entries, it calculates a strength score and appends the score to the title. The content is encrypted and the entity is saved through `MemoryRepository`.

## 6.6 Search and filter workflow

The search route retrieves the current student’s memories and inserts each into a custom `BST`. If the query is non-empty, the tree search method produces matches and the query is pushed into a session-backed `SearchHistoryStack`. If a type filter is present, results of other types are removed. The controller adds tree size, height, search history, student, filtered memories, announcements, and query values to the model, then renders the student dashboard.

The precise semantics and performance of this search are determined by the custom BST implementation and the content/title fields it indexes. The report should describe it as a project demonstration rather than a database full-text index.

## 6.7 View and delete workflow

For viewing, the controller loads a memory by ID, then checks that the memory’s owner ID matches the session student’s ID. If the record is text-based, the content is decrypted and added to the model. For deletion, the same ownership comparison is applied. If the item is a photo, the controller attempts to delete the corresponding file before deleting the database entity. File deletion failures are logged to standard error and do not prevent database deletion.

## 6.8 Teacher announcement workflow

The teacher dashboard verifies that a session user exists and has role TEACHER. It loads announcements in descending timestamp order. A teacher submits a title, message, and optional priority. If priority is empty or set to AUTO, `GreedyAlgorithm.determinePriority` evaluates keywords and assigns a priority. Otherwise the supplied value is saved. The announcement is associated with the teacher and stored. Deletion loads the announcement by ID and checks that its teacher ID matches the current teacher before removal.

## 6.9 Photo retrieval workflow

The browser requests `/uploads/{filename}`. `FileController` resolves the path under the configured upload directory, normalizes it, wraps it in a `UrlResource`, and returns it when it exists and is readable. The current response declares the media type as `image/jpeg`. This is suitable only when uploaded files are actually JPEG-compatible; robust media-type detection and path containment checks should be added before deployment.

## 6.10 Session state and persistence

The user record and memory records are persisted in H2 through repositories. Search history is held in the HTTP session and is not stored in the database. Uploaded image bytes are local files rather than BLOB values in the database. This split means database backup alone would not preserve the complete set of user memories containing photos; the upload directory should be backed up alongside the database.

---

# 7. MODULES OF THE PROJECT — PHASE-WISE DESIGN AND EXECUTION

## 7.1 Phase 1 — Foundation, accounts, and memory operations

### Purpose

The foundation phase establishes the Spring Boot application, the entity model, the database repositories, user registration and login, role-specific page flow, and the primary create/read/delete operations for memories and announcements.

### Design

`MemoryboxApplication` is the Spring Boot entry point. Models map Java objects to database entities. Repository interfaces extend `JpaRepository`, which supplies common persistence operations. Controllers map URLs and HTTP methods to Java methods. Services encapsulate password encoding and encryption operations.

### Execution sequence

The application starts the Spring context and embedded web server. Spring detects controllers, repositories, services, and configuration classes. Hibernate inspects entity mappings and updates the H2 schema. A visitor registers or logs in. Controllers store the current user in the session and route to an appropriate dashboard. Students can create memories and teachers can create announcements. Repositories persist the resulting entities.

### Main implementation units

- `MemoryboxApplication.java`: application bootstrap.
- `AuthController.java`: home, login, registration, logout, and dashboard redirect routes.
- `UserService.java`: duplicate-email check, BCrypt encoding, lookup, and password matching.
- `StudentController.java`: student dashboard and memory operations.
- `TeacherController.java`: teacher dashboard and announcements.
- `User.java`, `Memory.java`, `Announcement.java`: persistent entity definitions.
- `UserRepository.java`, `MemoryRepository.java`, `AnnouncementRepository.java`: persistence contracts.
- `login.html`, `register.html`, `student-dashboard.html`, `teacher-dashboard.html`, `view-memory.html`: user-facing templates.

### Phase 1 outcome

The phase produces a working foundation on which later demonstration modules operate. It also introduces the central data model: users own memories, teachers author announcements, and each record has a generated identifier and creation timestamp.

## 7.2 Phase 2 — Memory organization and structural demonstrations

### Purpose

This phase links memory management to linear structures, trees, and graphs. It includes the linked-list timeline, bounded search history stack, binary search tree search, binary-tree traversal demonstrations, and graph traversal demonstrations.

### Linked-list timeline

`MemoryLinkedList` is a custom singly linked list. The student dashboard retrieves the student’s memories and calls `addFirst` for each record. The resulting list is placed into the model as a timeline. The class also implements insertion, deletion, traversal, title search, reversal, membership, and size utilities. These operations illustrate pointer-based node linkage and sequential traversal.

### Search history stack

`SearchHistoryStack` uses a linked chain of nodes with a `top` reference. A new non-empty query is pushed onto the top. Consecutive duplicate top entries are ignored. The structure caps history at ten entries by removing the bottom node when necessary. The session stores the stack object so recent queries remain available during that session. `clear-history` clears the structure.

### Binary search tree search

`BST` is constructed from the current user’s memory list in the search route. The controller exposes size and height values and calls the tree’s search operation for a query. The BST’s ordering rule and matching behavior are defined by the `BST` class. Because an ordinary binary search tree can become skewed depending on insertion order, its worst-case performance may approach linear time; it is not self-balancing.

### Binary-tree traversal page

The tree-demo route builds a `BinaryTree` from the list of memories. It computes inorder, preorder, postorder, and level-order traversals, plus size, height, and leaf count. These traversal orders show how recursion and queues can visit the same nodes in different sequences. The constructed tree is a complete-style array-index arrangement from the supplied list, not a search tree ordered by title.

### Memory graph page

The graph-demo route creates one graph vertex per memory. It creates an undirected connection for each pair whose types match. It then runs BFS and DFS beginning at the first memory’s ID, when any memory exists. This model illustrates graph traversal over a domain-specific relationship. The relationship is based solely on equality of type, so it can create a dense graph when many memories share the same type.

### Phase 2 outcome

The phase gives students a visual and code-level setting to discuss node structures, LIFO behavior, tree shape, recursive traversal, queues, adjacency, and graph reachability.

## 7.3 Phase 3 — Sorting and search analysis

### Purpose

This phase demonstrates alternative ways to order and search memory collections, and records simple timing and comparison metrics for learning.

### Sorting demonstration

The sort-demo route accepts an algorithm and sort key. Defaults are quick sort and title. Insertion sort supports title and date. Merge sort supports type and title. Quick sort supports date and title. Each helper copies or creates a result list, sorts it, and returns the sorted records. The controller measures the elapsed nanoseconds around the selected operation and exposes nanoseconds and milliseconds together with item count and the original and sorted lists.

The results illustrate the distinction between a simple quadratic algorithm and divide-and-conquer sorting methods. Timing from one request is not a rigorous benchmark: JVM warm-up, dataset size, machine load, and timer resolution influence the result. Complexity analysis is more stable than a single measured duration.

### Search-comparison demonstration

The search-compare route first retrieves the current user’s records. If a query exists, it sorts a copy by title using merge sort. It then runs `linearSearchWithCount` on the original list and `binarySearchWithCount` on the sorted list, measuring nanoseconds and recording comparison counts. It calculates a comparison-count improvement percentage and exposes both result sets.

The linear method checks each title for a case-insensitive substring. The binary method in the comparison helper compares titles against the entire query using exact lexical comparison; consequently the two result sets do not implement identical partial-match semantics. The displayed improvement is a didactic metric rather than a fair benchmark of equivalent search requirements. A future revision should define one common search contract and ensure both methods return equivalent matches.

### Phase 3 outcome

The phase introduces sorting requirements, comparison counts, time measurement, algorithmic trade-offs, and the importance of comparing equivalent operations.

## 7.4 Phase 4 — Similarity, validation, and pattern exploration

### Purpose

The final algorithm phase explores text similarity, bracket balance, password-strength scoring, and wildcard matching through recursion.

### Dynamic-programming similarity

For a selected target memory, the find-similar route compares its title with every other memory belonging to the current student. It calls `DynamicProgramming.similarityPercentage` and `longestCommonSubstring`, keeps results with a score greater than 20, and sorts them from highest score to lowest. Longest common substring is a dynamic-programming problem: a table can record the length of a matching suffix ending at each pair of character positions. The current implementation compares titles, not encrypted memory content, which keeps the analysis focused on labels.

### Expression and password checks

`ExpressionChecker` checks whether parentheses, square brackets, and braces are balanced and calculates a password-strength score. The memory-creation path rejects non-photo content that has unbalanced brackets. PASSWORD entries receive a title annotation containing the score. The check-password route returns a strength result and the balance result to the dashboard model.

These are educational heuristics. A strength score is not a complete security audit and should not be represented as a substitute for a dedicated password policy or password manager.

### Backtracking pattern demonstration

The password-pattern route accepts a pattern. `Backtracking.findPasswordPatterns` treats `?` as a wildcard over lowercase letters and digits. For a fixed character, it copies that character into the current candidate. For a wildcard, it tries each character in the character set, recursively proceeds to the next position, and resets the position while backtracking. Results are limited to ten.

The route is a pattern-generation demonstration. It does not retrieve, test, or crack stored passwords. The result limit bounds visible output, but wildcard combinations still grow exponentially with pattern length until the result cap is reached.

### Phase 4 outcome

The phase demonstrates dynamic programming, heuristics, recursive exploration, and pruning/output limits through small, understandable examples.

## 7.5 Cross-cutting module — File upload and delivery

The student controller handles photo storage. It creates the configured directory if it does not exist, generates a UUID filename with an extension, writes the uploaded bytes, and stores the resulting relative filename. FileController maps the generated filename to a local resource for browser retrieval. The configured multipart size is 10 MB per file and 10 MB per request.

This implementation does not fully validate file contents, actual media type, extension safety, or image dimensions. It also does not show a transactional cleanup strategy if file writing succeeds but database saving fails. These are important future improvements for robust handling.

## 7.6 Cross-cutting module — Persistence and repositories

Repositories isolate database access from controller methods. `UserRepository` provides email lookup and existence checks. `MemoryRepository` provides user-based listing and derived queries for title and type. `AnnouncementRepository` provides newest-first retrieval. The current controllers may still perform in-memory filtering or algorithm operations after retrieving all records for a user.

## 7.7 Cross-cutting module — Presentation

Thymeleaf templates are stored in `src/main/resources/templates`. The controller model contains values under named keys such as `student`, `memories`, `announcements`, `searchHistory`, `sortData`, and `graphData`. The template uses these values to display pages. CSS and markup should be reviewed directly in the templates when preparing screenshots or discussing interface details in a final submission.

---

# 8. SOURCE CODE — FUNCTIONAL CODE STRUCTURE

## 8.1 Project directory structure

```text
memorybox/
├── pom.xml
├── mvnw / mvnw.cmd
├── data/                              H2 database files (runtime data)
├── uploads/                           uploaded photo files (runtime data)
└── src/
    ├── main/
    │   ├── java/com/digitalbox/memorybox/
    │   │   ├── MemoryboxApplication.java
    │   │   ├── TestController.java
    │   │   ├── config/
    │   │   │   └── SecurityConfig.java
    │   │   ├── controller/
    │   │   │   ├── AuthController.java
    │   │   │   ├── StudentController.java
    │   │   │   ├── TeacherController.java
    │   │   │   └── FileController.java
    │   │   ├── datastructures/
    │   │   │   ├── AnnouncementQueue.java
    │   │   │   ├── Backtracking.java
    │   │   │   ├── BinaryTree.java
    │   │   │   ├── BST.java
    │   │   │   ├── DynamicProgramming.java
    │   │   │   ├── ExpressionChecker.java
    │   │   │   ├── GreedyAlgorithm.java
    │   │   │   ├── MemoryGraph.java
    │   │   │   ├── MemoryLinkedList.java
    │   │   │   ├── SearchAlgorithms.java
    │   │   │   ├── SearchHistoryStack.java
    │   │   │   └── SortingAlgorithms.java
    │   │   ├── model/
    │   │   │   ├── User.java
    │   │   │   ├── Memory.java
    │   │   │   └── Announcement.java
    │   │   ├── repository/
    │   │   │   ├── UserRepository.java
    │   │   │   ├── MemoryRepository.java
    │   │   │   └── AnnouncementRepository.java
    │   │   └── service/
    │   │       ├── UserService.java
    │   │       └── EncryptionService.java
    │   └── resources/
    │       ├── application.properties
    │       └── templates/
    │           ├── login.html
    │           ├── register.html
    │           ├── student-dashboard.html
    │           ├── teacher-dashboard.html
    │           ├── view-memory.html
    │           ├── tree-demo.html
    │           ├── graph-demo.html
    │           ├── sort-demo.html
    │           ├── search-compare.html
    │           ├── find-similar.html
    │           └── password-pattern.html
    └── test/java/com/digitalbox/memorybox/
        └── MemoryboxApplicationTests.java
```

## 8.2 Functional responsibility by package

### Application entry point

`MemoryboxApplication` carries the Spring Boot application configuration and starts component scanning and the embedded web application.

### Controller package

Controllers map HTTP routes to application operations. `AuthController` implements public account page routes and login/register flow. `StudentController` contains the student dashboard, memory management, and algorithm demonstration endpoints. `TeacherController` manages teacher dashboards and announcements. `FileController` serves stored files. `TestController` exposes a simple `/hello` text endpoint used as a basic availability check.

### Model package

The model classes are JPA entities. `User` also implements Spring Security’s `UserDetails` interface and exposes an authority derived from its role. `Memory` links to one user. `Announcement` links to one teacher.

### Repository package

Repository interfaces extend `JpaRepository`, providing CRUD behavior and derived finder methods. The method names encode simple query rules that Spring Data translates into database operations.

### Service package

`UserService` owns registration and password comparison operations. `EncryptionService` applies AES encryption and decryption to textual memory values. Controllers inject these collaborators through constructors or field configuration.

### Data-structure package

These classes implement algorithms independently of the web layer. They are called from controllers to prepare result objects for the templates. Their educational value is in explicit operations and traversal logic.

## 8.3 Entity field summary

### User

- `id`: generated primary key.
- `fullName`: required display name.
- `email`: required unique email and login username.
- `password`: required BCrypt-encoded password value.
- `role`: required role string, expected to be STUDENT or TEACHER.
- `getAuthorities()`: returns a role authority with `ROLE_` prefix.
- Account-state methods return `true` in this implementation.

### Memory

- `id`: generated primary key.
- `title`: required display title.
- `content`: optional text column with length up to 5000 characters.
- `type`: required memory category, used as NOTE, PASSWORD, or PHOTO by the UI logic.
- `filePath`: optional relative filename for a photo.
- `createdAt`: initialized to current local date-time.
- `user`: required many-to-one owner relationship.

### Announcement

- `id`: generated primary key.
- `title`: required title.
- `message`: required message with a configured length of 2000 characters.
- `priority`: defaults to NORMAL.
- `createdAt`: initialized to current local date-time.
- `teacher`: required many-to-one author relationship.

## 8.4 Functional request examples

The following examples describe route purpose, not a separate public API contract:

| Method and route | Purpose |
|---|---|
| `GET /` | Redirect to login |
| `GET /login` | Render login page and optional status message |
| `POST /login` | Verify credentials and establish session user |
| `GET /register` | Render registration page |
| `POST /register` | Register a user |
| `GET /logout` | Invalidate session |
| `GET /student/dashboard` | Render current student dashboard |
| `GET /student/search` | Search/filter the student’s memories |
| `POST /student/add-memory` | Create note, password, or photo memory |
| `GET /student/view-memory/{id}` | Display an owned memory |
| `POST /student/delete-memory/{id}` | Delete an owned memory |
| `GET /student/tree-demo` | Build and display tree traversal results |
| `GET /student/graph-demo` | Build a same-type graph and traverse it |
| `GET /student/sort-demo` | Sort memories and display timing metadata |
| `GET /student/search-compare` | Compare search demonstrations |
| `GET /student/find-similar/{id}` | Rank similar titles for a memory |
| `GET /student/password-pattern` | Generate wildcard pattern candidates |
| `GET /teacher/dashboard` | Render teacher announcement dashboard |
| `POST /teacher/post-announcement` | Publish an announcement |
| `POST /teacher/delete-announcement/{id}` | Delete an announcement authored by current teacher |
| `GET /uploads/{filename}` | Serve an uploaded file as an image response |
| `GET /hello` | Return a plain-text application check response |

## 8.5 Source-code excerpts (functional structure only)

The excerpts below are condensed illustrations of the code’s functional flow. They are not complete files and should not be copied as replacements for the project source.

### Application startup

```java
@SpringBootApplication
public class MemoryboxApplication {
    public static void main(String[] args) {
        SpringApplication.run(MemoryboxApplication.class, args);
    }
}
```

### Registration and password encoding

```java
public User registerUser(String fullName, String email,
                         String password, String role) {
    if (userRepository.existsByEmail(email)) {
        throw new RuntimeException("Email already registered!");
    }

    User user = new User();
    user.setFullName(fullName);
    user.setEmail(email);
    user.setPassword(passwordEncoder.encode(password));
    user.setRole(role.toUpperCase());
    return userRepository.save(user);
}
```

### Memory creation logic (simplified)

```java
Memory memory = new Memory();
memory.setTitle(title);
memory.setType(type);
memory.setUser(student);

if (textContentIsValid(content)) {
    memory.setContent(encryptionService.encrypt(content));
}

memoryRepository.save(memory);
```

Photo creation additionally writes the uploaded bytes to the configured folder and stores a generated filename in `filePath`.

### Search-history stack operation

```java
public void push(String query) {
    if (query == null || query.isEmpty()) return;
    if (top != null && top.query.equals(query)) return;

    Node node = new Node(query);
    node.next = top;
    top = node;
    size++;

    if (size > MAX_SIZE) removeBottom();
}
```

### Controller-to-view flow

```java
model.addAttribute("student", student);
model.addAttribute("memories", results);
model.addAttribute("announcements", announcements);
return "student-dashboard";
```

## 8.6 Error and edge-case behavior

The controllers redirect unauthenticated session users to login in many student and teacher routes. Missing memory and announcement identifiers can result in a runtime exception in the corresponding lookup paths. Upload errors are converted to runtime exceptions. A memory without content is rejected for non-photo types. Empty searches do not get pushed into search history. Empty lists are handled by tree and graph helper logic in the demonstration routes. More comprehensive validation, user-friendly exception views, and structured logging would improve maintainability.

## 8.7 Testing structure

The project includes `MemoryboxApplicationTests.java` and Spring Boot test dependencies for JPA, security, Thymeleaf, and Web MVC. The existence of test scaffolding should not be taken as evidence that every workflow has complete automated coverage. A final project submission can include a test-case table and actual results only after the student runs and verifies those cases in their environment.

---

# 9. FEATURES OF THE PROJECT

## 9.1 Account registration and login

Users can register with a name, email, password, and role. Duplicate email addresses are checked before saving. BCrypt provides one-way password hashing through Spring’s password encoder. Login compares submitted credentials to the encoded value and stores the user in the session after success.

## 9.2 Role-specific navigation

Teacher accounts are directed to the teacher dashboard, while other accounts follow the student dashboard branch. Dashboard controllers perform role checks and redirect users to the dashboard corresponding to the role they recognize.

## 9.3 Personal memory collection

Each memory has a title, type, creation time, and owner. The data model supports optional content and an optional file path. Student retrieval uses the repository query `findByUser`, which scopes the dashboard collection to the current user.

## 9.4 Notes and password records

Text memories require content. The controller checks balanced brackets, encrypts the content, and stores the encoded value. Password-type memories receive a heuristic strength score appended to their title. The application does not treat this score as a formal security certification.

## 9.5 Photo memories

The photo path accepts an optional multipart file. The application creates the upload folder when necessary, stores the file using a generated UUID-based name, records the path in the memory, and provides a route for retrieving the file. The configured maximum upload size is 10 MB.

## 9.6 Search and type filtering

The student search route builds a BST from the current user’s memories, searches when a query is provided, and optionally filters results by type. Search history is retained in the session using a custom stack.

## 9.7 Search history

The history keeps up to ten recent search queries, with the newest query at the top. It ignores an immediately repeated query. Users can clear history through a dedicated route. Since history is session state, it does not constitute durable history across logout or server restarts.

## 9.8 Timeline view

The dashboard constructs a linked list by adding each retrieved memory to the front. This is a direct demonstration of head insertion in a singly linked list. The repository’s retrieval order is not explicitly specified, so the exact chronology of the resulting timeline depends on the order returned from the database; the implementation does not explicitly sort by `createdAt` before adding entries.

## 9.9 Tree traversal demonstration

The tree page presents inorder, preorder, postorder, and level-order sequences, along with tree size, height, and leaf count. This helps distinguish depth-first traversal patterns from breadth-first level traversal.

## 9.10 Graph traversal demonstration

The graph page treats memories as vertices and creates edges between records of equal type. It reports vertex and edge counts and shows BFS and DFS orders from a starting memory. This turns a simple category relationship into a graph traversal exercise.

## 9.11 Sorting demonstration

Users can observe insertion sort, quick sort, and merge sort under supported keys. The page exposes the original and sorted data, selected algorithm and key, item count, and a measured duration.

## 9.12 Search comparison

The page reports linear and binary search result lists, comparison counts, elapsed time, and a derived comparison improvement percentage. The underlying methods currently use different matching semantics, which is a useful lesson about defining equivalent algorithm requirements before comparing performance.

## 9.13 Similar-title discovery

The similarity module calculates a score between the target title and other titles, displays a longest common substring, filters low-scoring matches, and sorts remaining results by score. It can help demonstrate dynamic programming in a familiar text domain.

## 9.14 Password strength and bracket validation

The application shows a password strength result and whether brackets are balanced. During memory creation, the bracket check is applied to non-photo content. The score is an educational estimate based on the project’s helper logic.

## 9.15 Wildcard pattern generation

The backtracking demonstration treats `?` as a wildcard over lowercase alphabetic characters and digits. The routine limits results to ten and supports fixed characters alongside wildcards.

## 9.16 Teacher announcements

Teachers can publish messages with a title and priority. A greedy keyword-based helper can assign an automatic priority when selected. Student and teacher dashboards retrieve announcements in descending creation-time order.

## 9.17 Persistent local database

The file-based H2 URL stores database data under the project working directory. This keeps basic records between restarts in a development setup, subject to use of the same database path and compatible schema.

## 9.18 Simple health endpoint

The `/hello` route returns a short text response confirming that the application controller can respond. It is a simple connectivity check and is not a full health-monitoring endpoint.

---

# 10. FUTURE ENHANCEMENTS

## 10.1 Strengthen authentication and authorization

Configure Spring Security with explicit public routes for login, registration, and required static resources, and require authentication for protected paths. Apply role-based authorization at the URL and method levels. Enable CSRF protection for browser form submissions and include CSRF tokens in templates. Use a Spring Security authentication flow instead of relying solely on manually stored session entities. Validate role values against an allow-list and normalize email addresses. Add account lockout or throttling controls where appropriate, password reset, email verification, and optional multi-factor authentication.

## 10.2 Improve memory encryption

Replace the hard-coded encryption key with a secret supplied through a secure environment-specific configuration mechanism. Use a modern authenticated encryption mode such as AES-GCM with a fresh random nonce per value. Store nonce and ciphertext in a well-defined format and include integrity verification. Specify character encodings explicitly. Plan key rotation and recovery. Never describe the current fixed-key implementation as suitable for protecting real secrets.

## 10.3 Secure file uploads

Validate both file extension and detected media type, enforce a strict allow-list, generate safe filenames, reject path separators, enforce size and image-dimension limits, and consider malware scanning. Store user uploads outside publicly addressable static paths and serve them only after checking ownership. Return the actual content type. Consider thumbnails, image compression, quotas, and storage cleanup. Make database and file operations resilient to partial failure.

## 10.4 Add robust validation and error pages

Use DTOs with Jakarta Bean Validation constraints for names, email, title, message, role, content length, and type. Return user-friendly validation feedback rather than uncaught runtime exceptions. Add consistent not-found handling, centralized exception mapping, structured logs, and request correlation identifiers. Ensure error responses do not expose internal paths, ciphertext, or stack traces.

## 10.5 Improve search semantics and performance

Define whether a search is exact, prefix, token-based, or substring-based. Make linear and binary implementations compare equivalent semantics before presenting performance results. For prefix or substring search, binary search requires an appropriate indexing strategy and careful range scanning; a basic exact-title binary search cannot be presented as an equivalent replacement. For larger datasets, use database indexes and paginated repository queries, or a dedicated full-text search engine. Avoid loading every record into memory when only a page of results is needed.

## 10.6 Improve algorithm implementations and demonstrations

Add unit tests for each custom structure and algorithm. Test empty, singleton, duplicate, already-sorted, reverse-sorted, null, and large input cases. Clarify the BST’s key and duplicate policy. Consider a self-balancing tree for predictable search depth. Track operation counts in addition to wall-clock timing. Explain that graph construction by comparing all pairs is quadratic in the number of memories. Use a more scalable adjacency-building approach if the dataset grows.

## 10.7 Improve timeline ordering

Sort memory records explicitly by `createdAt`, choosing newest-first or oldest-first as a documented behavior, before building the timeline. Include pagination or incremental loading when the collection becomes large. Clarify whether the custom linked list is used only for demonstration or as the presentation source of truth.

## 10.8 Expand classroom functionality

Add teacher-managed classes, student enrollment, class-specific announcements, read/unread state, announcement expiry, and file attachments. Provide an administrative workflow for managing accounts and access. Keep each student’s private memories isolated from teacher views unless an explicit sharing feature is designed and authorized.

## 10.9 Improve persistence and operations

Use a managed production database for multi-user deployment. Add schema migrations, connection pooling configuration, database backup and restore procedures, and monitoring. Back up the uploads directory together with the database. Store environment settings outside source control. Add a documented deployment process and health/readiness checks.

## 10.10 Improve accessibility and interface quality

Review templates for semantic HTML, keyboard navigation, visible focus states, accessible labels, contrast, responsive layout, and screen-reader support. Provide clear success and error messages. Use confirmation prompts for irreversible deletes. Add localization and date formatting. Capture screenshots of each major module for the project report.

## 10.11 Add privacy controls

Provide data export and account deletion. Establish retention rules for uploaded files and records. Document what information is stored, where it is stored, and how it is removed. Avoid logging passwords, note contents, or sensitive uploads. Consider encryption at rest and transport security in any deployed environment.

## 10.12 Add automated testing and continuous integration

Add unit tests for service logic and data structures, MVC tests for routes and validation, and integration tests for database operations and ownership checks. Include tests for malformed and oversized uploads. A continuous integration workflow can build the application and run the test suite on each change. Test results should be included in the final project submission only when actually run.

---

# 11. CONCLUSION

Digital Memory Box demonstrates how a Java web application can combine a personal memory collection with examples of data structures and algorithms. Its implementation includes account registration and login flow, student and teacher dashboards, memory CRUD paths, photo upload and retrieval, teacher announcements, and a range of algorithm demonstration pages. Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA, Hibernate, and H2 provide the application framework, presentation, and persistence foundation.

The project’s strongest educational aspect is the connection between application data and algorithmic ideas. Search history is represented as a stack, a timeline is assembled with a linked list, tree traversal operates over memory records, a graph connects records of matching type, and sorting and search routines expose their behavior. Dynamic programming, backtracking, bracket validation, password-strength heuristics, and greedy priority selection extend the demonstrations beyond basic CRUD behavior.

The project is a useful prototype and learning exercise. Its current security configuration, fixed encryption key, local file handling, and some algorithm semantics require improvement before it should be used for sensitive data or deployed for real users. By addressing the future enhancements in stages—starting with explicit authorization, CSRF protection, stronger encryption, secure upload handling, validation, and testing—the application can become more robust while retaining its educational purpose.

In conclusion, the project meets its core academic objective of demonstrating a practical web application and integrating several data structures and algorithms into a single domain. It also provides a clear foundation for further work in security, user experience, scalability, classroom collaboration, and maintainable software engineering.

---

# APPENDIX A — DATA DICTIONARY

| Entity | Field | Type / mapping | Description |
|---|---|---|---|
| User | id | Generated `Long` primary key | Unique user identifier |
| User | fullName | Required string | User’s display name |
| User | email | Required, unique string | Login email / username |
| User | password | Required string | BCrypt-encoded login password |
| User | role | Required string | Expected role: STUDENT or TEACHER |
| Memory | id | Generated `Long` primary key | Unique memory identifier |
| Memory | title | Required string | Memory title |
| Memory | content | Optional string, length 5000 | Encrypted memory text or photo description |
| Memory | type | Required string | NOTE, PASSWORD, or PHOTO in controller flow |
| Memory | filePath | Optional string | Generated upload filename for a photo |
| Memory | createdAt | `LocalDateTime`, initialized now | Record creation time |
| Memory | user | Required many-to-one | Owning user |
| Announcement | id | Generated `Long` primary key | Unique announcement identifier |
| Announcement | title | Required string | Announcement heading |
| Announcement | message | Required string, length 2000 | Announcement body |
| Announcement | priority | String, default NORMAL | Priority label or auto-detected value |
| Announcement | createdAt | `LocalDateTime`, initialized now | Announcement creation time |
| Announcement | teacher | Required many-to-one | Authoring teacher |

---

# APPENDIX B — ROUTE REFERENCE

## Public and account routes

- `GET /` — redirect to login.
- `GET /login` — show login page and optional feedback.
- `POST /login` — authenticate submitted email and password.
- `GET /register` — show registration page.
- `POST /register` — create a user account.
- `GET /logout` — invalidate the current HTTP session.
- `GET /dashboard` — redirect to the appropriate role dashboard.
- `GET /hello` — return a plain-text connectivity message.

## Student routes

- `GET /student/dashboard` — load student memories, timeline, search history, announcements.
- `GET /student/search?query=...&type=...` — search and optionally filter memories.
- `POST /student/add-memory` — create a memory, optionally with a file.
- `GET /student/view-memory/{id}` — display an owned memory.
- `POST /student/delete-memory/{id}` — remove an owned memory and associated photo when possible.
- `GET /student/check-password?password=...` — calculate password strength and bracket balance.
- `GET /student/clear-history` — clear session search history.
- `GET /student/tree-demo` — display binary-tree traversals and statistics.
- `GET /student/graph-demo` — display graph traversal information.
- `GET /student/sort-demo?algorithm=...&sortBy=...` — display sorting results.
- `GET /student/search-compare?query=...` — display search comparison results.
- `GET /student/find-similar/{id}` — compare titles with the selected memory.
- `GET /student/password-pattern?pattern=...` — generate bounded wildcard candidates.

## Teacher and file routes

- `GET /teacher/dashboard` — display announcements for a teacher.
- `POST /teacher/post-announcement` — save a teacher announcement.
- `POST /teacher/delete-announcement/{id}` — delete an announcement authored by the current teacher.
- `GET /uploads/{filename}` — return a local upload resource when readable.

---

# APPENDIX C — ALGORITHM COMPLEXITY SUMMARY

The following are standard expected complexities based on the named algorithm or the visible implementation pattern. Actual performance depends on input shape and implementation details.

| Algorithm / structure | Typical operation | Expected time | Notes |
|---|---|---:|---|
| Singly linked list | Add at head | O(1) | Used by the timeline builder |
| Singly linked list | Search or delete by ID | O(n) | Sequential traversal |
| Search-history stack | Push at top | O(1) | Removing the bottom at capacity takes O(n) |
| Binary search tree | Insert/search | O(log n) average; O(n) worst | Unbalanced tree can become skewed |
| Binary tree traversal | Visit every node | O(n) | Inorder, preorder, postorder, level-order |
| Graph BFS / DFS | Traverse graph | O(V + E) | Assumes adjacency representation and visited tracking |
| Graph construction in controller | Compare memory pairs | O(n²) | Pairwise same-type check |
| Insertion sort | Sort | O(n²) worst; O(n) best | Useful for small or nearly sorted input |
| Quick sort | Sort | O(n log n) average; O(n²) worst | Last-element pivot is sensitive to input order |
| Merge sort | Sort | O(n log n) | Requires additional list storage |
| Linear search | Find substring across titles | O(n·m) | n records; m reflects title/query comparison cost |
| Binary search | Locate exact lexical key | O(log n) | Requires sorted data and compatible comparison semantics |
| Longest common substring DP | Compare strings of lengths m and n | O(mn) | Common table-based formulation |
| Backtracking wildcard expansion | Generate candidates | Exponential in wildcard count | Current output is capped at ten results |
| Greedy priority selection | Scan keywords | Depends on message length and keyword rules | A heuristic, not a globally optimal scheduling algorithm |

---

# APPENDIX D — SUGGESTED SCREENSHOTS AND DEMONSTRATION PLAN

Add genuine screenshots from the running application, with captions and figure numbers. Do not use screenshots of unrelated applications or represent planned pages as implemented screens.

1. **Figure 1 — Login page:** show the login form and the project title.
2. **Figure 2 — Registration page:** show the account fields and role selection.
3. **Figure 3 — Student dashboard:** show the memory list, announcements, and available actions.
4. **Figure 4 — Add note form:** demonstrate a NOTE entry with text content.
5. **Figure 5 — Password memory:** demonstrate the score display without exposing a real personal password.
6. **Figure 6 — Photo memory:** show a non-sensitive sample image and its memory entry.
7. **Figure 7 — Search/filter:** show a sample query and type filter.
8. **Figure 8 — Search history:** show recent queries and the clear-history action.
9. **Figure 9 — Tree demo:** show traversal lists and tree statistics.
10. **Figure 10 — Graph demo:** show vertex/edge counts and BFS/DFS order.
11. **Figure 11 — Sorting demo:** show selected algorithm, sort key, and result order.
12. **Figure 12 — Search comparison:** show counts and explain the matching-semantics limitation.
13. **Figure 13 — Similar memories:** show title matches and similarity scores.
14. **Figure 14 — Pattern demonstration:** use a short harmless pattern and explain the ten-result cap.
15. **Figure 15 — Teacher dashboard:** show announcement creation and existing announcements.

## Suggested oral demonstration sequence

1. Start the application and open the login page.
2. Register a demonstration student with non-sensitive sample credentials.
3. Add one note, one sample password-strength item using fictional text, and one harmless sample photo.
4. Search for a title and apply a type filter.
5. Open one memory, then demonstrate deletion only with disposable sample data.
6. Visit the tree, graph, sorting, search-comparison, similarity, and pattern pages.
7. Log out and register or use a demonstration teacher account.
8. Post an announcement using automatic priority, then show the student announcement list.
9. Explain the current security limitations and proposed enhancements honestly.

---

## END OF PROJECT DOCUMENTATION
