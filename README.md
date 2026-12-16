# End-to-End GitHub Actions CI/CD Workflow

## 1. Project objective

This demo implements a CI/CD workflow that checks out Java source code, builds and tests it, performs source-code security analysis and dependency vulnerability analysis, publishes downloadable artifacts, and reports workflow results.

> This starter project demonstrates CI, security validation, artifact publishing, and notifications. It does not deploy to a server or cloud environment.

## 2. Technology stack

- GitHub and GitHub Actions
- YAML workflow configuration
- Java 17 and Maven
- GitHub CodeQL for source-code security analysis (SAST)
- OWASP Dependency-Check for Software Composition Analysis (SCA)
- GitHub Actions artifacts
- Optional SMTP email notification

## 3. Workflow stages

1. **Checkout:** `actions/checkout` retrieves the repository source.
2. **Build and test:** Maven compiles the Java application and runs JUnit tests.
3. **SAST:** CodeQL analyzes Java source code for security issues.
4. **SCA:** OWASP Dependency-Check inspects third-party dependencies for known vulnerabilities and creates an HTML report.
5. **Artifacts:** The application JAR and SCA report are uploaded to the workflow run.
6. **Notification:** The workflow summary records each job result. Email is optional and requires SMTP secrets.

## 4. Repository structure

```text
github-actions-cicd-demo/
├── .github/
│   └── workflows/
│       └── ci-cd.yml
├── src/
│   ├── main/java/com/example/App.java
│   └── test/java/com/example/AppTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## 5. Run locally

Prerequisites: Git, JDK 17, and Maven 3.9 or later.

```bash
mvn clean verify
java -jar target/github-actions-cicd-demo-1.0.0.jar
```

Expected application output:

```text
Hello, DevOps!
```

Generate the SCA report locally:

```bash
mvn org.owasp:dependency-check-maven:10.0.4:check
```

The report is normally written to `target/dependency-check-report.html`. The first scan may take several minutes while vulnerability data is downloaded. An NVD API key can improve update speed; store it as a GitHub Actions secret and do not commit it to source control.

## 6. Branching strategy

- `main`: stable, reviewed code.
- `develop`: integration branch for completed work.
- `feature/<short-description>`: individual changes, for example `feature/add-health-check`.

Recommended flow:

```text
feature/* -> pull request -> develop -> pull request -> main
```

Protect `main` and `develop` in repository settings. Require pull requests and passing checks where repository settings and plan support them. The workflow runs on pushes to `main`, `develop`, and `feature/**`, and on pull requests targeting `main` or `develop`.

## 7. GitHub setup

1. Create a new GitHub repository, for example `github-actions-cicd-demo`.
2. Upload/push the project files to the repository.
3. Ensure `.github/workflows/ci-cd.yml` is present on the default branch.
4. Open **Actions** and select **End-to-End GitHub Actions CI/CD**.
5. Run the workflow using **Run workflow**, or push a commit.
6. Open a run to inspect each job and its logs.
7. Download `application-jar` and `dependency-check-report` from the run's **Artifacts** section.

## 8. Optional email notification secrets

In **Settings → Secrets and variables → Actions → New repository secret**, add:

- `SMTP_SERVER`: your SMTP host.
- `SMTP_PORT`: usually `587` for STARTTLS, depending on provider.
- `SMTP_USERNAME`: SMTP account username.
- `SMTP_PASSWORD`: SMTP password or provider-issued app password.
- `NOTIFY_TO`: destination email address.

Do not put passwords or tokens in YAML or commit them to Git. If these secrets are not configured, the workflow summary still provides notification details.

## 9. Evidence / screenshots to capture

Capture these from your own GitHub repository after running the workflow:

1. Workflow YAML visible in `.github/workflows/ci-cd.yml`.
2. Actions run showing all jobs.
3. Build and test job with successful Maven output.
4. Branch list showing `main`, `develop`, and a feature branch.
5. CodeQL result in the repository Security tab or Code Scanning page.
6. Downloaded OWASP Dependency-Check HTML report.
7. Workflow run Artifacts section showing the JAR and SCA report.
8. Workflow summary showing stage results; capture an email only if SMTP is configured.

Do not use fabricated screenshots or claim a scan passed unless the actual run confirms it.

## 10. Important notes and troubleshooting

- GitHub Actions is YAML-based; Jenkins scripted pipelines use Groovy. They are different pipeline implementations.
- CodeQL results may take time to appear in the Security tab. Ensure code-scanning permissions are enabled and the workflow has the required permissions.
- OWASP Dependency-Check may take time on its first run because it downloads vulnerability data. If the NVD service rate-limits requests, configure an NVD API key as a secret and pass it securely to the scan command.
- The SCA step is configured with `continue-on-error: true` so the report upload and notification can still run. Inspect the scan log and report; do not interpret a completed workflow as proof that there are no vulnerabilities.
- The sample uses pinned major versions for GitHub Actions. Review and update action versions as part of repository maintenance.
- No deployment stage is included because deployment is not listed in the supplied assignment.

## 11. Completion checklist

- [ ] GitHub Actions YAML file
- [ ] Build execution screenshots
- [ ] Branching strategy
- [ ] Security scan report
- [ ] SCA report
- [ ] Downloadable artifacts
- [ ] Notification configuration
- [ ] README documentation
Testing pull request trigger from github actions
