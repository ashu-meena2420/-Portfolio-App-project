package com.example.ashuportfolio.data

data class Project(
    val id: String,
    val name: String,
    val description: String,
    val technologies: List<String>,
    val githubUrl: String? = null,
    val liveDemoUrl: String? = null
)

data class Skill(
    val name: String,
    val category: String,
    val progress: Float // 0.0 to 1.0
)

data class Experience(
    val id: String,
    val title: String,
    val description: String,
    val dateRange: String
)

data class Certification(
    val id: String,
    val name: String,
    val iconRes: Int? = null // Resource ID for the icon
)

class PortfolioRepository {
    fun getProjects(): List<Project> {
        return listOf(
            Project(
                id = "1",
                name = "KanoonSaathi",
                description = "Legal-tech platform providing virtual consultations, legal information database, chatbot support, and document assistance.",
                technologies = listOf("React", "Node.js", "MongoDB")
            ),
            Project(
                id = "2",
                name = "OrbitAI Chatbot",
                description = "AI chatbot using IBM Watson technologies.",
                technologies = listOf("IBM Watson Assistant")
            ),
            Project(
                id = "3",
                name = "Tenant Management System",
                description = "Property management solution with rent tracking, billing, tenant records, and admin dashboard.",
                technologies = listOf("React", "Firebase")
            ),
            Project(
                id = "4",
                name = "Social Connect Platform",
                description = "Interest-based communication platform with chat, voice, and video interaction.",
                technologies = listOf("MERN Stack")
            )
        )
    }

    fun getSkills(): List<Skill> {
        return listOf(
            Skill("C++", "Programming", 0.85f),
            Skill("JavaScript", "Programming", 0.9f),
            Skill("Python", "Programming", 0.8f),
            Skill("HTML", "Programming", 0.95f),
            Skill("CSS", "Programming", 0.9f),
            Skill("React", "Web Development", 0.9f),
            Skill("Next.js", "Web Development", 0.8f),
            Skill("Node.js", "Web Development", 0.85f),
            Skill("Express", "Web Development", 0.8f),
            Skill("REST APIs", "Web Development", 0.9f),
            Skill("MySQL", "Databases", 0.85f),
            Skill("MongoDB", "Databases", 0.85f),
            Skill("Firebase", "Databases", 0.8f),
            Skill("IBM Watson", "AI & ML", 0.7f),
            Skill("Machine Learning", "AI & ML", 0.75f),
            Skill("AI Chatbots", "AI & ML", 0.8f),
            Skill("Git", "DevOps & Cloud", 0.9f),
            Skill("GitHub", "DevOps & Cloud", 0.9f),
            Skill("Docker", "DevOps & Cloud", 0.75f),
            Skill("AWS Basics", "DevOps & Cloud", 0.7f),
            Skill("CI/CD", "DevOps & Cloud", 0.75f)
        )
    }

    fun getExperience(): List<Experience> {
        return listOf(
            Experience(
                id = "1",
                title = "IBM SkillsBuild AIML Internship",
                description = "Worked on AI and Machine Learning concepts while developing practical skills through hands-on projects.",
                dateRange = "Recent"
            ),
            Experience(
                id = "2",
                title = "Web Development Projects",
                description = "Built responsive websites and full-stack applications.",
                dateRange = "Ongoing"
            ),
            Experience(
                id = "3",
                title = "Hackathons",
                description = "Participated in innovation and technology competitions.",
                dateRange = "Various"
            )
        )
    }

    fun getCertifications(): List<Certification> {
        return listOf(
            Certification("1", "IBM SkillsBuild AIML Internship"),
            Certification("2", "Fundamentals of AI"),
            Certification("3", "Data Analysis"),
            Certification("4", "Project Management"),
            Certification("5", "Getting Started with AI"),
            Certification("6", "AI in Action")
        )
    }
}
