package com.foliohub.app.data.repository

import android.content.Context
import androidx.core.content.ContextCompat
import com.foliohub.app.R
import com.foliohub.app.data.model.Book
import com.foliohub.app.data.model.Category

object BookRepository {

    fun getAllBooks(context: Context): List<Book> = listOf(

        // ===== PYTHON (10 books) =====
        Book(
            id = 1,
            title = "Automate the Boring Stuff with Python",
            author = "Al Sweigart",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "Learn how to automate tasks with Python. Covers web scraping, PDF manipulation, Excel automation, and more. Free under Creative Commons license.",
            coverUrl = "https://automatetheboringstuff.com/images/automate_2e_cover.png",
            pdfUrl = "https://automatetheboringstuff.com/2e/chapter0/",
            rating = 4.9f, pages = 592, year = 2020, fileSize = "15 MB",
            tags = listOf("Beginner", "Automation", "Free")
        ),
        Book(
            id = 2,
            title = "Think Python 2nd Edition",
            author = "Allen B. Downey",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "How to Think Like a Computer Scientist. A great introduction to Python programming with clear explanations and exercises.",
            coverUrl = "https://greenteapress.com/wp/wp-content/uploads/2021/03/think_python_medium.jpg",
            pdfUrl = "https://greenteapress.com/thinkpython2/thinkpython2.pdf",
            rating = 4.7f, pages = 292, year = 2015, fileSize = "3 MB",
            tags = listOf("Beginner", "Free", "Open Source")
        ),
        Book(
            id = 3,
            title = "Think Stats 2nd Edition",
            author = "Allen B. Downey",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "Exploratory Data Analysis in Python. Learn statistics and probability using real datasets and Python code.",
            coverUrl = "https://greenteapress.com/wp/wp-content/uploads/2014/06/thinkstats2.png",
            pdfUrl = "https://greenteapress.com/thinkstats2/thinkstats2.pdf",
            rating = 4.6f, pages = 226, year = 2014, fileSize = "4 MB",
            tags = listOf("Statistics", "Data", "Free")
        ),
        Book(
            id = 4,
            title = "Think DSP — Digital Signal Processing",
            author = "Allen B. Downey",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "Digital Signal Processing in Python. Covers signals, spectra, Fourier transforms, and filtering with Python examples.",
            coverUrl = "https://greenteapress.com/wp/wp-content/uploads/2016/08/thinkdsp.png",
            pdfUrl = "https://greenteapress.com/thinkdsp/thinkdsp.pdf",
            rating = 4.5f, pages = 168, year = 2016, fileSize = "3 MB",
            tags = listOf("DSP", "Advanced", "Free")
        ),
        Book(
            id = 5,
            title = "Dive Into Python 3",
            author = "Mark Pilgrim",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "A hands-on guide to Python 3 and its differences from Python 2. Covers comprehensions, iterators, generators, and more.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781430224150-L.jpg",
            pdfUrl = "https://diveintopython3.net/",
            rating = 4.6f, pages = 360, year = 2009, fileSize = "5 MB",
            tags = listOf("Python3", "Intermediate", "Free")
        ),
        Book(
            id = 6,
            title = "Invent Your Own Computer Games with Python",
            author = "Al Sweigart",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "Learn programming by making games! Build text adventures, guessing games, and more using Python. Perfect for absolute beginners.",
            coverUrl = "https://inventwithpython.com/images/cover_invent4th_thumb.jpg",
            pdfUrl = "https://inventwithpython.com/invent4thed/chapter1.html",
            rating = 4.7f, pages = 440, year = 2016, fileSize = "8 MB",
            tags = listOf("Games", "Beginner", "Free")
        ),
        Book(
            id = 7,
            title = "Python for Everybody",
            author = "Dr. Charles Severance",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "Exploring Data Using Python 3. Based on the popular Coursera course. Covers variables, functions, loops, files, and databases.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781530051120-L.jpg",
            pdfUrl = "https://do1.dr-chuck.com/pythonlearn/EN_us/pythonlearn.pdf",
            rating = 4.8f, pages = 242, year = 2016, fileSize = "4 MB",
            tags = listOf("Beginner", "Coursera", "Free")
        ),
        Book(
            id = 8,
            title = "The Big Book of Small Python Projects",
            author = "Al Sweigart",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "81 Easy Practice Programs. Build fun mini-projects to sharpen your Python skills. Great for intermediate learners.",
            coverUrl = "https://inventwithpython.com/bigbookpython/images/cover_bigbookpython_thumb.jpg",
            pdfUrl = "https://inventwithpython.com/bigbookpython/",
            rating = 4.6f, pages = 440, year = 2021, fileSize = "9 MB",
            tags = listOf("Projects", "Intermediate", "Free")
        ),
        Book(
            id = 9,
            title = "Beyond the Basic Stuff with Python",
            author = "Al Sweigart",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "Best Practices for Writing Clean Code. Covers OOP, debugging, performance, and software design principles in Python.",
            coverUrl = "https://inventwithpython.com/beyond/images/cover_beyond_thumb.jpg",
            pdfUrl = "https://inventwithpython.com/beyond/chapter1.html",
            rating = 4.7f, pages = 384, year = 2020, fileSize = "7 MB",
            tags = listOf("Intermediate", "Clean Code", "Free")
        ),
        Book(
            id = 10,
            title = "A Byte of Python",
            author = "Swaroop C H",
            category = "Python",
            categoryColor = ContextCompat.getColor(context, R.color.cat_python),
            description = "A free book on programming using the Python language. Ideal for beginners. Available in many languages worldwide.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9789888407422-L.jpg",
            pdfUrl = "https://python.swaroopch.com/",
            rating = 4.5f, pages = 117, year = 2013, fileSize = "1 MB",
            tags = listOf("Beginner", "Free", "Short")
        ),

        // ===== C++ (6 books) =====
        Book(
            id = 11,
            title = "C++ Annotations",
            author = "Frank B. Brokken",
            category = "C++",
            categoryColor = ContextCompat.getColor(context, R.color.cat_cpp),
            description = "Extensive C++ tutorial covering all major features of C++17. Used in university courses worldwide. Freely available online.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9789050210249-L.jpg",
            pdfUrl = "https://fbb-git.gitlab.io/cppannotations/cppannotations.pdf",
            rating = 4.6f, pages = 1060, year = 2021, fileSize = "6 MB",
            tags = listOf("C++17", "University", "Free")
        ),
        Book(
            id = 12,
            title = "Introduction to Design Patterns in C++",
            author = "Open Source Community",
            category = "C++",
            categoryColor = ContextCompat.getColor(context, R.color.cat_cpp),
            description = "Learn software design patterns with C++ examples. Covers creational, structural, and behavioral patterns with real code.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780201633610-L.jpg",
            pdfUrl = "https://www.cs.unc.edu/~stotts/GOF/hires/pat4dfso.htm",
            rating = 4.5f, pages = 320, year = 2018, fileSize = "4 MB",
            tags = listOf("Design Patterns", "Intermediate", "OOP")
        ),
        Book(
            id = 13,
            title = "Open Data Structures in C++",
            author = "Pat Morin",
            category = "C++",
            categoryColor = ContextCompat.getColor(context, R.color.cat_cpp),
            description = "A free textbook covering arrays, linked lists, skiplists, hash tables, binary trees, and graphs — all implemented in C++.",
            coverUrl = "https://opendatastructures.org/ods-cpp/ods-cpp-toc.html",
            pdfUrl = "https://opendatastructures.org/ods-cpp.pdf",
            rating = 4.7f, pages = 336, year = 2013, fileSize = "5 MB",
            tags = listOf("Data Structures", "Free", "Academic")
        ),
        Book(
            id = 14,
            title = "The Rook's Guide to C++",
            author = "Various Authors",
            category = "C++",
            categoryColor = ContextCompat.getColor(context, R.color.cat_cpp),
            description = "A community-written C++ textbook designed for beginners. Covers fundamentals of C++ with clear examples and exercises.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780985907000-L.jpg",
            pdfUrl = "https://rooksguide.org/wp-content/uploads/2013/12/rooks_guide_to_cpp_print_version.pdf",
            rating = 4.4f, pages = 166, year = 2013, fileSize = "2 MB",
            tags = listOf("Beginner", "Free", "Community")
        ),
        Book(
            id = 15,
            title = "How to Think Like a Computer Scientist — C++",
            author = "Allen B. Downey",
            category = "C++",
            categoryColor = ContextCompat.getColor(context, R.color.cat_cpp),
            description = "An introduction to computer science using C++. Covers all fundamental programming concepts from variables to object-oriented design.",
            coverUrl = "https://greenteapress.com/wp/wp-content/uploads/2014/06/thinkcpp.jpg",
            pdfUrl = "https://greenteapress.com/thinkcpp/thinkCScpp.pdf",
            rating = 4.5f, pages = 191, year = 2012, fileSize = "2 MB",
            tags = listOf("Beginner", "Free", "OOP")
        ),
        Book(
            id = 16,
            title = "Fundamentals of C++ Programming",
            author = "Richard Halterman",
            category = "C++",
            categoryColor = ContextCompat.getColor(context, R.color.cat_cpp),
            description = "A comprehensive introduction to C++ programming. Covers all the fundamentals from basic syntax to object-oriented programming.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780985907006-L.jpg",
            pdfUrl = "https://python.cs.southern.edu/cppbook/progcpp.pdf",
            rating = 4.6f, pages = 766, year = 2018, fileSize = "8 MB",
            tags = listOf("Beginner", "Free", "Comprehensive")
        ),

        // ===== KOTLIN (5 books) =====
        Book(
            id = 17,
            title = "Kotlin Boot Camp for Programmers",
            author = "Google / Udacity",
            category = "Kotlin",
            categoryColor = ContextCompat.getColor(context, R.color.cat_kotlin),
            description = "Official Google/Udacity course material for learning Kotlin. Covers all Kotlin fundamentals with hands-on codelabs.",
            coverUrl = "https://developer.android.com/codelabs/kotlin-bootcamp-introduction/img/kotlin_bootcamp.png",
            pdfUrl = "https://developer.android.com/courses/kotlin-bootcamp/overview",
            rating = 4.8f, pages = 200, year = 2019, fileSize = "3 MB",
            tags = listOf("Google", "Official", "Free")
        ),
        Book(
            id = 18,
            title = "Kotlin Reference Documentation",
            author = "JetBrains",
            category = "Kotlin",
            categoryColor = ContextCompat.getColor(context, R.color.cat_kotlin),
            description = "The official Kotlin language reference by JetBrains. Complete coverage of all language features, standard library, and best practices.",
            coverUrl = "https://kotlinlang.org/assets/images/open-graph/kotlin_250x250.png",
            pdfUrl = "https://kotlinlang.org/docs/kotlin-reference.pdf",
            rating = 4.9f, pages = 450, year = 2023, fileSize = "6 MB",
            tags = listOf("Official", "Reference", "Free")
        ),
        Book(
            id = 19,
            title = "Kotlin for Android Developers",
            author = "Antonio Leiva",
            category = "Kotlin",
            categoryColor = ContextCompat.getColor(context, R.color.cat_kotlin),
            description = "Learn Kotlin while developing an Android app. Practical guide covering Kotlin features as applied to real Android development.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781537614199-L.jpg",
            pdfUrl = "https://leanpub.com/kotlin-for-android-developers/read",
            rating = 4.6f, pages = 233, year = 2016, fileSize = "4 MB",
            tags = listOf("Android", "Practical", "Free Preview")
        ),
        Book(
            id = 20,
            title = "Learning Kotlin — JetBrains Guide",
            author = "JetBrains Team",
            category = "Kotlin",
            categoryColor = ContextCompat.getColor(context, R.color.cat_kotlin),
            description = "Official JetBrains learning guide for Kotlin. Step-by-step tutorials covering basics, OOP, functional programming, and coroutines.",
            coverUrl = "https://kotlinlang.org/assets/images/open-graph/kotlin_250x250.png",
            pdfUrl = "https://kotlinlang.org/docs/getting-started.html",
            rating = 4.7f, pages = 300, year = 2022, fileSize = "5 MB",
            tags = listOf("Official", "Tutorial", "Free")
        ),
        Book(
            id = 21,
            title = "Android Kotlin Fundamentals",
            author = "Google Codelabs",
            category = "Kotlin",
            categoryColor = ContextCompat.getColor(context, R.color.cat_kotlin),
            description = "Google's official Android development course using Kotlin. Learn to build Android apps with modern architecture components.",
            coverUrl = "https://developer.android.com/codelabs/kotlin-android-training-welcome/img/android_kotlin.png",
            pdfUrl = "https://developer.android.com/courses/android-basics-kotlin/course",
            rating = 4.8f, pages = 400, year = 2021, fileSize = "7 MB",
            tags = listOf("Android", "Google", "Free")
        ),

        // ===== SQL / DATABASE (6 books) =====
        Book(
            id = 22,
            title = "Use The Index, Luke!",
            author = "Markus Winand",
            category = "SQL",
            categoryColor = ContextCompat.getColor(context, R.color.cat_sql),
            description = "A free guide to SQL performance for developers. Learn about indexes, execution plans, and query optimization in plain English.",
            coverUrl = "https://use-the-index-luke.com/static/img/use-the-index-luke-cover.png",
            pdfUrl = "https://use-the-index-luke.com/sql/table-of-contents",
            rating = 4.9f, pages = 232, year = 2012, fileSize = "3 MB",
            tags = listOf("Performance", "Free", "Advanced")
        ),
        Book(
            id = 23,
            title = "SQL Tutorial — Mode Analytics",
            author = "Mode Analytics Team",
            category = "SQL",
            categoryColor = ContextCompat.getColor(context, R.color.cat_sql),
            description = "A comprehensive free SQL tutorial covering basic to advanced queries, aggregations, joins, subqueries, and window functions.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780596009762-L.jpg",
            pdfUrl = "https://mode.com/sql-tutorial/",
            rating = 4.7f, pages = 180, year = 2020, fileSize = "2 MB",
            tags = listOf("Beginner", "Free", "Analytics")
        ),
        Book(
            id = 24,
            title = "Learning SQL — Stanford Open Course",
            author = "Jennifer Widom — Stanford",
            category = "SQL",
            categoryColor = ContextCompat.getColor(context, R.color.cat_sql),
            description = "Stanford University's free SQL course materials. Covers relational databases, SQL queries, indexes, views, and transactions.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780596520830-L.jpg",
            pdfUrl = "https://web.stanford.edu/class/cs145/cs145-notes.pdf",
            rating = 4.8f, pages = 210, year = 2019, fileSize = "4 MB",
            tags = listOf("Stanford", "Academic", "Free")
        ),
        Book(
            id = 25,
            title = "Readings in Database Systems 5th Ed",
            author = "Peter Bailis, Joseph M. Hellerstein",
            category = "SQL",
            categoryColor = ContextCompat.getColor(context, R.color.cat_sql),
            description = "The Red Book — essential readings in database systems. Covers classic papers and modern advances in database research.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780262693141-L.jpg",
            pdfUrl = "http://www.redbook.io/pdf/redbook-5th-edition.pdf",
            rating = 4.7f, pages = 324, year = 2015, fileSize = "5 MB",
            tags = listOf("Advanced", "Research", "Free")
        ),
        Book(
            id = 26,
            title = "Database Design — 2nd Edition",
            author = "Adrienne Watt",
            category = "SQL",
            categoryColor = ContextCompat.getColor(context, R.color.cat_sql),
            description = "A free textbook on database design covering ER diagrams, normalization, SQL, and transactions. Great for students.",
            coverUrl = "https://opentextbc.ca/dbdesign01/wp-content/uploads/sites/11/2013/12/book_cover_design2-e1390273228237.jpg",
            pdfUrl = "https://opentextbc.ca/dbdesign01/open/download?type=pdf",
            rating = 4.5f, pages = 250, year = 2014, fileSize = "3 MB",
            tags = listOf("Beginner", "Free", "Design")
        ),
        Book(
            id = 27,
            title = "PostgreSQL Tutorial",
            author = "PostgreSQL Global Dev Group",
            category = "SQL",
            categoryColor = ContextCompat.getColor(context, R.color.cat_sql),
            description = "The official PostgreSQL tutorial and documentation. Covers installation, SQL syntax, advanced queries, and administration.",
            coverUrl = "https://www.postgresql.org/media/img/about/press/elephant.png",
            pdfUrl = "https://www.postgresql.org/files/documentation/pdf/15/postgresql-15-A4.pdf",
            rating = 4.8f, pages = 3000, year = 2023, fileSize = "18 MB",
            tags = listOf("Official", "PostgreSQL", "Free")
        ),

        // ===== ANDROID (5 books) =====
        Book(
            id = 28,
            title = "Android Developer Fundamentals",
            author = "Google Developers",
            category = "Android",
            categoryColor = ContextCompat.getColor(context, R.color.cat_android),
            description = "Official Google course for Android app development. Covers activities, intents, RecyclerView, databases, and background tasks.",
            coverUrl = "https://developer.android.com/static/images/brand/Android_Robot.png",
            pdfUrl = "https://developer.android.com/courses/fundamentals-training/overview-v2",
            rating = 4.8f, pages = 500, year = 2022, fileSize = "10 MB",
            tags = listOf("Google", "Official", "Free")
        ),
        Book(
            id = 29,
            title = "Android App Development for Beginners",
            author = "Tuts+ / Envato",
            category = "Android",
            categoryColor = ContextCompat.getColor(context, R.color.cat_android),
            description = "A beginner-friendly guide to Android development. Learn to build your first app with step-by-step instructions.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781491974056-L.jpg",
            pdfUrl = "https://code.tutsplus.com/series/android-from-scratch--cms-760",
            rating = 4.5f, pages = 200, year = 2020, fileSize = "5 MB",
            tags = listOf("Beginner", "Tutorial", "Free")
        ),
        Book(
            id = 30,
            title = "Material Design Guidelines",
            author = "Google Design Team",
            category = "Android",
            categoryColor = ContextCompat.getColor(context, R.color.cat_android),
            description = "Google's official Material Design specification. Learn design principles, components, and patterns for beautiful Android UIs.",
            coverUrl = "https://lh3.googleusercontent.com/sNOqbIJ3SNDL-t_cN1FaFB9j08TITGJhq1n2lpb-oEp-f5MqIMCQQfZNBRHXJaOZFDs",
            pdfUrl = "https://m3.material.io/",
            rating = 4.7f, pages = 300, year = 2023, fileSize = "6 MB",
            tags = listOf("Design", "Official", "Free")
        ),
        Book(
            id = 31,
            title = "Jetpack Compose — Official Guide",
            author = "Google Android Team",
            category = "Android",
            categoryColor = ContextCompat.getColor(context, R.color.cat_android),
            description = "The official guide to Jetpack Compose — Android's modern UI toolkit. Build beautiful native UIs with less code.",
            coverUrl = "https://developer.android.com/static/codelabs/jetpack-compose-basics/img/hero.png",
            pdfUrl = "https://developer.android.com/jetpack/compose/documentation",
            rating = 4.9f, pages = 400, year = 2023, fileSize = "8 MB",
            tags = listOf("Compose", "Official", "Modern")
        ),
        Book(
            id = 32,
            title = "Android Architecture Guide",
            author = "Google Android Team",
            category = "Android",
            categoryColor = ContextCompat.getColor(context, R.color.cat_android),
            description = "Guide to Android app architecture. Covers MVVM, LiveData, ViewModel, Room database, and dependency injection with Hilt.",
            coverUrl = "https://developer.android.com/static/topic/libraries/architecture/images/final-architecture.png",
            pdfUrl = "https://developer.android.com/topic/architecture",
            rating = 4.8f, pages = 250, year = 2023, fileSize = "5 MB",
            tags = listOf("MVVM", "Architecture", "Free")
        ),

        // ===== JAVA (5 books) =====
        Book(
            id = 33,
            title = "Introduction to Programming Using Java",
            author = "David J. Eck",
            category = "Java",
            categoryColor = ContextCompat.getColor(context, R.color.cat_java),
            description = "A free, open-source textbook for introductory programming courses using Java. Covers OOP, GUI, data structures, and algorithms.",
            coverUrl = "https://math.hws.edu/javanotes/javanotes8-cover-front.jpg",
            pdfUrl = "https://math.hws.edu/javanotes/javanotes9-linked.pdf",
            rating = 4.7f, pages = 828, year = 2022, fileSize = "7 MB",
            tags = listOf("Beginner", "Free", "University")
        ),
        Book(
            id = 34,
            title = "Think Java 2nd Edition",
            author = "Allen B. Downey",
            category = "Java",
            categoryColor = ContextCompat.getColor(context, R.color.cat_java),
            description = "How to Think Like a Computer Scientist using Java. Covers all fundamentals of programming with clear examples and exercises.",
            coverUrl = "https://greenteapress.com/wp/wp-content/uploads/2020/06/think_java_2e_cover.jpg",
            pdfUrl = "https://greenteapress.com/thinkjava7/thinkjava2.pdf",
            rating = 4.6f, pages = 306, year = 2020, fileSize = "3 MB",
            tags = listOf("Beginner", "Free", "OOP")
        ),
        Book(
            id = 35,
            title = "Open Data Structures in Java",
            author = "Pat Morin",
            category = "Java",
            categoryColor = ContextCompat.getColor(context, R.color.cat_java),
            description = "A free textbook on data structures implemented in Java. Covers arrays, linked lists, hash tables, trees, and graphs.",
            coverUrl = "https://opendatastructures.org/versions/edition-0.1G/ods-java/ods-java.png",
            pdfUrl = "https://opendatastructures.org/ods-java.pdf",
            rating = 4.5f, pages = 310, year = 2013, fileSize = "4 MB",
            tags = listOf("Data Structures", "Free", "Academic")
        ),
        Book(
            id = 36,
            title = "Java Programming Wikibook",
            author = "Wikibooks Contributors",
            category = "Java",
            categoryColor = ContextCompat.getColor(context, R.color.cat_java),
            description = "A comprehensive collaborative Java textbook. Covers beginner to advanced topics including concurrency, networking, and GUI.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780596009205-L.jpg",
            pdfUrl = "https://en.wikibooks.org/wiki/Java_Programming",
            rating = 4.4f, pages = 500, year = 2021, fileSize = "6 MB",
            tags = listOf("Free", "Community", "Comprehensive")
        ),
        Book(
            id = 37,
            title = "Spring Boot Reference Documentation",
            author = "Spring Team — VMware",
            category = "Java",
            categoryColor = ContextCompat.getColor(context, R.color.cat_java),
            description = "The official Spring Boot reference guide. Covers auto-configuration, embedded servers, production features, and testing.",
            coverUrl = "https://spring.io/images/spring-logo-9146a4d3298760c2e7e49595184e1975.svg",
            pdfUrl = "https://docs.spring.io/spring-boot/docs/current/reference/pdf/spring-boot-reference.pdf",
            rating = 4.8f, pages = 900, year = 2023, fileSize = "12 MB",
            tags = listOf("Spring Boot", "Official", "Free")
        ),

        // ===== DSA (6 books) =====
        Book(
            id = 38,
            title = "Algorithms — Jeff Erickson",
            author = "Jeff Erickson",
            category = "DSA",
            categoryColor = ContextCompat.getColor(context, R.color.cat_dsa),
            description = "A free algorithms textbook used at UIUC. Covers recursion, sorting, graph algorithms, dynamic programming, and NP-completeness.",
            coverUrl = "https://jeffe.cs.illinois.edu/teaching/algorithms/book/00-front.png",
            pdfUrl = "https://jeffe.cs.illinois.edu/teaching/algorithms/book/algorithms.pdf",
            rating = 4.8f, pages = 472, year = 2019, fileSize = "5 MB",
            tags = listOf("Free", "University", "Comprehensive")
        ),
        Book(
            id = 39,
            title = "Competitive Programmer's Handbook",
            author = "Antti Laaksonen",
            category = "DSA",
            categoryColor = ContextCompat.getColor(context, R.color.cat_dsa),
            description = "A modern guide to competitive programming. Covers all essential algorithms and data structures for programming contests.",
            coverUrl = "https://cses.fi/book/cover.png",
            pdfUrl = "https://cses.fi/book/book.pdf",
            rating = 4.9f, pages = 296, year = 2018, fileSize = "3 MB",
            tags = listOf("Competitive", "Free", "Advanced")
        ),
        Book(
            id = 40,
            title = "Open Data Structures",
            author = "Pat Morin",
            category = "DSA",
            categoryColor = ContextCompat.getColor(context, R.color.cat_dsa),
            description = "A free data structures textbook. Covers arrays, linked lists, skiplists, hash tables, binary trees, heaps, and graphs.",
            coverUrl = "https://opendatastructures.org/ods-python/ods-python-cover.png",
            pdfUrl = "https://opendatastructures.org/ods-cpp.pdf",
            rating = 4.7f, pages = 336, year = 2013, fileSize = "4 MB",
            tags = listOf("Free", "Academic", "All Languages")
        ),
        Book(
            id = 41,
            title = "Discrete Mathematics — An Open Introduction",
            author = "Oscar Levin",
            category = "DSA",
            categoryColor = ContextCompat.getColor(context, R.color.cat_dsa),
            description = "A free, open-source discrete mathematics textbook. Covers logic, proofs, set theory, combinatorics, graph theory, and recurrence.",
            coverUrl = "https://discrete.openmathbooks.org/static/images/cover.jpg",
            pdfUrl = "https://discrete.openmathbooks.org/pdfs/dmoi3-tablet.pdf",
            rating = 4.6f, pages = 346, year = 2021, fileSize = "4 MB",
            tags = listOf("Math", "Free", "University")
        ),
        Book(
            id = 42,
            title = "Think Data Structures",
            author = "Allen B. Downey",
            category = "DSA",
            categoryColor = ContextCompat.getColor(context, R.color.cat_dsa),
            description = "Algorithms and Information Retrieval in Java. Learn data structures by building a search engine from scratch.",
            coverUrl = "https://greenteapress.com/wp/wp-content/uploads/2016/09/thinkdast_medium.jpg",
            pdfUrl = "https://greenteapress.com/thinkdast/thinkdast.pdf",
            rating = 4.5f, pages = 174, year = 2017, fileSize = "2 MB",
            tags = listOf("Free", "Java", "Practical")
        ),
        Book(
            id = 43,
            title = "Problem Solving with Algorithms and Data Structures",
            author = "Brad Miller & David Ranum",
            category = "DSA",
            categoryColor = ContextCompat.getColor(context, R.color.cat_dsa),
            description = "An interactive textbook covering algorithms and data structures using Python. Includes visualizations and self-check questions.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781590282571-L.jpg",
            pdfUrl = "https://runestone.academy/ns/books/published/pythonds/index.html",
            rating = 4.7f, pages = 400, year = 2013, fileSize = "5 MB",
            tags = listOf("Python", "Interactive", "Free")
        ),

        // ===== WEB & OTHER (7 books) =====
        Book(
            id = 44,
            title = "You Don't Know JS (Book Series)",
            author = "Kyle Simpson",
            category = "Web",
            categoryColor = ContextCompat.getColor(context, R.color.cat_web),
            description = "A deep dive series on JavaScript. Covers scope, closures, this, objects, prototypes, types, and async programming.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781491924464-L.jpg",
            pdfUrl = "https://github.com/getify/You-Dont-Know-JS",
            rating = 4.9f, pages = 278, year = 2015, fileSize = "3 MB",
            tags = listOf("JavaScript", "Free", "GitHub")
        ),
        Book(
            id = 45,
            title = "Pro Git 2nd Edition",
            author = "Scott Chacon & Ben Straub",
            category = "Web",
            categoryColor = ContextCompat.getColor(context, R.color.cat_web),
            description = "The official Git book. Everything you need to know about Git, from basic commands to advanced internals. Free official resource.",
            coverUrl = "https://git-scm.com/images/progit2.png",
            pdfUrl = "https://github.com/progit/progit2/releases/download/2.1.406/progit.pdf",
            rating = 4.8f, pages = 456, year = 2022, fileSize = "10 MB",
            tags = listOf("Git", "Free", "Official")
        ),
        Book(
            id = 46,
            title = "The Linux Command Line 2nd Edition",
            author = "William Shotts",
            category = "Web",
            categoryColor = ContextCompat.getColor(context, R.color.cat_web),
            description = "A complete introduction to the Linux command line. Free official PDF available from the author's website.",
            coverUrl = "https://linuxcommand.org/images/lcl2_front_new.jpg",
            pdfUrl = "https://sourceforge.net/projects/linuxcommand/files/TLCL/19.01/TLCL-19.01.pdf/download",
            rating = 4.8f, pages = 504, year = 2019, fileSize = "6 MB",
            tags = listOf("Linux", "Free", "Shell")
        ),
        Book(
            id = 47,
            title = "Structure and Interpretation of Computer Programs",
            author = "Harold Abelson & Gerald Jay Sussman",
            category = "Web",
            categoryColor = ContextCompat.getColor(context, R.color.cat_web),
            description = "The legendary MIT SICP textbook. Fundamental principles of computer programming. Free official MIT Press edition.",
            coverUrl = "https://mitpress.mit.edu/wp-content/uploads/2022/09/sicp.jpg",
            pdfUrl = "https://web.mit.edu/6.001/6.037/sicp.pdf",
            rating = 4.9f, pages = 657, year = 1996, fileSize = "4 MB",
            tags = listOf("Classic", "MIT", "Free")
        ),
        Book(
            id = 48,
            title = "The Art of Unix Programming",
            author = "Eric S. Raymond",
            category = "Web",
            categoryColor = ContextCompat.getColor(context, R.color.cat_web),
            description = "Design philosophy and best practices of Unix programming. Learn modularity, composition, and the Unix way of software.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780131429017-L.jpg",
            pdfUrl = "http://www.catb.org/~esr/writings/taoup/html/",
            rating = 4.7f, pages = 560, year = 2003, fileSize = "3 MB",
            tags = listOf("Unix", "Free", "Classic")
        ),
        Book(
            id = 49,
            title = "Deep Learning Book",
            author = "Goodfellow, Bengio & Courville",
            category = "Web",
            categoryColor = ContextCompat.getColor(context, R.color.cat_web),
            description = "The MIT Press deep learning textbook — free official HTML version. Covers neural networks, CNNs, RNNs, and optimization.",
            coverUrl = "https://www.deeplearningbook.org/contents/rules_of_thumb/2x/depth_vs_width.png",
            pdfUrl = "https://www.deeplearningbook.org/",
            rating = 4.7f, pages = 800, year = 2016, fileSize = "12 MB",
            tags = listOf("AI", "MIT", "Free")
        ),
        Book(
            id = 50,
            title = "Computer Networks: Principles, Protocols and Practice",
            author = "Olivier Bonaventure",
            category = "Web",
            categoryColor = ContextCompat.getColor(context, R.color.cat_web),
            description = "A free networking textbook covering all layers of the network stack. Used in universities worldwide. CC licensed.",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780133594201-L.jpg",
            pdfUrl = "https://beta.computer-networking.info/syllabus/default/principles/index.html",
            rating = 4.6f, pages = 490, year = 2020, fileSize = "5 MB",
            tags = listOf("Networking", "Free", "University")
        )
    )

