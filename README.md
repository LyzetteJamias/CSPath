<h1 align="center"> CSPath: Computer Science Internship Matching and Skill Development System</h1>

## Project Description

CSPath is a Java-based Android application that helps Computer Science students find internships that fits their skills and qualifications. The system compares a student's profile against available internship positions, calculates a compatibility score, identifies matched and missing skills and recommends a personalized learning roadmap using resources from roadmap.sh

The app has two modes:

| Mode | Who it is for | What happens |
|------|---------------|--------------|
| **Internship Discovery** | Students who do not yet know what position they want | The system analyzes the student's profile and recommends the top internships, which is separated into **eligible** and **ineligible** results |
| **Internship Matching** | Students who already have a specific internship in mind | The student selects a position from the list and the system compares the profile against that position's requirements |

In both modes, the student can view a Personalized Learning Roadmap containing a career roadmap and skill roadmaps for each missing skill.

## Problem being Addressed

Many Computer Science students struggle to find even one internship that matches their current technical skills, qualifications and interests. They also find it hard to tell which skills they lack for the internships they want, which leads to an unclear career direction.

## Project Objectives

- Match students with suitable internships based on skills, year level, and available duration.
- Compute a compatibility score for each internship.
- Identify the skills a student already has and the skills they are missing.
- Check whether a student meets an internship's miinimum requirements.
- Recommend a learniing map, career and skill roadmpas, to close skill gaps.
- Apply Object-Oriented Programming principles in a well-structured Java system.
- Support SDG 4: Quality Education by guiding students toward the skills they need.

## Target Users

- Computer Science students looking for internships.
- Students who are unsure which internship or career path suits them.
- Students who already have atarget internship and want to know how ready they are.

## Main Features

**Student Profile Input** 
- Name, year level (1 - 4), available months, skills, and interests
- Skills and interests are entered as comma-separated values
- Duplicate and empty entires are removed automatically
- Input validation for name, year level, skills, interests and available months (must be a positive number)
- **Optional CV upload:** upload a PDF resume and the app extracts the student's name, year level and skills, then prefills the profile form so the student can review and confirm before continuing

**Internship Discovery Mode**
- Ranks internships by compatibility score
- Shows the top 4 eligible scholarships
- Shows ineligible internships, up to 4, along with their eligibility issues
- Displays required, matched and missing skills per internship

**Internship Matching MOde**
- Lists all available internships so the student can pick one
- Compares the student's profile against the selected internship
- Displays compatibility score, eligibility, matched skills, and missing skills

**Personalized Learning Map for Both Modes**

This is shown directly on the results screens under "Your Learning Roadmap".
- Career roadmap based on the target internship
- Skill roadmaps for each missing skill
- Duplicate roadmap links are removed
- Roadmaps open in the browser from roadmap.sh

## How the Compatibility Score Works

Each internship lists required skills and related interests, and the score is a weighted average.

```
score = (matched skills / required skills) x 70%
      + (matched interests / related interests) x 30%
```

The result is shown as a percentage from 0 to 100. A student is eligible for an internship only if both following conditions are met:

- The student's year level is at least the internship's minimum level
- The student's available months are at least the internship's duration

Ineligible internships are still scored and shown, along with the reason/s the students is ineligible, and internships with a score of 0% are not shown.

## Available Internships

The system currently includes 15 sample internship positions, including Software Development, Frontend Developer, Backend Developer, Mobile App Developer, Data Analyst, Database Developer, Software QA Tester, Machine Learning, Cybersecurity, Game Developer, Cloud Computing, AI Development, Web Developer, and IT Support internships. The company names and details are sample data.

