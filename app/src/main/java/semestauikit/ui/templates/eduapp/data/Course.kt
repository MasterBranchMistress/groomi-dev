package com.semestalabs.semestauikit.ui.templates.eduapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class Course(
    val id: Int,
    val title: String,
    val category: String,
    val publishedAt: String,
    val authorName: String,
    val description: String,
    val rating: Float,
    val totalRating: Int,
    val price: Float,
    val finishedLessons: Int,
    val totalLessons: Int,
    val chapters: List<Chapter>,
    @DrawableRes val authorImage: Int,
    @DrawableRes val image: Int,
)

data class Chapter(
    val id: Int,
    val title: String,
    val lessons: List<Lesson>
)

data class Lesson(
    val id: Int,
    val title: String,
    val time: String
)

val courses = listOf(
    Course(
        id = 1,
        title = "Mastering Kotlin for Android Development",
        category = "Programming",
        publishedAt = "2023-06-15",
        authorName = "Jane Doe",
        description = "A comprehensive course designed to equip you with the skills needed to excel in Android app development using Kotlin. Whether you're a beginner or an experienced developer, this course takes you on a journey from understanding Kotlin's fundamentals to mastering advanced concepts like coroutines and Android Jetpack components. You'll learn how to build responsive and user-friendly apps by implementing best practices in coding and architecture. With hands-on projects and real-world examples, this course ensures you gain practical experience and confidence to create professional-grade Android applications.",
        rating = 4.8f,
        totalRating = 1245,
        price = 59.99f,
        finishedLessons = 21,
        totalLessons = 45,
        chapters = listOf(
            Chapter(1, "Introduction to Kotlin", listOf(
                Lesson(id = 1,title = "What is Kotlin?", time = "5:30"),
                Lesson(id = 2,title = "Installing IntelliJ IDEA", time = "4:20"),
                Lesson(id = 3,title = "Hello World Program", time = "2:45"),
                Lesson(id = 4,title = "Kotlin Syntax Basics", time = "10:34"),
                Lesson(id = 5,title = "Common Kotlin Features", time = "1:50")
            )),
            Chapter(2, "Kotlin Basics", listOf(
                Lesson(id = 1,title = "Variables and Constants", time = "5:30"),
                Lesson(id = 2,title = "Data Types", time = "3:47"),
                Lesson(id = 3,title = "Conditional Statements", time = "3:47"),
                Lesson(id = 4,title = "Loops in Kotlin", time = "2:30"),
                Lesson(id = 5,title = "Functions Overview", time = "1:45")
            )),
            Chapter(3, "Object-Oriented Programming", listOf(
                Lesson(id = 1, title = "Classes and Objects", time = "14:15"),
                Lesson(id = 2, title = "Inheritance", time = "08:40"),
                Lesson(id = 3, title = "Interfaces", time = "12:04"),
                Lesson(id = 4, title = "Encapsulation", time = "10:28"),
                Lesson(id = 5, title = "Polymorphism", time = "00:24")
            )),
            Chapter(4, "Android Basics with Kotlin", listOf(
                Lesson(id = 1, title = "Setting up Android Studio", time = "07:20"),
                Lesson(id = 2, title = "Creating Your First App", time = "09:46"),
                Lesson(id = 3, title = "Activity Lifecycle", time = "06:19"),
                Lesson(id = 4, title = "Layouts and Views", time = "12:41"),
                Lesson(id = 5, title = "Event Handling", time = "17:31")
            )),
            Chapter(5, "Advanced Kotlin", listOf(
                Lesson(id = 1, title = "Kotlin Coroutines", time = "17:02"),
                Lesson(id = 2, title = "Sealed Classes", time = "19:56"),
                Lesson(id = 3, title = "Delegation", time = "10:09"),
                Lesson(id = 4, title = "Kotlin DSL", time = "21:14"),
                Lesson(id = 5, title = "Reflection", time = "10:13")
            ))
        ),
        authorImage = R.drawable.sample_user_profile_03,
        image = R.drawable.sample_image_kotlin_course
    ),
    Course(
        id = 2,
        title = "Introduction to Data Science Essentials",
        category = "Data Science",
        publishedAt = "2023-07-20",
        authorName = "John Smith",
        description = "Provides a comprehensive overview of the foundational principles and practices in data science. This e-course delves into key topics such as data manipulation, visualization, and basic machine learning algorithms. It equips learners with the essential tools and techniques needed to analyze and interpret data effectively. Through interactive modules and practical examples, participants gain a solid understanding of how to apply data science concepts to real-world problems. Ideal for beginners, this course sets the stage for further exploration and specialization in the dynamic field of data science.",
        rating = 4.6f,
        totalRating = 3590,
        price = 49.99f,
        finishedLessons = 15,
        totalLessons = 30,
        chapters = listOf(
            Chapter(1, "Getting Started with Data Science", listOf(
                Lesson(id = 1, title = "Introduction to Data Science", time = "17:02"),
                Lesson(id = 2, title = "Python Setup", time = "19:56"),
                Lesson(id = 3, title = "Understanding Data Types", time = "10:09"),
                Lesson(id = 4, title = "Basics of Jupyter Notebooks", time = "21:14"),
                Lesson(id = 5, title = "Installing Libraries", time = "10:13")
            )),
            Chapter(2, "Data Analysis Fundamentals", listOf(
                Lesson(id = 1, title = "Exploring Pandas", time = "07:20"),
                Lesson(id = 2, title = "Data Cleaning", time = "09:46"),
                Lesson(id = 3, title = "Filtering and Sorting Data", time = "06:19"),
                Lesson(id = 4, title = "Data Aggregation", time = "12:41"),
                Lesson(id = 5, title = "Merging DataFrames", time = "17:31")
            )),
            Chapter(3, "Visualization Techniques", listOf(
                Lesson(id = 1, title = "Introduction to Matplotlib", time = "14:15"),
                Lesson(id = 2, title = "Creating Line Charts", time = "08:40"),
                Lesson(id = 3, title = "Bar and Pie Charts", time = "12:04"),
                Lesson(id = 4, title = "Using Seaborn", time = "10:28"),
                Lesson(id = 5, title = "Customizing Visualizations", time = "00:24")
            )),
            Chapter(4, "Statistics Basics", listOf(
                Lesson(id = 1,title = "Measures of Central Tendency", time = "5:30"),
                Lesson(id = 2,title = "Measures of Dispersion", time = "3:47"),
                Lesson(id = 3,title = "Probability Concepts", time = "3:47"),
                Lesson(id = 4,title = "Hypothesis Testing", time = "2:30"),
                Lesson(id = 5,title = "Regression Analysis", time = "1:45")
            )),
            Chapter(5, "Machine Learning Overview", listOf(
                Lesson(id = 1,title = "What is Machine Learning?", time = "5:30"),
                Lesson(id = 2,title = "Supervised Learning", time = "3:47"),
                Lesson(id = 3,title = "Unsupervised Learning", time = "3:47"),
                Lesson(id = 4,title = "Feature Engineering Basics", time = "2:30"),
                Lesson(id = 5,title = "Model Evaluation Metrics", time = "1:45")
            ))
        ),
        authorImage = R.drawable.sample_user_profile_01,
        image = R.drawable.sample_image_data_course
    ),
    Course(
        id = 3,
        title = "UI/UX Design Essentials Training",
        category = "Design",
        publishedAt = "2023-05-10",
        authorName = "Emily Green",
        description = "Offers an in-depth introduction to the fundamental principles of user interface and user experience design. This e-course covers key concepts such as usability, user research, wireframing, and prototyping. Participants will learn how to create intuitive and visually appealing interfaces that enhance user satisfaction and engagement. Through interactive lessons and hands-on projects, learners gain practical skills that can be applied to real-world design challenges. Perfect for beginners and those looking to enhance their design skills, this course provides a solid foundation in UI/UX design essentials.",
        rating = 4.7f,
        totalRating = 785,
        price = 39.99f,
        finishedLessons = 21,
        totalLessons = 40,
        chapters = listOf(
            Chapter(1, "Introduction to UI/UX", listOf(
                    Lesson(id = 1,title = "What is UI/UX?", time = "15:25"),
                    Lesson(id = 2,title = "The Importance of Design", time = "13:14"),
                    Lesson(id = 3,title = "Key Design Principles", time = "3:07"),
                    Lesson(id = 4,title = "The Role of a Designer", time = "2:40"),
                    Lesson(id = 5,title = "Common Tools for UI/UX", time = "7:40")
                )),
            Chapter(2, "User Research", listOf(
                    Lesson(id = 1,title = "Conducting User Interviews", time = "5:15"),
                    Lesson(id = 2,title = "Creating User Personas", time = "10:54"),
                    Lesson(id = 3,title = "Understanding User Flows", time = "7:15"),
                    Lesson(id = 4,title = "Analyzing Data", time = "12:45"),
                    Lesson(id = 5,title = "Defining Pain Points", time = "17:10")
                )),
            Chapter(3, "Wireframing and Prototyping", listOf(
                    Lesson(id = 1,title = "Introduction to Wireframes", time = "3:10"),
                    Lesson(id = 2,title = "Low-Fidelity vs High-Fidelity", time = "1:50"),
                    Lesson(id = 3,title = "Prototyping Tools", time = "17:05"),
                    Lesson(id = 4,title = "Interactive Prototypes", time = "2:45"),
                    Lesson(id = 5,title = "Feedback and Iteration", time = "7:10")
                )),
            Chapter(4, "Visual Design Basics", listOf(
                Lesson(id = 1,title = "Color Theory", time = "8:10"),
                Lesson(id = 2,title = "Typography Essentials", time = "3:50"),
                Lesson(id = 3,title = "Creating a Style Guide", time = "10:05"),
                Lesson(id = 4,title = "Working with Icons", time = "12:45"),
                Lesson(id = 5,title = "Using Grids and Spacing", time = "5:10")
            )),
            Chapter(5, "Testing and Evaluation", listOf(
                Lesson(id = 1,title = "Conducting Usability Tests", time = "2:10"),
                Lesson(id = 2,title = "Gathering User Feedback", time = "5:50"),
                Lesson(id = 3,title = "A/B Testing", time = "1:05"),
                Lesson(id = 4,title = "Improving Designs", time = "12:40"),
                Lesson(id = 5,title = "Finalizing Deliverables", time = "3:10")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_05,
        image = R.drawable.sample_image_design_course
    ),
    Course(
        id = 4,
        title = "Full-Stack Web Development: Build Modern Applications",
        category = "Programming",
        publishedAt = "2023-08-01",
        authorName = "Michael Brown",
        description = "Equips learners with the comprehensive skills required to develop dynamic and robust web applications. This e-course covers both front-end and back-end development, including technologies such as HTML, CSS, JavaScript, Node.js, and databases. Participants will learn to design, develop, and deploy modern web applications from scratch. With hands-on projects and real-world examples, the course provides practical experience in building scalable and maintainable applications. Ideal for aspiring web developers, this training paves the way for a rewarding career in full-stack web development.",
        rating = 4.9f,
        totalRating = 6135,
        price = 79.99f,
        finishedLessons = 5,
        totalLessons = 25,
        chapters = listOf(
            Chapter(1, "Frontend Development with React", listOf(
                Lesson(id = 1,title = "Introduction to React", time = "5:10"),
                Lesson(id = 2,title = "JSX Basics", time = "3:50"),
                Lesson(id = 3,title = "State and Props", time = "4:05"),
                Lesson(id = 4,title = "React Lifecycle Methods", time = "10:40"),
                Lesson(id = 5,title = "Hooks Overview", time = "5:10")
            )),
            Chapter(2, "Backend Development with Node.js", listOf(
                Lesson(id = 1,title = "Introduction to Node.js", time = "1:10"),
                Lesson(id = 2,title = "Setting up Express.js", time = "2:50"),
                Lesson(id = 3,title = "Creating RESTful APIs", time = "3:05"),
                Lesson(id = 4,title = "Middleware Concepts", time = "5:40"),
                Lesson(id = 5,title = "Database Integration", time = "1:10")
            )),
            Chapter(3, "Database Management", listOf(
                Lesson(id = 1,title = "Introduction to MongoDB", time = "3:10"),
                Lesson(id = 2,title = "CRUD Operations", time = "1:50"),
                Lesson(id = 3,title = "Schemas and Models", time = "5:05"),
                Lesson(id = 4,title = "Connecting to the Backend", time = "3:40"),
                Lesson(id = 5,title = "Database Indexing", time = "1:10")
            )),
            Chapter(4, "Authentication and Authorization", listOf(
                Lesson(id = 1,title = "User Authentication Basics", time = "3:15"),
                Lesson(id = 2,title = "Session Management", time = "1:35"),
                Lesson(id = 3,title = "JWT Tokens", time = "5:25"),
                Lesson(id = 4,title = "OAuth 2.0 Basics", time = "3:46"),
                Lesson(id = 5,title = "Protecting Routes", time = "1:18")
            )),
            Chapter(5, "Deployment and Optimization", listOf(
                Lesson(id = 1,title = "Introduction to CI/CD", time = "3:15"),
                Lesson(id = 2,title = "Deploying on AWS", time = "1:35"),
                Lesson(id = 3,title = "Docker Basics", time = "5:25"),
                Lesson(id = 4,title = "Monitoring and Analytics", time = "3:46"),
                Lesson(id = 5,title = "Improving Performance", time = "1:18")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_07,
        image = R.drawable.sample_image_web_course
    ),
    Course(
        id = 5,
        title = "Photography Masterclass: Capture Like a Pro",
        category = "Photography",
        publishedAt = "2023-04-22",
        authorName = "Anna Lee",
        description = "Designed to elevate your photography skills to a professional level. This comprehensive e-course covers essential techniques such as composition, lighting, and post-processing. Participants will learn how to use their cameras effectively, understand different photographic styles, and apply advanced editing tools to enhance their images. Through detailed lessons and practical assignments, learners gain the confidence and expertise needed to capture stunning photographs in various settings. Whether you're a beginner or looking to refine your skills, this masterclass provides the knowledge and practice to capture breathtaking shots like a pro.",
        rating = 4.5f,
        totalRating = 7190,
        price = 29.99f,
        finishedLessons = 5,
        totalLessons = 35,
        chapters = listOf(
            Chapter(1, "Introduction to Photography", listOf(
                Lesson(id = 1,title = "Understanding Your Camera", time = "1:20"),
                Lesson(id = 2,title = "Basic Camera Settings", time = "2:25"),
                Lesson(id = 3,title = "How Light Affects Photos", time = "3:32"),
                Lesson(id = 4,title = "Introduction to Lenses", time = "2:16"),
                Lesson(id = 5,title = "History of Photography", time = "5:28")
            )),
            Chapter(2, "Composition Techniques", listOf(
                Lesson(id = 1,title = "Rule of Thirds", time = "2:14"),
                Lesson(id = 2,title = "Leading Lines", time = "1:15"),
                Lesson(id = 3,title = "Framing Your Subject", time = "4:30"),
                Lesson(id = 4,title = "Depth of Field", time = "1:26"),
                Lesson(id = 5,title = "Color in Photography", time = "3:28")
            )),
            Chapter(3, "Shooting Modes and Settings", listOf(
                Lesson(id = 1,title = "Manual Mode Explained", time = "2:14"),
                Lesson(id = 2,title = "Shutter Priority Mode", time = "1:15"),
                Lesson(id = 3,title = "Aperture Priority Mode", time = "4:30"),
                Lesson(id = 4,title = "ISO Settings", time = "1:26"),
                Lesson(id = 5,title = "Using Focus Modes", time = "3:28")
            )),
            Chapter(4, "Post-Processing Basics", listOf(
                Lesson(id = 1,title = "Introduction to Lightroom", time = "2:14"),
                Lesson(id = 2,title = "Cropping and Straightening", time = "1:15"),
                Lesson(id = 3,title = "Adjusting Exposure and Contrast", time = "4:30"),
                Lesson(id = 4,title = "Color Grading Basics", time = "1:26"),
                Lesson(id = 5,title = "Removing Imperfections", time = "3:28")
            )),
            Chapter(5, "Advanced Photography Tips", listOf(
                Lesson(id = 1,title = "Shooting in Low Light", time = "5:24"),
                Lesson(id = 2,title = "Capturing Motion", time = "2:55"),
                Lesson(id = 3,title = "Using Flash Effectively", time = "5:37"),
                Lesson(id = 4,title = "Creating HDR Images", time = "11:29"),
                Lesson(id = 5,title = "Building a Portfolio", time = "13:18")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_06,
        image = R.drawable.sample_image_photography_course
    ),
    Course(
        id = 6,
        title = "A Beginner's Guide to Digital Marketing",
        category = "Marketing",
        publishedAt = "2023-03-15",
        authorName = "Chris Walker",
        description = "Provides a thorough introduction to the essential strategies and tools used in digital marketing. This e-course covers topics such as search engine optimization (SEO), social media marketing, email marketing, and content creation. Participants will learn how to develop effective marketing campaigns, analyze performance metrics, and use digital platforms to reach their target audience. With practical examples and interactive modules, learners gain hands-on experience in executing digital marketing tactics. Perfect for newcomers to the field, this course sets the foundation for a successful career in digital marketing.",
        rating = 4.4f,
        totalRating = 2949,
        price = 45.99f,
        finishedLessons = 0,
        totalLessons = 40,
        chapters = listOf(
            Chapter(1, "Introduction to Digital Marketing", listOf(
                Lesson(id = 1,title = "Understanding Digital Marketing", time = "3:14"),
                Lesson(id = 2,title = "Types of Digital Marketing", time = "10:15"),
                Lesson(id = 3,title = "Marketing Channels", time = "5:37"),
                Lesson(id = 4,title = "Building an Audience", time = "1:19"),
                Lesson(id = 5,title = "The Marketing Funnel", time = "1:15")
            )),
            Chapter(2, "Search Engine Optimization (SEO)", listOf(
                Lesson(id = 1,title = "Keyword Research", time = "10:14"),
                Lesson(id = 2,title = "On-Page SEO", time = "1:15"),
                Lesson(id = 3,title = "Off-Page SEO", time = "2:37"),
                Lesson(id = 4,title = "Technical SEO Basics", time = "5:19"),
                Lesson(id = 5,title = "Analyzing SEO Metrics", time = "4:15")
            )),
            Chapter(3, "Social Media Marketing", listOf(
                Lesson(id = 1,title = "Choosing the Right Platform", time = "2:14"),
                Lesson(id = 2,title = "Content Creation", time = "1:15"),
                Lesson(id = 3,title = "Running Paid Ads", time = "3:37"),
                Lesson(id = 4,title = "Engagement Strategies", time = "2:19"),
                Lesson(id = 5,title = "Measuring Social Media ROI", time = "1:15")
            )),
            Chapter(4, "Email Marketing", listOf(
                Lesson(id = 1,title = "Building an Email List", time = "2:14"),
                Lesson(id = 2,title = "Writing Effective Emails", time = "1:15"),
                Lesson(id = 3,title = "Automating Campaigns", time = "3:37"),
                Lesson(id = 4,title = "Personalization Techniques", time = "2:19"),
                Lesson(id = 5,title = "Analyzing Campaign Performance", time = "1:15")
            )),
            Chapter(5, "Analytics and Reporting", listOf(
                Lesson(id = 1,title = "Understanding Google Analytics", time = "2:14"),
                Lesson(id = 2,title = "Interpreting Data", time = "1:15"),
                Lesson(id = 3,title = "Tracking Campaigns", time = "3:37"),
                Lesson(id = 4,title = "Setting KPIs", time = "2:19"),
                Lesson(id = 5,title = "Using Data for Improvement", time = "1:15")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_04,
        image = R.drawable.sample_image_marketing_course
    ),
    Course(
        id = 7,
        title = "The Complete Java Developer Course",
        category = "Programming",
        publishedAt = "2023-09-05",
        authorName = "Robert White",
        description = "Offers an extensive and in-depth journey into the world of Java programming. This e-course covers fundamental to advanced topics, including object-oriented programming, data structures, algorithms, and web development with Java. Participants will learn to build robust applications, understand best practices, and develop problem-solving skills. Through practical coding exercises and real-world projects, learners gain the hands-on experience needed to become proficient Java developers.",
        rating = 4.8f,
        totalRating = 1783,
        price = 69.99f,
        finishedLessons = 0,
        totalLessons = 32,
        chapters = listOf(
            Chapter(1, "Java Basics", listOf(
                Lesson(id = 1,title = "Introduction to Java", time = "2:14"),
                Lesson(id = 2,title = "Setting up Your Environment", time = "1:15"),
                Lesson(id = 3,title = "Hello World Program", time = "3:37"),
                Lesson(id = 4,title = "Variables and Data Types", time = "2:19"),
                Lesson(id = 5,title = "Basic Syntax", time = "1:15")
            )),
            Chapter(2, "Object-Oriented Programming", listOf(
                Lesson(id = 1,title = "Classes and Objects", time = "2:14"),
                Lesson(id = 2,title = "Inheritance", time = "1:15"),
                Lesson(id = 3,title = "Abstraction", time = "3:37"),
                Lesson(id = 4,title = "Encapsulation", time = "2:19"),
                Lesson(id = 5,title = "Polymorphism", time = "1:15")
            )),
            Chapter(3, "Advanced Java Features", listOf(
                Lesson(id = 1,title = "Generics", time = "2:14"),
                Lesson(id = 2,title = "Collections Framework", time = "1:15"),
                Lesson(id = 3,title = "Streams API", time = "3:37"),
                Lesson(id = 4,title = "Lambda Expressions", time = "2:19"),
                Lesson(id = 5,title = "Concurrency", time = "1:15")
            )),
            Chapter(4, "Working with Databases", listOf(
                Lesson(id = 1,title = "Introduction to JDBC", time = "2:14"),
                Lesson(id = 2,title = "Connecting to Databases", time = "1:15"),
                Lesson(id = 3,title = "Executing SQL Queries", time = "3:37"),
                Lesson(id = 4,title = "ORM Basics", time = "2:19"),
                Lesson(id = 5,title = "Hibernate Introduction", time = "1:15")
            )),
            Chapter(5, "Building Applications", listOf(
                Lesson(id = 1,title = "Creating a Console Application", time = "2:14"),
                Lesson(id = 2,title = "JavaFX Basics", time = "1:15"),
                Lesson(id = 3,title = "Building Web Applications with Spring Boot", time = "3:37"),
                Lesson(id = 4,title = "Testing Java Applications", time = "2:19"),
                Lesson(id = 5,title = "Deploying Applications", time = "1:15")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_09,
        image = R.drawable.sample_image_java_course
    ),
    Course(
        id = 8,
        title = "Build Confidence and Captivate Your Audience",
        category = "Personal Development",
        publishedAt = "2023-02-10",
        authorName = "Linda Gray",
        description = "Designed to help individuals develop the skills needed to speak confidently and engage their audience effectively. This e-course covers essential public speaking techniques, such as voice modulation, body language, and storytelling. Participants will learn how to craft compelling speeches, manage stage fright, and connect with their audience on a deeper level. Through practical exercises and interactive lessons, learners gain the confidence and charisma needed to deliver impactful presentations.",
        rating = 4.6f,
        totalRating = 9240,
        price = 35.99f,
        finishedLessons = 0,
        totalLessons = 28,
        chapters = listOf(
            Chapter(1, "Introduction to Public Speaking", listOf(
                Lesson(id = 1,title = "Overcoming Fear", time = "2:14"),
                Lesson(id = 2,title = "The Power of Storytelling", time = "1:15"),
                Lesson(id = 3,title = "Knowing Your Audience", time = "3:37"),
                Lesson(id = 4,title = "Understanding Different Speaking Styles", time = "2:19"),
                Lesson(id = 5,title = "Developing Confidence", time = "1:15")
            )),
            Chapter(2, "Crafting Your Speech", listOf(
                Lesson(id = 1,title = "Choosing a Topic", time = "2:14"),
                Lesson(id = 2,title = "Structuring Your Speech", time = "1:15"),
                Lesson(id = 3,title = "Writing Effective Openings", time = "3:37"),
                Lesson(id = 4,title = "Using Transitions", time = "2:19"),
                Lesson(id = 5,title = "Creating Memorable Conclusions", time = "1:15")
            )),
            Chapter(3, "Delivery Techniques", listOf(
                Lesson(id = 1,title = "Mastering Body Language", time = "2:14"),
                Lesson(id = 2,title = "Using Vocal Variety", time = "1:15"),
                Lesson(id = 3,title = "Engaging with the Audience", time = "3:37"),
                Lesson(id = 4,title = "Handling Q&A", time = "2:19"),
                Lesson(id = 5,title = "Using Visual Aids", time = "1:15")
            )),
            Chapter(4, "Practice Makes Perfect", listOf(
                Lesson(id = 1,title = "Rehearsal Strategies", time = "2:14"),
                Lesson(id = 2,title = "Recording Yourself", time = "1:15"),
                Lesson(id = 3,title = "Receiving Feedback", time = "3:37"),
                Lesson(id = 4,title = "Improving Timing", time = "2:19"),
                Lesson(id = 5,title = "Eliminating Filler Words", time = "1:15")
            )),
            Chapter(5, "Advanced Speaking Skills", listOf(
                Lesson(id = 1,title = "Improvisation Techniques", time = "2:14"),
                Lesson(id = 2,title = "Speaking on Panels", time = "1:15"),
                Lesson(id = 3,title = "Handling Difficult Questions", time = "3:37"),
                Lesson(id = 4,title = "Persuasive Speaking", time = "2:19"),
                Lesson(id = 5,title = "Building Your Speaking Career", time = "1:15")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_10,
        image = R.drawable.sample_image_speaking_course
    ),
    Course(
        id = 9,
        title = "Master Data Analysis and Automation with Excel",
        category = "Business",
        publishedAt = "2023-10-15",
        authorName = "Steve Carter",
        description = "A comprehensive e-course designed to equip learners with advanced skills in Excel. This course covers data manipulation, advanced functions, pivot tables, and automation techniques using macros and VBA. Participants will learn how to analyze large datasets, automate repetitive tasks, and create dynamic reports. Through hands-on exercises and real-world examples, learners gain practical experience in leveraging Excel for efficient data analysis and automation.",
        rating = 4.7f,
        totalRating = 5637,
        price = 25.99f,
        finishedLessons = 0,
        totalLessons = 45,
        chapters = listOf(
            Chapter(1, "Excel Basics Refresher", listOf(
                Lesson(id = 1,title = "Working with Cells", time = "2:14"),
                Lesson(id = 2,title = "Basic Formulas", time = "1:15"),
                Lesson(id = 3,title = "Formatting Tips", time = "3:37"),
                Lesson(id = 4,title = "Shortcuts for Efficiency", time = "2:19"),
                Lesson(id = 5,title = "Data Organization", time = "1:15")
            )),
            Chapter(2, "Intermediate Functions", listOf(
                Lesson(id = 1,title = "IF Statements", time = "2:14"),
                Lesson(id = 2,title = "VLOOKUP and HLOOKUP", time = "1:15"),
                Lesson(id = 3,title = "Using INDEX and MATCH", time = "3:37"),
                Lesson(id = 4,title = "TEXT Functions", time = "2:19"),
                Lesson(id = 5,title = "Date and Time Functions", time = "1:15")
            )),
            Chapter(3, "Advanced Functions", listOf(
                Lesson(id = 1,title = "Nested Functions", time = "2:14"),
                Lesson(id = 2,title = "Array Formulas", time = "1:15"),
                Lesson(id = 3,title = "Dynamic Named Ranges", time = "3:37"),
                Lesson(id = 4,title = "Using OFFSET", time = "2:19"),
                Lesson(id = 5,title = "Creating Custom Functions with VBA", time = "1:15")
            )),
            Chapter(4, "Data Visualization", listOf(
                Lesson(id = 1,title = "Creating Charts", time = "2:14"),
                Lesson(id = 2,title = "Using Pivot Tables", time = "1:15"),
                Lesson(id = 3,title = "Conditional Formatting", time = "3:37"),
                Lesson(id = 4,title = "Dashboards in Excel", time = "2:19"),
                Lesson(id = 5,title = "Advanced Chart Customizations", time = "1:15")
            )),
            Chapter(5, "Macros and Automation", listOf(
                Lesson(id = 1,title = "Recording Macros", time = "2:14"),
                Lesson(id = 2,title = "Editing Macro Code", time = "1:15"),
                Lesson(id = 3,title = "Using VBA for Automation", time = "3:37"),
                Lesson(id = 4,title = "Debugging Macros", time = "2:19"),
                Lesson(id = 5,title = "Building Excel Applications", time = "1:15")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_01,
        image = R.drawable.sample_image_excel_course
    ),
    Course(
        id = 10,
        title = "Fitness and Nutrition Essentials",
        category = "Health",
        publishedAt = "2023-11-10",
        authorName = "Jessica Wilson",
        description = "Provides a foundational understanding of key principles in physical fitness and nutrition. This e-course covers topics such as exercise routines, dietary planning, and the importance of balanced nutrition. Participants will learn how to create personalized fitness plans, understand nutritional labels, and make informed dietary choices to support a healthy lifestyle. Through practical advice and evidence-based strategies, learners gain the tools needed to improve their overall health and wellness.",
        rating = 4.5f,
        totalRating = 4651,
        price = 19.99f,
        finishedLessons = 0,
        totalLessons = 50,
        chapters = listOf(
            Chapter(1, "Fitness Basics", listOf(
                Lesson(id = 1,title = "Understanding Fitness", time = "2:14"),
                Lesson(id = 2,title = "Types of Exercises", time = "1:15"),
                Lesson(id = 3,title = "Creating a Workout Plan", time = "3:37"),
                Lesson(id = 4,title = "Monitoring Progress", time = "2:19"),
                Lesson(id = 5,title = "Safety Tips", time = "1:15")
            )),
            Chapter(2, "Nutrition Fundamentals", listOf(
                Lesson(id = 1,title = "Macronutrients Overview", time = "2:14"),
                Lesson(id = 2,title = "Reading Food Labels", time = "1:15"),
                Lesson(id = 3,title = "Meal Timing and Frequency", time = "3:37"),
                Lesson(id = 4,title = "Hydration Tips", time = "2:19"),
                Lesson(id = 5,title = "Common Diet Myths", time = "1:15")
            )),
            Chapter(3, "Advanced Fitness Techniques", listOf(
                Lesson(id = 1,title = "Strength Training Basics", time = "2:14"),
                Lesson(id = 2,title = "High-Intensity Interval Training (HIIT)", time = "1:15"),
                Lesson(id = 3,title = "Flexibility Exercises", time = "3:37"),
                Lesson(id = 4,title = "Endurance Training", time = "2:19"),
                Lesson(id = 5,title = "Injury Prevention", time = "1:15")
            )),
            Chapter(4, "Special Diets", listOf(
                Lesson(id = 1,title = "Introduction to Keto", time = "2:14"),
                Lesson(id = 2,title = "Vegan and Vegetarian Diets", time = "1:15"),
                Lesson(id = 3,title = "Low-Carb Diet Plans", time = "3:37"),
                Lesson(id = 4,title = "Intermittent Fasting Basics", time = "2:19"),
                Lesson(id = 5,title = "Choosing the Right Diet", time = "1:15")
            )),
            Chapter(5, "Maintaining Healthy Habits", listOf(
                Lesson(id = 1,title = "Building Discipline", time = "2:14"),
                Lesson(id = 2,title = "Overcoming Setbacks", time = "1:15"),
                Lesson(id = 3,title = "Staying Motivated", time = "3:37"),
                Lesson(id = 4,title = "Tracking Your Progress", time = "2:19"),
                Lesson(id = 5,title = "Creating a Long-Term Plan", time = "1:15")
            )),
        ),
        authorImage = R.drawable.sample_user_profile_08,
        image = R.drawable.sample_image_fitness_course
    )
)