    fun getFeaturedBooks(context: Context): List<Book> =
        getAllBooks(context).filter { it.rating >= 4.8f }.take(5)

    fun getTrendingBooks(context: Context): List<Book> =
        getAllBooks(context).sortedByDescending { it.rating }.take(10)

    fun getBooksByCategory(context: Context, category: String): List<Book> =
        getAllBooks(context).filter { it.category == category }

    fun searchBooks(context: Context, query: String): List<Book> =
        getAllBooks(context).filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.author.contains(query, ignoreCase = true) ||
                    it.category.contains(query, ignoreCase = true) ||
                    it.tags.any { tag -> tag.contains(query, ignoreCase = true) }
        }

    fun getCategories(context: Context): List<Category> = listOf(
        Category(1, "Python", "🐍", ContextCompat.getColor(context, R.color.cat_python),
            getAllBooks(context).count { it.category == "Python" }),
        Category(2, "C++", "⚡", ContextCompat.getColor(context, R.color.cat_cpp),
            getAllBooks(context).count { it.category == "C++" }),
        Category(3, "Kotlin", "🎯", ContextCompat.getColor(context, R.color.cat_kotlin),
            getAllBooks(context).count { it.category == "Kotlin" }),
        Category(4, "SQL", "🗄️", ContextCompat.getColor(context, R.color.cat_sql),
            getAllBooks(context).count { it.category == "SQL" }),
        Category(5, "Android", "📱", ContextCompat.getColor(context, R.color.cat_android),
            getAllBooks(context).count { it.category == "Android" }),
        Category(6, "Java", "☕", ContextCompat.getColor(context, R.color.cat_java),
            getAllBooks(context).count { it.category == "Java" }),
        Category(7, "DSA", "🔢", ContextCompat.getColor(context, R.color.cat_dsa),
            getAllBooks(context).count { it.category == "DSA" }),
        Category(8, "Web & More", "🌐", ContextCompat.getColor(context, R.color.cat_web),
            getAllBooks(context).count { it.category == "Web" })
    )
}