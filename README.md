# Votezy | Online Voting System

Votezy is a full-stack Java project that follows a vote from a browser form to a MySQL record. Users can register voters, manage candidates, cast a vote and view a named result. Spring Boot serves the web pages and REST API together on port `8081`.

[Run locally](#run-locally) · [Try a sample election](#try-a-sample-election) · [REST API](#rest-api) · [Roadmap](#roadmap)

> **Demo scope**  
> Use fictional data only. Votezy accepts a voter ID without verifying identity and displays voter IDs alongside candidate choices. It is designed for local learning and demonstrations.

## How a vote is recorded

The browser sends two IDs to `POST /api/votes/casteVote`. The service checks that both records exist and that the voter has not already voted. It then saves the vote, increments the candidate’s count and marks the voter as having voted in one transaction. A unique constraint on `voter_id` provides a second check against duplicate votes.

```mermaid
sequenceDiagram
    participant UI as Voting page
    participant API as VotingController
    participant S as VoteService
    participant DB as MySQL
    UI->>API: Submit voter and candidate IDs
    API->>S: Cast vote
    S->>DB: Look up voter and candidate
    DB-->>S: Return records
    alt Voter has already voted
        S-->>API: Reject duplicate
        API-->>UI: 403 Forbidden
    else Eligible voter and valid candidate
        S->>DB: Save vote and update both records
        DB-->>S: Commit transaction
        S-->>API: Return saved vote
        API-->>UI: 201 Created
    end
```

## Technology and project structure

| Layer | Technologies | Source |
| --- | --- | --- |
| Browser | HTML, CSS, Bootstrap, JavaScript Fetch API, SweetAlert2 | [Pages and assets](src/main/resources/static/) |
| HTTP API | Java 21, Spring Boot, Spring MVC, Jakarta Validation | [Controllers](src/main/java/agrawal/ashutosh/controller/) and [DTOs](src/main/java/agrawal/ashutosh/dto/) |
| Business logic | Spring services and Jakarta Transactions | [Services](src/main/java/agrawal/ashutosh/service/) |
| Persistence | Spring Data JPA, Hibernate, MySQL | [Entities](src/main/java/agrawal/ashutosh/entity/) and [repositories](src/main/java/agrawal/ashutosh/repository/) |
| Build | Maven Wrapper and Lombok | [pom.xml](pom.xml) |

## Run locally

Install **JDK 21**, **MySQL Server** and **Git**. The repository includes the Maven Wrapper. The browser loads Bootstrap and SweetAlert2 from a CDN, so keep an internet connection available for the demo.

### 1. Clone the repository

```bash
git clone https://github.com/Ashutosh1448/Votezy-Online-Voting-System.git
cd Votezy-Online-Voting-System
```

### 2. Create the database

Run this in MySQL Workbench or the MySQL client.

```sql
CREATE DATABASE IF NOT EXISTS votezy_db;
```

Use a MySQL account with permission to create and update tables in this database. Hibernate updates the schema on startup.

### 3. Configure the connection

[application.properties](src/main/resources/application.properties) reads these environment variables.

| Variable | Value |
| --- | --- |
| `DB_USERNAME` | Required. Your local MySQL username |
| `DB_PASSWORD` | Required. The password for that account |
| `DB_URL` | Optional. Defaults to `jdbc:mysql://localhost:3306/votezy_db` |

**Spring Tool Suite** — Import the repository through **File → Import → Maven → Existing Maven Projects**. Open **Run → Run Configurations → Spring Boot App**, select or create the configuration for `VotezyApplication`, then add the variables under **Environment**. Select **Apply → Run**.

**Command line** — Set the variables in your shell or local environment, then run the command for your platform from the directory containing `pom.xml`.

| Platform | Command |
| --- | --- |
| Windows CMD or PowerShell | `.\mvnw.cmd spring-boot:run` |
| macOS or Linux | `sh ./mvnw spring-boot:run` |

Keep credentials out of source control. Once the console shows `Started VotezyApplication`, open [localhost:8081](http://localhost:8081/).

## Try a sample election

Start with an empty demo database. This walkthrough checks the full voting flow, including duplicate rejection.

1. Open **Voters** and register three fictional voters with distinct email addresses. Note their assigned IDs.
2. Open **Candidates** and add **Asha** and **Kabir**. Note each candidate’s ID.
3. Open **Voting**. Cast two votes for Asha and one for Kabir, using a different voter ID each time.
4. Submit a second vote with the first voter ID. The API should return `403 Forbidden` and the total should stay at three.
5. Open **Results**, enter `Campus Demo` and select **Search**. The first request for a new name declares and saves the result.

**Expected outcome** — The result shows three total votes, Asha’s candidate ID as the winner and two votes for the winner.

> **How results work**  
> All candidates and votes share one tally. An election name labels a saved result. Entering another name does not reset the tally. Declaring a result leaves voting open, so finish casting votes before declaring the result. The saved total and the winner’s current count may diverge if voting continues.

## REST API

All paths are relative to `http://localhost:8081`. Send JSON request bodies with `Content-Type: application/json`. The paths and field names below preserve the spelling used by the Java controllers and DTOs.

| Action | Method | Path |
| --- | --- | --- |
| Register a voter | POST | `/api/voters/register` |
| List voters | GET | `/api/voters/findAllVoter` |
| Find a voter | GET | `/api/voters/findVoter/{id}` |
| Update a voter | PUT | `/api/voters/update/{id}` |
| Delete a voter | DELETE | `/api/voters/delete/{id}` |
| Add a candidate | POST | `/api/candidates/add` |
| List candidates | GET | `/api/candidates/getAll` |
| Find a candidate | GET | `/api/candidates/findCandidate/{id}` |
| Update a candidate | PUT | `/api/candidates/update/{id}` |
| Delete a candidate | DELETE | `/api/candidates/delete/{id}` |
| Cast a vote | POST | `/api/votes/casteVote` |
| List votes | GET | `/api/votes/getAll` |
| Declare or retrieve a named result | POST | `/api/results/declare` |
| List saved results | GET | `/api/results/all` |

### Sample request bodies

Use the IDs returned by your own registration requests.

| Operation | JSON body |
| --- | --- |
| Register a voter | `{"name":"Demo Voter","email":"voter1@example.com"}` |
| Add a candidate | `{"name":"Asha","party":"Independent"}` |
| Cast a vote | `{"voterid":1,"candidateid":2}` |
| Declare a result | `{"electionname":"Campus Demo"}` |

The vote request uses `candidateid`, while the vote list returns `candidateId`. The frontend needs to preserve this difference when rendering the table.

## Roadmap

- Verify voter identity, restrict administrative actions and protect ballot privacy.
- Give each election its own candidates, voting period and voter eligibility rules.
- Handle ties explicitly and preserve final vote totals when an election closes.
- Test duplicate submissions, concurrent voting and result calculations with automated integration tests.

## Credits

**[Ashutosh Agrawal](https://github.com/Ashutosh1448)** — Spring Boot backend, MySQL persistence and frontend integration.

**[Arpit001-cell](https://github.com/Arpit001-cell/Votezy-Application)** — Original frontend used as the basis for the Votezy interface.
