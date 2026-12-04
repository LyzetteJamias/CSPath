package com.example.cs_path_draft.repositories;

import java.util.ArrayList;
import java.util.Arrays;

import com.example.cs_path_draft.models.Internship;

public class InternshipRepository {
    private static ArrayList<Internship> internships = new ArrayList<>();

    static {
        internships.add(new Internship(
                1,
                "Software Development Intern",
                "Assist in developing and maintaining software applications while collaborating with developers to implement new features and fix bugs.",
                "TechCorp",
                6,
                2,
                new ArrayList<>(Arrays.asList(
                        "Java", "OOP", "Problem Solving", "Git",
                        "Debugging", "Data Structures"
                )),
                new ArrayList<>(Arrays.asList(
                        "Software Engineering", "Application Development", "Software Architecture", "Backend Development",
                        "Software Testing", "System Architecture"
                ))
        ));

        internships.add(new Internship(
                2,
                "Frontend Developer Intern",
                "Help create responsive and user-friendly interfaces for web applications using modern frontend technologies.",
                "PixelWorks",
                3,
                2,
                new ArrayList<>(Arrays.asList(
                        "HTML", "CSS", "JavaScript", "React",
                        "Responsive Design", "Git", "UI Design"
                )),
                new ArrayList<>(Arrays.asList(
                        "Frontend Development", "Web Design", "User Interface Design", "User Experience",
                        "Web Development"
                ))
        ));

        internships.add(new Internship(
                3,
                "Backend Developer Intern",
                "Work on server-side application development, database integration, and REST API implementation.",
                "CloudNova",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "Java", "Spring Boot", "SQL", "REST API",
                        "Git", "Database Design", "Debugging", "OOP"
                )),
                new ArrayList<>(Arrays.asList(
                        "Backend Development", "API Development", "Server-Side Programming", "System Architecture",
                        "Database Management", "Software Engineering"
                ))
        ));

        internships.add(new Internship(
                4,
                "Mobile App Developer Intern",
                "Assist in building and testing Android applications while learning mobile development practices.",
                "AppForge",
                4,
                2,
                new ArrayList<>(Arrays.asList(
                        "Java", "Android Studio", "XML", "OOP",
                        "Git", "Debugging"
                )),
                new ArrayList<>(Arrays.asList(
                        "Mobile App Development", "Android Development", "Application Design", "Mobile Technologies",
                        "Software Engineering"
                ))
        ));

        internships.add(new Internship(
                5,
                "Data Analyst Intern",
                "Help collect, organize, and analyze datasets to identify patterns and generate useful business insights.",
                "DataBridge",
                3,
                2,
                new ArrayList<>(Arrays.asList(
                        "Python", "SQL", "Excel", "Data Analysis",
                        "Statistics", "Data Visualization", "Pandas"
                )),
                new ArrayList<>(Arrays.asList(
                        "Data Analytics", "Data Visualization", "Statistical Analysis", "Business Intelligence",
                        "Data Engineering", "Predictive Analytics"
                ))
        ));

        internships.add(new Internship(
                6,
                "Database Developer Intern",
                "Assist in designing, maintaining, and optimizing relational databases for business applications.",
                "DB Solutions",
                4,
                3,
                new ArrayList<>(Arrays.asList(
                        "SQL", "MySQL", "Database Design", "Normalization",
                        "PostgreSQL", "Database Management"
                )),
                new ArrayList<>(Arrays.asList(
                        "Database Management", "Data Engineering", "Database Architecture", "Data Optimization",
                        "Backend Development"
                ))
        ));

        internships.add(new Internship(
                7,
                "UI/UX Design Intern",
                "Help design application layouts, create wireframes, and develop prototypes focused on improving user experience.",
                "CreativeByte",
                3,
                2,
                new ArrayList<>(Arrays.asList(
                        "Figma", "Wireframing", "Prototyping", "UI Design",
                        "UI/UX Design", "User Research"
                )),
                new ArrayList<>(Arrays.asList(
                        "UI Design", "UX Research", "User Experience", "Digital Product Design",
                        "User Interface Design", "Application Design"
                ))
        ));

        internships.add(new Internship(
                8,
                "Software QA Tester Intern",
                "Test software applications, identify defects, and document issues to help ensure software quality and reliability.",
                "QualityTech",
                3,
                2,
                new ArrayList<>(Arrays.asList(
                        "Manual Testing", "Test Cases", "Java", "Problem Solving",
                        "Bug Reporting", "Software Testing", "Debugging"
                )),
                new ArrayList<>(Arrays.asList(
                        "Software Quality Assurance", "Software Testing", "Debugging", "Test Automation",
                        "Application Development"
                ))
        ));

        internships.add(new Internship(
                9,
                "Machine Learning Intern",
                "Assist in developing and evaluating machine learning models using datasets to solve practical problems.",
                "NeuralWorks",
                6,
                4,
                new ArrayList<>(Arrays.asList(
                        "Python", "Machine Learning", "Mathematics", "Data Analysis",
                        "Scikit-learn", "Statistics", "Pandas", "NumPy"
                )),
                new ArrayList<>(Arrays.asList(
                        "Artificial Intelligence", "Machine Learning", "Deep Learning", "Predictive Analytics",
                        "Data Analytics", "Statistical Analysis", "Intelligent Systems"
                ))
        ));

        internships.add(new Internship(
                10,
                "Cybersecurity Intern",
                "Help monitor system security, identify potential vulnerabilities, and learn basic cybersecurity practices.",
                "SecureNet",
                4,
                3,
                new ArrayList<>(Arrays.asList(
                        "Networking", "Linux", "Python", "Cybersecurity Fundamentals",
                        "Network Security", "Ethical Hacking"
                )),
                new ArrayList<>(Arrays.asList(
                        "Cybersecurity", "Ethical Hacking", "Network Security", "Information Security",
                        "IT Infrastructure", "Network Administration"
                ))
        ));

        internships.add(new Internship(
                11,
                "Game Developer Intern",
                "Assist in developing game mechanics, testing gameplay features, and improving interactive experiences.",
                "PixelPlay Studios",
                5,
                2,
                new ArrayList<>(Arrays.asList(
                        "Java", "OOP", "Unity", "C#",
                        "Game Development", "Game Design", "Debugging"
                )),
                new ArrayList<>(Arrays.asList(
                        "Game Development", "Game Design", "Interactive Media", "Game Programming",
                        "Application Development"
                ))
        ));

        internships.add(new Internship(
                12,
                "Cloud Computing Intern",
                "Help deploy, configure, and maintain cloud-based applications and infrastructure.",
                "SkyStack Technologies",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "Linux", "Networking", "AWS", "Docker",
                        "Cloud Computing", "Virtualization", "DevOps"
                )),
                new ArrayList<>(Arrays.asList(
                        "Cloud Computing", "Cloud Architecture", "DevOps", "Distributed Systems",
                        "IT Infrastructure", "Network Administration"
                ))
        ));

        internships.add(new Internship(
                13,
                "AI Development Intern",
                "Assist in integrating AI technologies into applications and processing data for intelligent system features.",
                "IntelliTech",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "Python", "Machine Learning", "APIs", "Data Processing",
                        "Artificial Intelligence", "NLP", "Git"
                )),
                new ArrayList<>(Arrays.asList(
                        "Artificial Intelligence", "Natural Language Processing", "AI Applications", "Intelligent Systems",
                        "Machine Learning", "Application Development"
                ))
        ));

        internships.add(new Internship(
                14,
                "Web Developer Intern",
                "Help build and maintain basic websites while learning web development fundamentals and version control.",
                "WebCraft",
                3,
                1,
                new ArrayList<>(Arrays.asList(
                        "HTML", "CSS", "JavaScript", "Git",
                        "Responsive Design"
                )),
                new ArrayList<>(Arrays.asList(
                        "Web Development", "Full-Stack Development", "Website Design", "Internet Technologies",
                        "Frontend Development"
                ))
        ));

        internships.add(new Internship(
                15,
                "IT Support Intern",
                "Provide technical assistance by troubleshooting computer issues, helping users, and maintaining IT equipment.",
                "TechAssist",
                3,
                1,
                new ArrayList<>(Arrays.asList(
                        "Troubleshooting", "Networking", "Operating Systems", "Communication",
                        "Computer Hardware", "Technical Support"
                )),
                new ArrayList<>(Arrays.asList(
                        "Technical Support", "Computer Systems", "Network Administration", "IT Infrastructure",
                        "Information Security"
                ))
        ));

        internships.add(new Internship(
                16,
                "Full Stack Developer Intern",
                "Contribute to interface features, server endpoints, and database-backed web workflows.",
                "CodeHarbor",
                5,
                3,
                new ArrayList<>(Arrays.asList(
                        "HTML", "CSS", "JavaScript", "React",
                        "Node.js", "SQL", "REST API", "Git"
                )),
                new ArrayList<>(Arrays.asList(
                        "Full-Stack Development", "Frontend Development", "Backend Development", "Web Development",
                        "Application Development", "Database Management"
                ))
        ));

        internships.add(new Internship(
                17,
                "Java Application Developer Intern",
                "Implement object-oriented Java modules, troubleshoot defects, and write maintainable application code.",
                "CoreStack Labs",
                4,
                2,
                new ArrayList<>(Arrays.asList(
                        "Java", "OOP", "Git", "Debugging",
                        "Data Structures", "Algorithms"
                )),
                new ArrayList<>(Arrays.asList(
                        "Software Engineering", "Application Development", "Backend Development", "Software Architecture",
                        "Software Testing"
                ))
        ));

        internships.add(new Internship(
                18,
                "API Integration Developer Intern",
                "Connect business applications through APIs and validate request, response, and data-handling workflows.",
                "BridgeAPI Solutions",
                4,
                3,
                new ArrayList<>(Arrays.asList(
                        "Java", "REST API", "APIs", "SQL",
                        "Git", "Debugging", "Spring Boot"
                )),
                new ArrayList<>(Arrays.asList(
                        "API Development", "Backend Development", "Application Development", "System Architecture",
                        "Database Management", "Software Engineering"
                ))
        ));

        internships.add(new Internship(
                19,
                "Python Backend Developer Intern",
                "Develop web services and data-backed application logic using a Python backend stack.",
                "PyForge Systems",
                4,
                3,
                new ArrayList<>(Arrays.asList(
                        "Python", "Django", "REST API", "SQL",
                        "PostgreSQL", "Git", "Debugging"
                )),
                new ArrayList<>(Arrays.asList(
                        "Backend Development", "Server-Side Programming", "API Development", "Web Development",
                        "Database Management"
                ))
        ));

        internships.add(new Internship(
                20,
                "Web Accessibility Tester Intern",
                "Evaluate websites for usable navigation and accessible interface behavior and report defects.",
                "InclusiveWeb Studio",
                3,
                1,
                new ArrayList<>(Arrays.asList(
                        "HTML", "CSS", "Manual Testing", "Test Cases",
                        "UI/UX Design", "Bug Reporting"
                )),
                new ArrayList<>(Arrays.asList(
                        "User Experience", "Software Testing", "Frontend Development", "User Interface Design",
                        "Web Design", "UX Research"
                ))
        ));

        internships.add(new Internship(
                21,
                "Data Science Intern",
                "Explore datasets and assist with statistics, model experiments, and visual reporting.",
                "InsightLab",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "Python", "Pandas", "NumPy", "Statistics",
                        "Machine Learning", "Scikit-learn", "Data Visualization", "SQL"
                )),
                new ArrayList<>(Arrays.asList(
                        "Data Analytics", "Machine Learning", "Statistical Analysis", "Predictive Analytics",
                        "Artificial Intelligence", "Data Visualization"
                ))
        ));

        internships.add(new Internship(
                22,
                "Business Intelligence Intern",
                "Prepare operational dashboards, validate reporting data, and support business metrics analysis.",
                "MetricsFlow",
                4,
                2,
                new ArrayList<>(Arrays.asList(
                        "SQL", "Excel", "Power BI", "Data Visualization",
                        "Data Analysis", "Statistics"
                )),
                new ArrayList<>(Arrays.asList(
                        "Business Intelligence", "Data Analytics", "Data Visualization", "Statistical Analysis",
                        "Data Optimization", "Database Management"
                ))
        ));

        internships.add(new Internship(
                23,
                "Data Visualization Intern",
                "Turn datasets into understandable charts, reports, and interactive dashboards.",
                "ChartCraft",
                3,
                2,
                new ArrayList<>(Arrays.asList(
                        "Excel", "Power BI", "Tableau", "Data Visualization",
                        "Data Analysis", "SQL", "Statistics"
                )),
                new ArrayList<>(Arrays.asList(
                        "Data Visualization", "Business Intelligence", "Data Analytics", "User Experience",
                        "Statistical Analysis"
                ))
        ));

        internships.add(new Internship(
                24,
                "Data Engineering Intern",
                "Assist in data ingestion, database transformations, and quality checks for analytics pipelines.",
                "PipelineWorks",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "Python", "SQL", "PostgreSQL", "Data Processing",
                        "Database Design", "Linux", "Git", "Pandas"
                )),
                new ArrayList<>(Arrays.asList(
                        "Data Engineering", "Database Architecture", "Data Optimization", "Database Management",
                        "Business Intelligence", "Data Analytics"
                ))
        ));

        internships.add(new Internship(
                25,
                "Data Quality Analyst Intern",
                "Check dataset completeness and accuracy, investigate anomalies, and document data-quality rules.",
                "ClearData Services",
                3,
                2,
                new ArrayList<>(Arrays.asList(
                        "Excel", "SQL", "Python", "Data Analysis",
                        "Data Processing", "Statistics"
                )),
                new ArrayList<>(Arrays.asList(
                        "Data Analytics", "Data Optimization", "Database Management", "Business Intelligence",
                        "Statistical Analysis"
                ))
        ));

        internships.add(new Internship(
                26,
                "Network Engineering Intern",
                "Support device configuration, network troubleshooting, and basic network performance monitoring.",
                "NetAxis",
                5,
                2,
                new ArrayList<>(Arrays.asList(
                        "Networking", "Linux", "Network Security", "Operating Systems",
                        "Troubleshooting", "Communication"
                )),
                new ArrayList<>(Arrays.asList(
                        "Network Administration", "Network Security", "IT Infrastructure", "Computer Systems",
                        "Information Security"
                ))
        ));

        internships.add(new Internship(
                27,
                "Security Operations Intern",
                "Assist with incident triage, review security alerts, and document defensive response procedures.",
                "BlueShield Operations",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "Cybersecurity Fundamentals", "Network Security", "Linux", "Networking",
                        "Python", "Troubleshooting", "Ethical Hacking"
                )),
                new ArrayList<>(Arrays.asList(
                        "Cybersecurity", "Network Security", "Information Security", "Ethical Hacking",
                        "IT Infrastructure", "Network Administration"
                ))
        ));

        internships.add(new Internship(
                28,
                "DevOps Engineering Intern",
                "Help automate application builds, package services, and support deployment pipelines.",
                "LaunchOps",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "Git", "Linux", "Docker", "DevOps",
                        "Kubernetes", "AWS", "Python"
                )),
                new ArrayList<>(Arrays.asList(
                        "DevOps", "Cloud Computing", "Cloud Architecture", "Distributed Systems",
                        "Backend Development", "IT Infrastructure"
                ))
        ));

        internships.add(new Internship(
                29,
                "Cloud Infrastructure Intern",
                "Maintain basic cloud resources, help troubleshoot infrastructure, and record operational procedures.",
                "NimbusGrid",
                5,
                3,
                new ArrayList<>(Arrays.asList(
                        "AWS", "Linux", "Networking", "Cloud Computing",
                        "Docker", "Virtualization", "Kubernetes", "Troubleshooting"
                )),
                new ArrayList<>(Arrays.asList(
                        "Cloud Computing", "Cloud Architecture", "IT Infrastructure", "DevOps",
                        "Distributed Systems"
                ))
        ));

        internships.add(new Internship(
                30,
                "Systems Administration Intern",
                "Configure workstations and servers, maintain system accounts, and support operational reliability.",
                "SysGuard",
                4,
                2,
                new ArrayList<>(Arrays.asList(
                        "Linux", "Operating Systems", "Networking", "Troubleshooting",
                        "Virtualization", "Computer Hardware"
                )),
                new ArrayList<>(Arrays.asList(
                        "Computer Systems", "IT Infrastructure", "Network Administration", "Information Security",
                        "Technical Support"
                ))
        ));

        internships.add(new Internship(
                31,
                "Android Kotlin Developer Intern",
                "Build Android interface components and assist with Kotlin-based mobile application logic.",
                "KotlinWave",
                4,
                2,
                new ArrayList<>(Arrays.asList(
                        "Kotlin", "Android Studio", "XML", "OOP",
                        "Git", "Debugging", "Java"
                )),
                new ArrayList<>(Arrays.asList(
                        "Android Development", "Mobile App Development", "Application Design", "Mobile Technologies",
                        "Software Engineering"
                ))
        ));

        internships.add(new Internship(
                32,
                "Cross-Platform Mobile Developer Intern",
                "Assist with building shared mobile interfaces and debugging app behavior across devices.",
                "CrossDevice Labs",
                5,
                2,
                new ArrayList<>(Arrays.asList(
                        "Flutter", "React Native", "JavaScript", "Dart",
                        "Git", "UI Design"
                )),
                new ArrayList<>(Arrays.asList(
                        "Mobile App Development", "Application Design", "Mobile Technologies", "User Interface Design",
                        "Software Engineering"
                ))
        ));

        internships.add(new Internship(
                33,
                "Frontend QA Automation Intern",
                "Build and maintain automated checks for user-facing web application features.",
                "TestCanvas",
                4,
                2,
                new ArrayList<>(Arrays.asList(
                        "Selenium", "JavaScript", "HTML", "CSS",
                        "Test Cases", "Bug Reporting", "Automation Testing"
                )),
                new ArrayList<>(Arrays.asList(
                        "Software Quality Assurance", "Test Automation", "Software Testing", "Frontend Development",
                        "User Experience"
                ))
        ));

        internships.add(new Internship(
                34,
                "Software Testing Automation Intern",
                "Create reusable automated tests and report software regressions to engineering teams.",
                "VeriCode",
                5,
                3,
                new ArrayList<>(Arrays.asList(
                        "Java", "Selenium", "Automation Testing", "Test Case Design",
                        "Git", "Debugging", "Software Testing"
                )),
                new ArrayList<>(Arrays.asList(
                        "Test Automation", "Software Testing", "Software Quality Assurance", "Debugging",
                        "Software Engineering", "Application Development"
                ))
        ));

        internships.add(new Internship(
                35,
                "UX Research Intern",
                "Assist interviews and usability studies and translate findings into design recommendations.",
                "UserLens Studio",
                3,
                1,
                new ArrayList<>(Arrays.asList(
                        "Figma", "User Research", "Wireframing", "Prototyping",
                        "UI/UX Design", "Communication"
                )),
                new ArrayList<>(Arrays.asList(
                        "UX Research", "User Experience", "Digital Product Design", "User Interface Design",
                        "UI Design"
                ))
        ));

        internships.add(new Internship(
                36,
                "IoT Systems Developer Intern",
                "Connect sensor devices, test communications, and prototype monitoring and automation systems.",
                "SensorNest",
                5,
                3,
                new ArrayList<>(Arrays.asList(
                        "C++", "Python", "Networking", "Linux",
                        "APIs", "Data Processing", "Debugging"
                )),
                new ArrayList<>(Arrays.asList(
                        "Intelligent Systems", "Application Development", "IT Infrastructure", "Distributed Systems",
                        "Mobile Technologies", "Cloud Computing"
                ))
        ));

        internships.add(new Internship(
                37,
                "Embedded Software Intern",
                "Assist microcontroller software development and hardware-level debugging for device prototypes.",
                "MicroForge",
                6,
                3,
                new ArrayList<>(Arrays.asList(
                        "C", "C++", "Algorithms", "Debugging",
                        "Computer Hardware", "Linux"
                )),
                new ArrayList<>(Arrays.asList(
                        "Computer Systems", "Software Engineering", "Intelligent Systems", "Application Development",
                        "Mobile Technologies"
                ))
        ));

        internships.add(new Internship(
                38,
                "Computer Vision Intern",
                "Process image datasets and assist with training and evaluating computer vision models.",
                "VisionGrid",
                6,
                4,
                new ArrayList<>(Arrays.asList(
                        "Python", "Machine Learning", "NumPy", "TensorFlow",
                        "Scikit-learn", "Data Processing", "Linear Algebra", "Deep Learning"
                )),
                new ArrayList<>(Arrays.asList(
                        "Artificial Intelligence", "Deep Learning", "Machine Learning", "Predictive Analytics",
                        "Intelligent Systems", "Data Analytics"
                ))
        ));

        internships.add(new Internship(
                39,
                "Natural Language Processing Intern",
                "Prepare text datasets and test language-model and text-classification experiments.",
                "LanguageLab",
                6,
                4,
                new ArrayList<>(Arrays.asList(
                        "Python", "NLP", "Machine Learning", "Pandas",
                        "TensorFlow", "Data Processing", "Deep Learning"
                )),
                new ArrayList<>(Arrays.asList(
                        "Natural Language Processing", "Artificial Intelligence", "Machine Learning", "Deep Learning",
                        "Intelligent Systems", "Data Analytics", "Predictive Analytics"
                ))
        ));

        internships.add(new Internship(
                40,
                "Technical Support Analyst Intern",
                "Record support tickets, diagnose recurring issues, and assist users with IT service requests.",
                "HelpHub",
                2,
                1,
                new ArrayList<>(Arrays.asList(
                        "Technical Support", "Troubleshooting", "Operating Systems", "Communication",
                        "Networking", "Computer Hardware", "Problem Solving"
                )),
                new ArrayList<>(Arrays.asList(
                        "Technical Support", "IT Infrastructure", "Computer Systems", "Network Administration",
                        "Information Security"
                ))
        ));

    }

    public static ArrayList<Internship> getAllInternships(){
        return new ArrayList<>(internships);
    }

    public static Internship getInternshipByID(int id){
        for (Internship internship : internships){
            if (id == internship.getId()){
                return internship;
            }
        }

        throw new IllegalArgumentException("Internship not found" + id);
    }

}
