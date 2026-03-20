package com.careernavigator.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SkillDatabase {

    private final Map<String, List<String>> roleSkills = new LinkedHashMap<>();
    private final Map<String, String> skillResources = new LinkedHashMap<>();
    private final Map<String, String> skillProjects = new LinkedHashMap<>();
    private final Map<String, List<String>> skillAliases = new HashMap<>();

    public SkillDatabase() {
        initRoles();
        initResources();
        initProjects();
        initAliases();
    }

    private void initRoles() {
        roleSkills.put("SDE", Arrays.asList(
            "Java", "Python", "C++", "Data Structures", "Algorithms", "System Design",
            "SQL", "Git", "REST APIs", "OOP", "Design Patterns", "Linux",
            "Spring Boot", "Microservices", "Docker", "Unit Testing"));

        roleSkills.put("AI/ML Engineer", Arrays.asList(
            "Python", "TensorFlow", "PyTorch", "Scikit-learn", "Machine Learning",
            "Deep Learning", "NLP", "Computer Vision", "Mathematics", "Statistics",
            "Pandas", "NumPy", "Data Preprocessing", "Model Deployment", "MLOps", "Git"));

        roleSkills.put("DevOps Engineer", Arrays.asList(
            "Docker", "Kubernetes", "CI/CD", "AWS", "Azure", "Linux", "Terraform",
            "Ansible", "Jenkins", "Git", "Bash Scripting", "Monitoring",
            "Networking", "Security", "Python", "Nginx"));

        roleSkills.put("Data Scientist", Arrays.asList(
            "Python", "R", "Pandas", "NumPy", "SQL", "Statistics", "Machine Learning",
            "Data Visualization", "Tableau", "Scikit-learn", "Deep Learning",
            "Feature Engineering", "A/B Testing", "Git", "Jupyter", "Storytelling"));

        roleSkills.put("Frontend Developer", Arrays.asList(
            "HTML", "CSS", "JavaScript", "React", "TypeScript", "Responsive Design",
            "Git", "REST APIs", "Redux", "Next.js", "Tailwind CSS",
            "Web Accessibility", "Performance Optimization", "Testing", "Figma", "UI/UX"));

        roleSkills.put("Backend Developer", Arrays.asList(
            "Java", "Python", "Node.js", "SQL", "NoSQL", "REST APIs", "GraphQL",
            "Spring Boot", "Microservices", "Docker", "Git", "Authentication",
            "Caching", "Message Queues", "Linux", "System Design"));
    }

    private void initResources() {
        skillResources.put("Java", "☕ Java Tutorial - Programming with Mosh (YouTube) | 📘 Java MOOC (mooc.fi) | 🎓 Java Programming - Codecademy");
        skillResources.put("Python", "🐍 Python for Beginners - Mosh (YouTube) | 📘 Automate the Boring Stuff (free book) | 🎓 CS50P - Harvard (edX)");
        skillResources.put("C++", "📘 LearnCpp.com (free) | 🎥 C++ Tutorial - freecodecamp (YouTube) | 🎓 C++ Nanodegree concepts - Udacity");
        skillResources.put("Data Structures", "📘 DSA - GeeksforGeeks | 🎥 DSA Full Course - Abdul Bari (YouTube) | 💻 NeetCode 150 (neetcode.io)");
        skillResources.put("Algorithms", "📘 DSA - GeeksforGeeks | 🎥 Algorithms - Abdul Bari (YouTube) | 💻 LeetCode Free Problems");
        skillResources.put("System Design", "🎥 System Design - Gaurav Sen (YouTube) | 📘 System Design Primer (GitHub) | 🎓 Grokking System Design (free notes)");
        skillResources.put("SQL", "📘 SQLBolt (free interactive) | 🎥 SQL Tutorial - Mosh (YouTube) | 💻 HackerRank SQL Challenges");
        skillResources.put("Git", "📘 Git Handbook - GitHub Docs | 🎥 Git & GitHub - Kunal Kushwaha (YouTube) | 💻 Learn Git Branching (interactive)");
        skillResources.put("REST APIs", "🎥 REST API Concepts - Mosh (YouTube) | 📘 RESTful API Design - Microsoft Docs | 💻 Postman Learning Center");
        skillResources.put("OOP", "🎥 OOP in Java - Kunal Kushwaha (YouTube) | 📘 OOP Concepts - GeeksforGeeks | 🎓 Object-Oriented Design - Coursera");
        skillResources.put("Design Patterns", "📘 Refactoring Guru (free) | 🎥 Design Patterns - Christopher Okhravi (YouTube) | 📘 Head First Design Patterns summary");
        skillResources.put("Linux", "📘 Linux Journey (free) | 🎥 Linux for Beginners - NetworkChuck (YouTube) | 💻 OverTheWire Bandit (practice)");
        skillResources.put("Spring Boot", "🎥 Spring Boot Tutorial - Amigoscode (YouTube) | 📘 Spring.io Guides (free) | 🎓 Spring Boot - Baeldung");
        skillResources.put("Microservices", "🎥 Microservices - freecodecamp (YouTube) | 📘 Microservices.io patterns | 🎓 Building Microservices - Sam Newman (summary)");
        skillResources.put("Docker", "🎥 Docker Tutorial - TechWorld with Nana (YouTube) | 📘 Docker Docs Get Started | 💻 Play with Docker (labs)");
        skillResources.put("Unit Testing", "🎥 JUnit 5 - Amigoscode (YouTube) | 📘 Testing in Spring Boot - Baeldung | 💻 Exercism.io test-driven exercises");

        skillResources.put("TensorFlow", "🎥 TensorFlow in 10 Hours - freecodecamp (YouTube) | 📘 TensorFlow Official Tutorials | 🎓 DeepLearning.AI TF Course (Coursera audit)");
        skillResources.put("PyTorch", "🎥 PyTorch for Deep Learning - freecodecamp (YouTube) | 📘 PyTorch Official Tutorials | 🎓 fast.ai (free)");
        skillResources.put("Scikit-learn", "📘 Scikit-learn Documentation Tutorials | 🎥 ML with Scikit-learn - Data School (YouTube) | 🎓 Google ML Crash Course");
        skillResources.put("Machine Learning", "🎓 Andrew Ng ML Course (Coursera audit) | 🎥 ML Full Course - freecodecamp (YouTube) | 📘 Google ML Crash Course (free)");
        skillResources.put("Deep Learning", "🎓 Deep Learning Specialization - Andrew Ng (Coursera audit) | 🎥 Deep Learning - 3Blue1Brown (YouTube) | 📘 fast.ai (free)");
        skillResources.put("NLP", "🎓 NLP Specialization - DeepLearning.AI (Coursera audit) | 🎥 NLP with Transformers - HuggingFace (YouTube) | 📘 HuggingFace Course (free)");
        skillResources.put("Computer Vision", "🎥 OpenCV Python - freecodecamp (YouTube) | 🎓 CS231n Stanford (free lectures) | 📘 PyImageSearch tutorials");
        skillResources.put("Mathematics", "🎥 Essence of Linear Algebra - 3Blue1Brown (YouTube) | 📘 Khan Academy Math | 🎓 Mathematics for ML - Imperial College (Coursera audit)");
        skillResources.put("Statistics", "🎥 Statistics - Khan Academy (YouTube) | 📘 Seeing Theory (interactive) | 🎓 Statistics with Python - Coursera audit");
        skillResources.put("Pandas", "📘 Pandas Documentation Tutorials | 🎥 Pandas Tutorial - Corey Schafer (YouTube) | 💻 Kaggle Learn Pandas (free)");
        skillResources.put("NumPy", "📘 NumPy Quickstart Tutorial | 🎥 NumPy - Keith Galli (YouTube) | 💻 Kaggle Learn (free)");
        skillResources.put("Data Preprocessing", "🎥 Data Cleaning - Kaggle (YouTube) | 📘 Kaggle Learn Data Cleaning | 💻 Hands-on with Pandas exercises");
        skillResources.put("Model Deployment", "🎥 ML Model Deployment - Krish Naik (YouTube) | 📘 MLflow Documentation | 💻 Streamlit tutorials");
        skillResources.put("MLOps", "🎥 MLOps Course - DataTalks.Club (YouTube) | 📘 MLOps Guide - ml-ops.org | 🎓 Made With ML (free)");

        skillResources.put("Kubernetes", "🎥 Kubernetes - TechWorld with Nana (YouTube) | 📘 Kubernetes.io tutorials | 💻 KillerCoda interactive labs");
        skillResources.put("CI/CD", "🎥 GitHub Actions - TechWorld with Nana (YouTube) | 📘 GitHub Actions Docs | 💻 GitLab CI/CD tutorial");
        skillResources.put("AWS", "🎓 AWS Cloud Practitioner - freecodecamp (YouTube) | 📘 AWS Free Tier + Docs | 💻 AWS Skill Builder (free)");
        skillResources.put("Azure", "🎓 Azure Fundamentals - Microsoft Learn (free) | 🎥 Azure - freecodecamp (YouTube) | 💻 Azure Free Account labs");
        skillResources.put("Terraform", "🎥 Terraform - TechWorld with Nana (YouTube) | 📘 HashiCorp Learn (free) | 💻 Terraform Registry examples");
        skillResources.put("Ansible", "🎥 Ansible - TechWorld with Nana (YouTube) | 📘 Ansible Docs Getting Started | 💻 KillerCoda Ansible labs");
        skillResources.put("Jenkins", "🎥 Jenkins Tutorial - TechWorld with Nana (YouTube) | 📘 Jenkins.io tutorials | 💻 Jenkins Pipeline examples");
        skillResources.put("Bash Scripting", "📘 Bash Guide - tldp.org | 🎥 Bash Scripting - freecodecamp (YouTube) | 💻 Exercism.io Bash track");
        skillResources.put("Monitoring", "🎥 Prometheus & Grafana - TechWorld with Nana (YouTube) | 📘 Grafana tutorials | 💻 Play with Grafana sandbox");
        skillResources.put("Networking", "🎥 Computer Networking - Kunal Kushwaha (YouTube) | 📘 Networking - Cisco NetAcad (free) | 💻 Cisco Packet Tracer");
        skillResources.put("Security", "📘 OWASP Top 10 | 🎥 Cybersecurity - NetworkChuck (YouTube) | 💻 TryHackMe (free rooms)");
        skillResources.put("Nginx", "📘 Nginx Docs & Guides | 🎥 Nginx - TechWorld with Nana (YouTube) | 💻 DigitalOcean Nginx tutorials");

        skillResources.put("R", "🎥 R Programming - freecodecamp (YouTube) | 📘 R for Data Science (free book) | 🎓 R Programming - Coursera (audit)");
        skillResources.put("Data Visualization", "🎥 Matplotlib & Seaborn - Corey Schafer (YouTube) | 📘 Python Graph Gallery | 💻 Kaggle Learn Data Viz");
        skillResources.put("Tableau", "🎓 Tableau Public Training (free) | 🎥 Tableau - freecodecamp (YouTube) | 💻 Tableau Public Gallery");
        skillResources.put("Feature Engineering", "📘 Kaggle Learn Feature Engineering | 🎥 Feature Engineering - Krish Naik (YouTube) | 💻 Kaggle Competitions practice");
        skillResources.put("A/B Testing", "📘 Evan Miller A/B Testing Guide | 🎥 A/B Testing - DataCamp (YouTube) | 🎓 Google Analytics Academy");
        skillResources.put("Jupyter", "📘 Jupyter Documentation | 🎥 Jupyter Notebook Tutorial - Corey Schafer (YouTube) | 💻 Google Colab (free)");
        skillResources.put("Storytelling", "🎥 Data Storytelling - Cole Knaflic (YouTube) | 📘 Storytelling with Data (summary) | 💻 Practice with Kaggle datasets");

        skillResources.put("HTML", "📘 MDN HTML Guide | 🎥 HTML Full Course - freecodecamp (YouTube) | 💻 freeCodeCamp HTML challenges");
        skillResources.put("CSS", "📘 MDN CSS Guide | 🎥 CSS Tutorial - Kevin Powell (YouTube) | 💻 CSS Battle (cssbattle.dev)");
        skillResources.put("JavaScript", "📘 javascript.info (free) | 🎥 JavaScript - freecodecamp (YouTube) | 💻 freeCodeCamp JS challenges");
        skillResources.put("React", "📘 React Official Docs (react.dev) | 🎥 React Course - Scrimba (free) | 💻 freeCodeCamp React challenges");
        skillResources.put("TypeScript", "📘 TypeScript Handbook (typescriptlang.org) | 🎥 TypeScript - Matt Pocock (YouTube) | 💻 Type Challenges (GitHub)");
        skillResources.put("Responsive Design", "🎥 Responsive Web Design - Kevin Powell (YouTube) | 📘 MDN Responsive Design Guide | 💻 freeCodeCamp RWD cert");
        skillResources.put("Redux", "📘 Redux Toolkit Docs | 🎥 Redux Tutorial - Mosh (YouTube) | 💻 Redux Essentials tutorial");
        skillResources.put("Next.js", "📘 Next.js Learn (nextjs.org/learn) | 🎥 Next.js - Sonny Sangha (YouTube) | 💻 Vercel templates");
        skillResources.put("Tailwind CSS", "📘 Tailwind CSS Docs | 🎥 Tailwind CSS - Traversy Media (YouTube) | 💻 Tailwind Play (play.tailwindcss.com)");
        skillResources.put("Web Accessibility", "📘 WAI Web Accessibility Tutorials | 🎥 Accessibility - Google (YouTube) | 💻 axe DevTools (free)");
        skillResources.put("Performance Optimization", "📘 web.dev Performance Guide | 🎥 Web Performance - Google (YouTube) | 💻 Lighthouse audits");
        skillResources.put("Testing", "🎥 Testing React Apps - Academind (YouTube) | 📘 Testing Library Docs | 💻 Jest official tutorials");
        skillResources.put("Figma", "📘 Figma Learn (free) | 🎥 Figma Tutorial - DesignCourse (YouTube) | 💻 Figma Community templates");
        skillResources.put("UI/UX", "🎥 UI/UX Course - Google (Coursera audit) | 📘 Laws of UX (lawsofux.com) | 💻 Daily UI Challenge");

        skillResources.put("Node.js", "🎥 Node.js - Mosh (YouTube) | 📘 Node.js Docs Guides | 💻 freeCodeCamp Node challenges");
        skillResources.put("NoSQL", "📘 MongoDB University (free) | 🎥 MongoDB - Traversy Media (YouTube) | 💻 MongoDB Atlas free tier");
        skillResources.put("GraphQL", "📘 GraphQL.org Learn | 🎥 GraphQL - The Net Ninja (YouTube) | 💻 Apollo GraphQL tutorials");
        skillResources.put("Authentication", "🎥 Auth - Web Dev Simplified (YouTube) | 📘 OAuth 2.0 Guide - Auth0 | 💻 Implement JWT auth project");
        skillResources.put("Caching", "📘 Redis Documentation | 🎥 Redis - TechWorld with Nana (YouTube) | 💻 Redis free tier labs");
        skillResources.put("Message Queues", "🎥 RabbitMQ - TechWorld with Nana (YouTube) | 📘 Apache Kafka Documentation | 💻 CloudAMQP free tier");
    }

    private void initProjects() {
        skillProjects.put("Java", "Build a Library Management System with console I/O");
        skillProjects.put("Python", "Create a CLI Expense Tracker with file persistence");
        skillProjects.put("C++", "Implement a Memory-efficient Data Structure library");
        skillProjects.put("Data Structures", "Implement Stack, Queue, LinkedList, BST from scratch");
        skillProjects.put("Algorithms", "Solve 50 LeetCode problems (Easy→Medium) and document solutions");
        skillProjects.put("System Design", "Design a URL Shortener system and document the architecture");
        skillProjects.put("SQL", "Build a Student Database with complex queries and joins");
        skillProjects.put("Git", "Contribute to an open-source project with proper branching strategy");
        skillProjects.put("REST APIs", "Build a RESTful Todo API with CRUD operations");
        skillProjects.put("OOP", "Design a Banking System using OOP principles");
        skillProjects.put("Design Patterns", "Refactor a project to use Strategy, Observer, and Factory patterns");
        skillProjects.put("Linux", "Set up a Linux server and deploy a web application");
        skillProjects.put("Spring Boot", "Build a Blog REST API with Spring Boot + JPA");
        skillProjects.put("Microservices", "Create 2 microservices that communicate via REST");
        skillProjects.put("Docker", "Containerize an existing app with Docker and Docker Compose");
        skillProjects.put("Unit Testing", "Write unit tests for an existing project achieving 80%+ coverage");

        skillProjects.put("TensorFlow", "Build an image classifier using TensorFlow/Keras");
        skillProjects.put("PyTorch", "Create a text sentiment analyzer with PyTorch");
        skillProjects.put("Scikit-learn", "Build a house price predictor with regression models");
        skillProjects.put("Machine Learning", "End-to-end ML project: data → model → evaluation → report");
        skillProjects.put("Deep Learning", "Build a handwritten digit recognizer (MNIST)");
        skillProjects.put("NLP", "Create a spam email classifier using NLP techniques");
        skillProjects.put("Computer Vision", "Build a real-time face detection app with OpenCV");
        skillProjects.put("Mathematics", "Implement linear regression from scratch using NumPy");
        skillProjects.put("Statistics", "Perform statistical analysis on a real-world dataset");
        skillProjects.put("Pandas", "Clean and analyze a messy Kaggle dataset");
        skillProjects.put("NumPy", "Implement matrix operations and a basic neural network from scratch");
        skillProjects.put("Data Preprocessing", "Build a data cleaning pipeline for a raw CSV dataset");
        skillProjects.put("Model Deployment", "Deploy an ML model as a REST API with Flask/Streamlit");
        skillProjects.put("MLOps", "Set up an ML pipeline with experiment tracking (MLflow)");

        skillProjects.put("Kubernetes", "Deploy a multi-container app to a local Kubernetes cluster");
        skillProjects.put("CI/CD", "Set up a GitHub Actions pipeline for automated testing & deploy");
        skillProjects.put("AWS", "Deploy a web app on AWS EC2 with S3 for storage");
        skillProjects.put("Azure", "Deploy a web app using Azure App Service");
        skillProjects.put("Terraform", "Provision cloud infrastructure (VPC, EC2, RDS) with Terraform");
        skillProjects.put("Ansible", "Automate server setup with Ansible playbooks");
        skillProjects.put("Jenkins", "Create a Jenkins pipeline for a Java project");
        skillProjects.put("Bash Scripting", "Write a system monitoring script with alerts");
        skillProjects.put("Monitoring", "Set up Prometheus + Grafana dashboards for an app");
        skillProjects.put("Networking", "Configure a virtual network with DNS and firewall rules");
        skillProjects.put("Security", "Perform a security audit using OWASP Top 10 checklist");
        skillProjects.put("Nginx", "Set up Nginx as a reverse proxy with SSL");

        skillProjects.put("R", "Create a statistical analysis report with R Markdown");
        skillProjects.put("Data Visualization", "Build an interactive dashboard with Matplotlib/Plotly");
        skillProjects.put("Tableau", "Create a sales analytics dashboard in Tableau Public");
        skillProjects.put("Feature Engineering", "Engineer features for a Kaggle competition dataset");
        skillProjects.put("A/B Testing", "Design and analyze an A/B test with statistical significance");
        skillProjects.put("Jupyter", "Create a well-documented analysis notebook on a public dataset");
        skillProjects.put("Storytelling", "Present data insights as a narrative with visualizations");

        skillProjects.put("HTML", "Build a personal portfolio page with semantic HTML");
        skillProjects.put("CSS", "Create an animated landing page with pure CSS");
        skillProjects.put("JavaScript", "Build an interactive Quiz App with vanilla JS");
        skillProjects.put("React", "Build a Weather Dashboard using React and a public API");
        skillProjects.put("TypeScript", "Convert an existing JS project to TypeScript");
        skillProjects.put("Responsive Design", "Make a multi-page site fully responsive across devices");
        skillProjects.put("Redux", "Build a Shopping Cart with React + Redux");
        skillProjects.put("Next.js", "Build a blog with Next.js using SSG and dynamic routes");
        skillProjects.put("Tailwind CSS", "Redesign a UI using only Tailwind CSS utilities");
        skillProjects.put("Web Accessibility", "Audit and fix accessibility issues on a website");
        skillProjects.put("Performance Optimization", "Optimize a website to score 90+ on Lighthouse");
        skillProjects.put("Testing", "Write E2E tests for a React app using Testing Library");
        skillProjects.put("Figma", "Design a complete app UI kit in Figma");
        skillProjects.put("UI/UX", "Redesign an existing app's UX with wireframes and prototypes");

        skillProjects.put("Node.js", "Build a real-time chat server with Node.js and WebSockets");
        skillProjects.put("NoSQL", "Build a social media feed using MongoDB");
        skillProjects.put("GraphQL", "Create a GraphQL API for a movie database");
        skillProjects.put("Authentication", "Implement JWT authentication for a REST API");
        skillProjects.put("Caching", "Add Redis caching to an existing API to improve performance");
        skillProjects.put("Message Queues", "Build an async order processing system with RabbitMQ");
    }

    private void initAliases() {
        skillAliases.put("Java", Arrays.asList("java", "jdk", "jre", "j2ee", "jvm"));
        skillAliases.put("Python", Arrays.asList("python", "python3", "py"));
        skillAliases.put("C++", Arrays.asList("c++", "cpp", "c plus plus"));
        skillAliases.put("Data Structures", Arrays.asList("data structures", "data structure", "dsa", "ds & algo"));
        skillAliases.put("Algorithms", Arrays.asList("algorithms", "algorithm", "algorithmic"));
        skillAliases.put("System Design", Arrays.asList("system design", "hld", "lld", "high level design", "low level design"));
        skillAliases.put("SQL", Arrays.asList("sql", "mysql", "postgresql", "postgres", "sqlite", "oracle db", "mssql"));
        skillAliases.put("Git", Arrays.asList("git", "github", "gitlab", "bitbucket", "version control"));
        skillAliases.put("REST APIs", Arrays.asList("rest", "rest api", "rest apis", "restful", "api development"));
        skillAliases.put("OOP", Arrays.asList("oop", "object oriented", "object-oriented", "oops"));
        skillAliases.put("Design Patterns", Arrays.asList("design patterns", "design pattern", "solid principles", "solid"));
        skillAliases.put("Linux", Arrays.asList("linux", "ubuntu", "centos", "debian", "redhat", "unix"));
        skillAliases.put("Spring Boot", Arrays.asList("spring boot", "springboot", "spring framework", "spring"));
        skillAliases.put("Microservices", Arrays.asList("microservices", "microservice", "micro services"));
        skillAliases.put("Docker", Arrays.asList("docker", "dockerfile", "docker-compose", "containerization"));
        skillAliases.put("Unit Testing", Arrays.asList("unit testing", "junit", "testing", "test driven", "tdd", "mockito"));
        skillAliases.put("TensorFlow", Arrays.asList("tensorflow", "tf", "keras"));
        skillAliases.put("PyTorch", Arrays.asList("pytorch", "torch"));
        skillAliases.put("Scikit-learn", Arrays.asList("scikit-learn", "sklearn", "scikit learn"));
        skillAliases.put("Machine Learning", Arrays.asList("machine learning", "ml", "supervised learning", "unsupervised learning"));
        skillAliases.put("Deep Learning", Arrays.asList("deep learning", "dl", "neural network", "neural networks", "cnn", "rnn", "lstm", "transformer"));
        skillAliases.put("NLP", Arrays.asList("nlp", "natural language processing", "text mining", "text analysis"));
        skillAliases.put("Computer Vision", Arrays.asList("computer vision", "cv", "opencv", "image processing"));
        skillAliases.put("Mathematics", Arrays.asList("mathematics", "math", "linear algebra", "calculus", "probability"));
        skillAliases.put("Statistics", Arrays.asList("statistics", "statistical analysis", "hypothesis testing", "statistical"));
        skillAliases.put("Pandas", Arrays.asList("pandas"));
        skillAliases.put("NumPy", Arrays.asList("numpy"));
        skillAliases.put("Data Preprocessing", Arrays.asList("data preprocessing", "data cleaning", "data wrangling", "etl"));
        skillAliases.put("Model Deployment", Arrays.asList("model deployment", "model serving", "mlflow", "model inference"));
        skillAliases.put("MLOps", Arrays.asList("mlops", "ml ops", "ml pipeline"));
        skillAliases.put("Kubernetes", Arrays.asList("kubernetes", "k8s", "kubectl"));
        skillAliases.put("CI/CD", Arrays.asList("ci/cd", "cicd", "ci cd", "continuous integration", "continuous deployment", "github actions"));
        skillAliases.put("AWS", Arrays.asList("aws", "amazon web services", "ec2", "s3", "lambda", "aws cloud"));
        skillAliases.put("Azure", Arrays.asList("azure", "microsoft azure"));
        skillAliases.put("Terraform", Arrays.asList("terraform", "iac", "infrastructure as code"));
        skillAliases.put("Ansible", Arrays.asList("ansible"));
        skillAliases.put("Jenkins", Arrays.asList("jenkins"));
        skillAliases.put("Bash Scripting", Arrays.asList("bash", "bash scripting", "shell scripting", "shell script"));
        skillAliases.put("Monitoring", Arrays.asList("monitoring", "prometheus", "grafana", "nagios", "datadog"));
        skillAliases.put("Networking", Arrays.asList("networking", "tcp/ip", "dns", "http", "https", "load balancing"));
        skillAliases.put("Security", Arrays.asList("security", "cybersecurity", "owasp", "penetration testing", "infosec"));
        skillAliases.put("Nginx", Arrays.asList("nginx", "reverse proxy", "load balancer"));
        skillAliases.put("R", Arrays.asList("r programming", "r language", "rstudio"));
        skillAliases.put("Data Visualization", Arrays.asList("data visualization", "data viz", "matplotlib", "seaborn", "plotly", "d3.js"));
        skillAliases.put("Tableau", Arrays.asList("tableau", "power bi", "powerbi"));
        skillAliases.put("Feature Engineering", Arrays.asList("feature engineering", "feature extraction", "feature selection"));
        skillAliases.put("A/B Testing", Arrays.asList("a/b testing", "ab testing", "split testing"));
        skillAliases.put("Jupyter", Arrays.asList("jupyter", "jupyter notebook", "jupyter lab", "ipython", "colab", "google colab"));
        skillAliases.put("Storytelling", Arrays.asList("storytelling", "data storytelling", "presentation skills"));
        skillAliases.put("HTML", Arrays.asList("html", "html5"));
        skillAliases.put("CSS", Arrays.asList("css", "css3", "sass", "scss", "less"));
        skillAliases.put("JavaScript", Arrays.asList("javascript", "js", "es6", "ecmascript", "vanilla js"));
        skillAliases.put("React", Arrays.asList("react", "reactjs", "react.js", "react js"));
        skillAliases.put("TypeScript", Arrays.asList("typescript", "ts"));
        skillAliases.put("Responsive Design", Arrays.asList("responsive design", "responsive web", "mobile first", "media queries"));
        skillAliases.put("Redux", Arrays.asList("redux", "react redux", "redux toolkit"));
        skillAliases.put("Next.js", Arrays.asList("next.js", "nextjs", "next js"));
        skillAliases.put("Tailwind CSS", Arrays.asList("tailwind", "tailwindcss", "tailwind css"));
        skillAliases.put("Web Accessibility", Arrays.asList("accessibility", "a11y", "wcag", "web accessibility", "aria"));
        skillAliases.put("Performance Optimization", Arrays.asList("performance optimization", "web performance", "lighthouse", "page speed"));
        skillAliases.put("Figma", Arrays.asList("figma", "sketch", "adobe xd"));
        skillAliases.put("UI/UX", Arrays.asList("ui/ux", "ui ux", "user experience", "user interface", "ux design", "ui design"));
        skillAliases.put("Node.js", Arrays.asList("node.js", "nodejs", "node js", "express", "expressjs"));
        skillAliases.put("NoSQL", Arrays.asList("nosql", "mongodb", "mongo", "dynamodb", "cassandra", "couchdb", "firebase"));
        skillAliases.put("GraphQL", Arrays.asList("graphql", "graph ql", "apollo"));
        skillAliases.put("Authentication", Arrays.asList("authentication", "auth", "jwt", "oauth", "oauth2", "sso", "single sign-on"));
        skillAliases.put("Caching", Arrays.asList("caching", "redis", "memcached", "cache"));
        skillAliases.put("Message Queues", Arrays.asList("message queues", "rabbitmq", "kafka", "apache kafka", "sqs", "message broker"));
    }

    public List<String> getRoles() {
        return new ArrayList<>(roleSkills.keySet());
    }

    public List<String> getRequiredSkills(String role) {
        return roleSkills.getOrDefault(role, Collections.emptyList());
    }

    public String getResource(String skill) {
        return skillResources.getOrDefault(skill, "Search for '" + skill + " tutorial' on YouTube and freeCodeCamp");
    }

    public String getProject(String skill) {
        return skillProjects.getOrDefault(skill, "Build a mini project to practice " + skill);
    }

    public Map<String, List<String>> getSkillAliases() {
        return skillAliases;
    }
}
