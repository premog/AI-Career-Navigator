# 🧭 AI Career Navigator

An AI-powered career analysis tool that scans your resume, identifies your skills, and creates a **personalized week-by-week learning roadmap** to help you land your dream role.

![Java](https://img.shields.io/badge/Java-25-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.3-brightgreen?style=flat-square&logo=springboot)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)

---

## ✨ Features

| Feature | Description |
|---|---|
| 📄 **Resume Parsing** | Upload PDF, DOCX, or TXT resumes — text is extracted automatically |
| 🔍 **Skill Detection** | Identifies 60+ technical skills using keyword matching with alias support |
| 📊 **Gap Analysis** | Compares your skills against role requirements and highlights what's missing |
| 💯 **Job Readiness Score** | See your readiness percentage at a glance with an animated progress ring |
| 🗺️ **Week-by-Week Roadmap** | Get a personalized plan with curated **free resources** and **mini projects** |
| 🎯 **6 Career Roles** | SDE, AI/ML Engineer, DevOps Engineer, Data Scientist, Frontend Dev, Backend Dev |

---

## 🖥️ Screenshots

### Landing Page
- Modern dark-mode UI with glassmorphism design
- Drag & drop resume upload
- Role selector dropdown

### Results Dashboard
- Skills Analysis (matched ✅ vs missing ⚠️)
- Animated job readiness percentage ring
- Expandable week-by-week roadmap with free resources & mini project ideas

---

## 🚀 Quick Start

### Prerequisites
- **Java 21+** installed ([Download JDK](https://www.oracle.com/java/technologies/downloads/))

### Run Locally
```bash
# Clone the repo
git clone https://github.com/premog/AI-Career-Navigator.git
cd AI-Career-Navigator

# Run with Maven Wrapper (no Maven install needed)
# On Windows:
mvnw.cmd spring-boot:run

# On macOS/Linux:
./mvnw spring-boot:run
```

Then open **http://localhost:8080** in your browser.

---

## 🏗️ Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 25 |
| **Framework** | Spring Boot 3.4.3 |
| **Template Engine** | Thymeleaf |
| **Resume Parsing** | Apache PDFBox (PDF) + Apache POI (DOCX) |
| **Skill Analysis** | Keyword-based NLP with alias matching |
| **Frontend** | HTML, CSS, JavaScript |
| **Build** | Maven Wrapper (bundled) |

---

## 📁 Project Structure

```
AI-Career-Navigator/
├── pom.xml
├── mvnw.cmd
├── src/main/java/com/careernavigator/
│   ├── ResumeAnalyzerApplication.java      # Spring Boot entry point
│   ├── controller/
│   │   └── CareerController.java           # Web endpoints
│   ├── model/
│   │   ├── AnalysisResult.java             # Analysis data model
│   │   └── RoadmapWeek.java                # Roadmap week model
│   └── service/
│       ├── ResumeParserService.java        # PDF/DOCX/TXT parsing
│       ├── SkillDatabase.java              # Role definitions & resources
│       ├── SkillExtractorService.java      # Skill detection engine
│       ├── GapAnalysisService.java         # Gap & readiness calculator
│       └── RoadmapService.java             # Week-by-week roadmap generator
└── src/main/resources/
    ├── application.properties
    ├── templates/
    │   ├── index.html                      # Landing page
    │   └── results.html                    # Results dashboard
    └── static/
        ├── css/style.css                   # Dark theme styles
        └── js/app.js                       # Animations & interactivity
```

---

## 🎯 Supported Roles & Skills

| Role | Sample Skills |
|---|---|
| **SDE** | Java, Python, C++, DSA, System Design, SQL, Git, REST APIs, OOP, Spring Boot |
| **AI/ML Engineer** | Python, TensorFlow, PyTorch, Scikit-learn, NLP, Deep Learning, MLOps |
| **DevOps Engineer** | Docker, Kubernetes, CI/CD, AWS, Terraform, Ansible, Linux, Monitoring |
| **Data Scientist** | Python, Pandas, NumPy, SQL, Statistics, ML, Tableau, Data Visualization |
| **Frontend Developer** | HTML, CSS, JavaScript, React, TypeScript, Next.js, Tailwind, Figma |
| **Backend Developer** | Java, Node.js, SQL, NoSQL, GraphQL, Spring Boot, Microservices, Docker |

---

## 🛠️ How It Works

1. **Upload** → Your resume is parsed to extract raw text
2. **Detect** → Skills are identified using keyword matching with 60+ skill aliases
3. **Analyze** → Your skills are compared against the target role's requirements
4. **Score** → Job readiness percentage = (matched skills / required skills) × 100
5. **Roadmap** → Missing skills are organized into a week-by-week learning plan with free resources and mini projects

---

## 🌐 Deployment

This app is deployed on **Railway**. To deploy your own:

1. Fork this repo
2. Go to [railway.app](https://railway.app) → New Project → Deploy from GitHub
3. Connect your forked repo
4. Add variable: `PORT` = `8080`
5. Railway auto-detects Spring Boot and deploys!

---

## 🤝 Contributing

Contributions are welcome! Some ideas:
- Add more career roles (Cybersecurity, Mobile Dev, Cloud Architect)
- Integrate AI APIs for smarter skill extraction
- Add PDF export for the roadmap
- Add user authentication and history

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

<p align="center">Built with ❤️ by <a href="https://github.com/premog">Prem</a></p>
