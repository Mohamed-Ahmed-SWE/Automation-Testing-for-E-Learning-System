# Automation Testing for an E-Learning System

Nine automated tests for an e-learning site. They open a real browser with [Selenium](https://www.selenium.dev/), then register, log in and add users like a person. It was a project for the **Software Testing** course.

![All nine tests pass](docs/screenshots/result.png)

## Demo video



https://github.com/user-attachments/assets/abecdea8-c1dc-4984-b0da-1b72979b61f4


[Watch the demo](docs/demo.mp4)

## The tests

| Group | Test | The site must |
|---|---|---|
| Registration | A new user | Let the user in |
| | A wrong email | Show an error |
| | An email that is already registered | Show an error |
| Login | A correct password | Let the user in |
| | A wrong email | Show an error |
| | A wrong password | Show an error |
| User creation (admin) | A new user | Add the user to the page |
| | A wrong email | Show an error |
| | An email that is already registered | Show an error |

## Screenshots

| A wrong password | The admin adds a user |
|---|---|
| ![The login page shows an error](docs/screenshots/login.png) | ![The users page shows the new user](docs/screenshots/users.png) |

## How to run

You need:

- [Java 17 or newer](https://adoptium.net/) (the JDK)
- Chrome or Edge
- The internet, for the first run. It downloads Maven, Selenium and the driver of the browser

On Windows:

```powershell
.\mvnw.cmd test
```

On Linux or macOS:

```bash
./mvnw test
```

You do not need a site. The tests start a small demo site on your computer, and close it when they finish.

| Option | What it does |
|---|---|
| `"-Dbrowser=edge"` | Uses Edge. Chrome is the default |
| `"-Dshow=true"` | Shows the browser while it works |
| `"-Dsite=http://localhost:8000"` | Tests a real site instead of the demo |

## Test the real site

The tests were written for [this e-learning site](https://github.com/Mohamed-Ahmed-SWE/e_learning) by [abdelrhmanmahdY](https://github.com/abdelrhmanmahdY/e_learning). Use a test copy of it, because the tests add new users.

1. Run the site on your computer. Its README explains how.
2. Set the email and password of its admin, then start the tests:

```powershell
$env:ADMIN_EMAIL = "the admin's email"
$env:ADMIN_PASSWORD = "the admin's password"
.\mvnw.cmd test "-Dsite=http://localhost:8000"
```

## How it works

```mermaid
flowchart LR
    Tests[The nine tests] --> Pages[Page objects] --> Browser[Chrome or Edge]
    Browser --> Demo[Demo site]
    Browser -.-> Real[Real site]
```

| Part | Its job |
|---|---|
| `LoginTests`, `RegistrationTests`, `UserCreationTests` | What must happen |
| `pages/` | Where the fields and buttons are (the Page Object pattern) |
| `SiteTest` | Opens a new browser for every test, and always closes it |
| `site/` | The demo site |

The tests use a new user every time, so you can run them again and again.

## Team

- Mohamed Ahmed
- Abdelrahman Mahdy
- Fady Mahrous
- Kirellos

## License

[MIT](LICENSE)
