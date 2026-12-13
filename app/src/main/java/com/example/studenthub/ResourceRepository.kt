package com.example.studenthub

/** Hardcoded data, created once per app process, so rotation never duplicates it. */
object ResourceRepository {
    val resources: List<Resource> = listOf(
        Resource(1, "Android Development",
            "Build apps for Android devices.",
            "Learn Kotlin, activities, layouts, intents and the app lifecycle. Start with a small app and run it on an emulator.",
            "Programming"),
        Resource(2, "Java Programming",
            "Learn a widely used object-oriented language.",
            "Study syntax, classes, inheritance, collections and exceptions. Practise by writing small console programs.",
            "Programming"),
        Resource(3, "Data Structures",
            "Organise data for efficient access.",
            "Explore arrays, linked lists, stacks, queues, trees and graphs. Compare the time and space cost of each.",
            "Computer Science"),
        Resource(4, "Web Development",
            "Create websites and web apps.",
            "Begin with HTML, CSS and JavaScript, then learn how servers, APIs and databases work together.",
            "Programming"),
        Resource(5, "Machine Learning",
            "Teach computers to learn from data.",
            "Understand regression, classification and model evaluation. Python and basic statistics are useful first steps.",
            "Data and AI"),
        Resource(6, "Cloud Computing",
            "Run services on remote servers.",
            "Learn virtual machines, storage, networking and deployment, along with cost and access control.",
            "Infrastructure"),
        Resource(7, "Cyber Security",
            "Protect systems and information.",
            "Study authentication, encryption, network safety and secure coding. Practise only on systems you are allowed to test.",
            "Security"),
        Resource(8, "Database Management",
            "Store and query information reliably.",
            "Learn tables, keys, SQL queries, normalisation, indexes and transactions.",
            "Data"),
        Resource(9, "UI/UX Design",
            "Design clear and usable products.",
            "Research users, sketch wireframes, build prototypes and improve them using feedback and accessibility guidelines.",
            "Design"),
        Resource(10, "Artificial Intelligence",
            "Explore systems that perform intelligent tasks.",
            "Learn search, knowledge representation, machine learning and language processing, and consider ethical effects.",
            "Data and AI")
    )

    fun findById(id: Int): Resource? = resources.find { it.id == id }
}