## Technologies Used
- **Language:** Java
- **Platform:** Android minSdk 24
- **Interface:** Android XML layouts with Material Components, ConstraintLayout, and RecyclerView-style adapters
- **Data Structure:** ArrayList, HashMap, HashSet, LinkedHashSet
- **Java features:** Abstract classes, generics, method overloading, lambda expressions, regular expressions, `Comparator` sorting, defensive copying
- **External Learning Resources:**
    - [roadmap.sh](https://roadmap.sh) for learning roadmaps
    - [PdfBox-Android](https://github.com/TomRoush/PdfBox-Android) (`com.tom-roush:pdfbox-android`) for testing text from PDF resumes
    - ViewPager 2 and Material Components (Android X)
- **Tools:** Android Studio, Gradle, Git and GitHub

## Team Members and Roles

| Name | Role |
|------|------|
Liam Keiji Buendia | Programmer I, Documentation II
Lyzette Jamias | UI/UX, Programmer II
Kassandra Silagan | Documentation I, UI/UX II

## OOP Concepts Demonstrated

**Encapsulation** - The model classes `Student`, `Internship`, `MatchResult`, `InternshipMatchResult`, and `Roadmap` use private fields, constructors, and getters/setters for controlled access. Lists are defensively copied on the way in and out so outside code cannot change an object's internal state, and `Roadmap` is imutable as all fields are `final`.

**Abstraction** - `MatchingMode<R>` is an abstract generic class that defines the essential behavior shared by both models, `execute(Studennt)`. 

**Inheritance** - `DiscoveryMode` and `InternshipMatchingMode` both extend `MatchingMode`, therefore reusing its common extract while supplying their own behavior.

**Polymorphism** - `DiscoveryMode` and `InternshipMatchingMode` each override the abstract `execute(Student)` method inherited from `MatchingMode`, making the same operation behave differently depending on the mode. `Discovery` returns a ranked list of eligible and ineligible results while Matching returns a single detailed comparison for one sselected internship, and both are needed because the two modes evaluate a student in different takeaways.

**Supproting design choices**
- **Composition** - A `MatchResult` contains an `Internship` and an `InternshipMatchResult` holds lists of `MatchResult` objects.
- **Separation of concerns** - Each service class has one job, such as skill matching, interest matching, scoring, eligibility, ranking, and learning map recommendations
- **Repository pattern** - `InternshipRepository` and `RoadmapRepository` keep data separate from logic.
- **Method overloading** - `LearningMapService` accepts either a `MatchResult` or raw values, such as a list of missing skills
- **Exception handling and validation** - Models throw `IllegalArgumentException` for invalid data and the app handles `NumberFormatException`, `IOException`, and missing internships. The profile form validates all input before continuing.

## Project Structure

```
app/src/main/java/com/example/cs_path_draft/
├── models/          Student, Internship, MatchResult, InternshipMatchResult, Roadmap
├── sservices/       Matching, scoring, eligibility, ranking, and learning map logic
├── repositories/    InternshipRepository, RoadmapRepository
├── modes/           MatchingMode (abstract), DiscoveryMode, InternshipMatchingMode
├── cv/              CvTextExtractor (PDF text), CvParser (name, year level, skills)
├── *Activity.java   Android screens (main menu, profile, selection, and results with learning map)

testing/Main.java    Early console prototype to test the matching logic, not part of the Android build
```

## Instructions for Running the Program

**Requirements**
- A recent version of [Android Studio](https://developer.android.com/studio) that supports the Android Gradle Plugin version listed in `gradle/libs.versions.toml`
- An internet connection to open the roadmap.sh links

1. Clone or download this repository. Extract it first if you downloaded a ZIP.

   ```
   https://github.com/LyzetteJamias/CSPath.git
   ```

3. Open Android Studio and select **File > Open**, then choose the project folder.
4. Wait for Gradle to finish syncing.
5. Start an emulator. Select **Tools > Device Manager**
6. Click **Run ▶** or press `Shift + F10`.

**Using the app**
1. On the main screen, choose **Internship Discovery** or **Internship Matching**.
2. Enter your profile manually or upload a PDF resume to prefill the fields.
3. If entering manually, select your Technical Skills, Career Interests and Duration in the drop down.
5. Review your name, year level, available months, skills, and interests.
6. Submit
7. **Internship Discovery**: Browse the eligible and ineligible results. **Internship Matching**: Pick an internship and view how you compare.
8. Scroll to **Your Learning Roadmap** on the results screen to open your career roadmap and skill roadmaps.

## Sample Screenshots

## Known Limitations

## Future Improvements

## Project Contributors
<p> 
  <strong>Authors:</strong>
  <a href="https://github.com/yambaby">Liam Keiji Buendia</a>   |
  <a href="https://github.com/LyzetteJamias">Lyzette Jamias</a>  |
  <a href="https://github.com/shingibangibboongbboongbangi">Kassandra Silagan</a>
</p>
