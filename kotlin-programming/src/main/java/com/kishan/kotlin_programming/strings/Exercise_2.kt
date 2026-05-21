package com.kishan.kotlin_programming.strings

/*
### **Exercise 2: Dynamic Report Builder (Intermediate)**

Build a report system that generates different types of formatted reports.

**Requirements:**

- Create a `Report` data class with: `title`, `date`, `author`, `sections: List<Section>`
- Create a `Section` data class with: `heading`, `content: String`, `data: Map<String, Any>?`
- Implement `generateReport(report: Report): String` that:
- Creates a title block with title, author, and date
- Iterates through sections and formats each one
- For sections with data maps, displays key-value pairs formatted
- Includes section numbers (Section 1, Section 2, etc.)
- Calculates and shows total word count at the end
- Uses appropriate spacing and separators
- Create helper functions using string templates:
- `formatHeader(text: String): String` - surrounds text with decorative borders
- `formatDataRow(key: String, value: Any): String` - formats key-value pairs
- `generateTableOfContents(sections: List<Section>): String` - lists all section headings
- Test with at least 3 different report types:
- Sales report with numerical data
- Meeting notes with text content
- System status with boolean and numeric values
- Use conditional expressions in templates to handle different data types in the map

**Challenge:** Can you make the formatting adapt based on report type or content length?*/

data class Report(
    val title: String,
    val date: String,
    val author: String,
    val sections: List<Section>
)

data class Section(
    val heading: String,
    val content: String,
    val data: Map<String, Any>?
)

// Helper functions
fun formatHeader(text: String): String {
    val line = "=".repeat(60)
    val padded = text.padStart((60 + text.length) / 2).padEnd(60)
    return "$line\n$padded\n$line"
}

fun formatDataRow(key: String, value: Any): String {
    val formattedValue = when (value) {
        is Boolean -> if (value) "✅ Yes" else "❌ No"
        is Double  -> "%.2f".format(value)
        is Int     -> value.toString()
        else       -> value.toString()
    }
    return "  ${key.padEnd(25)} : $formattedValue"  // aligned key-value using padEnd
}

fun generateTableOfContent(sections: List<Section>) =
    sections.mapIndexed { index, section ->
        "  ${index + 1}. ${section.heading}"
    }.joinToString("\n")

fun generateReport(report: Report): String {
    // Title block
    val titleBlock = """
        ${formatHeader(report.title)}
        Author : ${report.author}
        Date   : ${report.date}
    """.trimIndent()

    // Table of contents
    val tableOfContent = generateTableOfContent(report.sections)

    // Section blocks
    val sectionBlock = report.sections.mapIndexed { index, section ->
        val dataBlock = section.data?.entries
            ?.joinToString("\n") { (key, value) ->
                formatDataRow(key, value)
            } ?: ""

        """
        Section ${index + 1} - ${section.heading}
        ${"-".repeat(40)}
        ${section.content}
        ${if (dataBlock.isNotEmpty()) "\n$dataBlock" else ""}
        """.trimIndent()
    }.joinToString("\n\n")

    // Word count
    val wordCount = report.sections.sumOf { it.content.split(Regex("\\s+")).filter { s -> s.isNotBlank() }.size }

    return """
        $titleBlock
        
        TABLE OF CONTENTS
        ${"-".repeat(40)}
        $tableOfContent
        
        ${"-".repeat(40)}
        $sectionBlock
        ${"-".repeat(40)}
        
        Total Word Count: $wordCount words
    """.trimIndent()
}


fun main() {

    // Report 1 — Sales Report with numerical data
    val salesReport = Report(
        title = "Monthly Sales Report",
        date = "2026-05-18",
        author = "Kishan",
        sections = listOf(
            Section(
                heading = "Revenue Overview",
                content = "This section covers the monthly revenue breakdown across all product categories.",
                data = mapOf(
                    "Total Revenue"    to 150000.0,
                    "Target Revenue"   to 120000.0,
                    "Growth Rate"      to "25%",
                    "Top Product"      to "Laptop Pro X"
                )
            ),
            Section(
                heading = "Regional Performance",
                content = "Sales performance across different regions showed strong growth in the north zone.",
                data = mapOf(
                    "North Zone"  to 55000.0,
                    "South Zone"  to 42000.0,
                    "East Zone"   to 30000.0,
                    "West Zone"   to 23000.0
                )
            )
        )
    )

    // Report 2 — Meeting Notes with text content only
    val meetingReport = Report(
        title = "Team Meeting Notes",
        date = "2026-05-18",
        author = "Priya Sharma",
        sections = listOf(
            Section(
                heading = "Agenda",
                content = "Discussion of Q2 targets, team expansion plans, and product roadmap review.",
                data = null   // no data map — text only
            ),
            Section(
                heading = "Action Items",
                content = "Each team member was assigned specific deliverables for the upcoming sprint.",
                data = mapOf(
                    "Kishan"   to "Complete API integration by Friday",
                    "Priya"    to "Design new onboarding flow",
                    "Rahul"    to "Write unit tests for auth module",
                    "Deadline" to "2026-05-25"
                )
            ),
            Section(
                heading = "Next Meeting",
                content = "Follow-up meeting scheduled to review progress on all action items.",
                data = null   // no data map — text only
            )
        )
    )

    // Report 3 — System Status with boolean and numeric values
    val systemReport = Report(
        title = "System Health Status",
        date = "2026-05-18",
        author = "DevOps Team",
        sections = listOf(
            Section(
                heading = "Server Status",
                content = "Current status of all production servers and services.",
                data = mapOf(
                    "API Server Online"      to true,
                    "Database Online"        to true,
                    "Cache Server Online"    to false,
                    "CPU Usage"              to "72%",
                    "Memory Usage"           to "58%",
                    "Active Connections"     to 1024
                )
            ),
            Section(
                heading = "Error Summary",
                content = "Summary of errors and warnings logged in the last 24 hours.",
                data = mapOf(
                    "Critical Errors"  to 2,
                    "Warnings"         to 15,
                    "Info Logs"        to 3421,
                    "Uptime"           to "99.8%"
                )
            )
        )
    )

    // Print all three reports
    println(generateReport(salesReport))
    println()
    println(generateReport(meetingReport))
    println()
    println(generateReport(systemReport))
}