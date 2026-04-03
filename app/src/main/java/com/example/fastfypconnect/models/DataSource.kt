package com.example.fastfypconnect.models

object DataSource {

    fun getIdeas(): List<FypIdea> = listOf(
        FypIdea(1, "AI Resume Screener", "AI / ML",
            "An intelligent system that screens resumes using NLP and ML algorithms to rank candidates based on job requirements. Uses BERT embeddings for semantic matching.",
            "Dr. Sana Khan", 4, 2,
            listOf("Python", "NLP", "ML", "FastAPI"), "Ali Hassan", "Open"),
        FypIdea(2, "Campus Lost & Found", "Mobile App",
            "A cross-platform mobile application for students to report and find lost items on campus. Features real-time notifications and image recognition for item matching.",
            "Dr. Imran Ahmed", 3, 1,
            listOf("Flutter", "Firebase", "Dart"), "Sara Malik", "Open"),
        FypIdea(3, "Blockchain Voting System", "Blockchain",
            "A decentralized student council voting system built on Ethereum blockchain ensuring transparency, immutability and anonymity of votes using smart contracts.",
            "Dr. Rauf Mughal", 4, 3,
            listOf("Solidity", "Web3.js", "React"), "Ahmed Raza", "Open"),
        FypIdea(4, "Smart Attendance System", "IoT",
            "Automated attendance marking using face recognition and RFID. Integrates with LMS to provide real-time attendance data to faculty and students.",
            "Dr. Sana Khan", 3, 2,
            listOf("Python", "OpenCV", "Raspberry Pi", "Firebase"), "Fatima Noor", "Open"),
        FypIdea(5, "FYP Idea Marketplace", "Web Dev",
            "A platform where students and faculty can post, browse, and collaborate on FYP ideas. Features voting, tagging, and team formation tools.",
            "Dr. Imran Ahmed", 5, 5,
            listOf("React", "Node.js", "MongoDB"), "Usman Tariq", "Closed"),
        FypIdea(6, "Mental Health Chatbot", "AI / ML",
            "A conversational AI chatbot designed to provide mental health support to university students. Uses sentiment analysis to detect distress and suggest resources.",
            "Dr. Rauf Mughal", 3, 0,
            listOf("Python", "Rasa", "NLP", "Django"), "Zara Ahmed", "Open"),
        FypIdea(7, "Campus Navigation AR App", "Mobile App",
            "Augmented Reality indoor navigation app for FAST campus. Helps new students find classrooms, labs, and offices using AR overlays.",
            "Dr. Sana Khan", 4, 1,
            listOf("Unity", "ARCore", "Kotlin", "Maps API"), "Bilal Hassan", "Open"),
        FypIdea(8, "Online Exam Proctoring", "Web Dev",
            "AI-powered remote exam proctoring system with face detection, eye tracking, and suspicious behavior alerts for secure online assessments.",
            "Dr. Imran Ahmed", 4, 3,
            listOf("React", "TensorFlow.js", "WebRTC", "Node.js"), "Maryam Iqbal", "Open"),
    )

    fun getProposals(): List<Proposal> = listOf(
        Proposal("P-01", "AI Resume Screener", "Dr. Sana Khan", "Approved",
            "15 Jan 2025", "An AI-powered resume screening system using NLP and BERT embeddings."),
        Proposal("P-02", "Campus Lost & Found", "Dr. Imran Ahmed", "Pending",
            "22 Jan 2025", "A Flutter mobile app for campus lost and found management."),
        Proposal("P-03", "Blockchain Voting", "Dr. Rauf Mughal", "Revision",
            "28 Jan 2025", "A decentralized voting system using Ethereum smart contracts."),
        Proposal("P-04", "Smart Attendance", "Dr. Sana Khan", "Approved",
            "02 Feb 2025", "IoT-based attendance system using face recognition."),
    )

    val loggedInStudent = Student(
        name       = "Zainab Rasti",
        rollNumber = "23F-0775",
        department = "Computer Science",
        semester   = 7,
        cgpa       = 3.72,
        email      = "23f0775@nu.edu.pk",
        skills     = listOf("Python", "Kotlin", "ML", "NLP", "Firebase", "Node.js", "Android", "SQL")
    )
}