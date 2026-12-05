<h1 align="center">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=%E2%97%86+CSPath%3A+Computer+Science+Internship+Matching+and+Skill+Development+System&center=true&width=1000&height=80&color=89CFF0&size=22&pause=1000">
</h1>

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Project+Description&left=true&width=500&height=60&color=F8A1C4&size=26&pause=1000">
</h2>

CSPath is a Java-based Android application that helps Computer Science students find internships that fits their skills and qualifications. The system compares a student's profile against available internship positions, calculates a compatibility score, identifies matched and missing skills and recommends a personalized learning roadmap using resources from roadmap.sh

The app has two modes:

| Mode | Who it is for | What happens |
|------|---------------|--------------|
| **Internship Discovery** | Students who do not yet know what position they want | The system analyzes the student's profile and recommends the top internships, which is separated into **eligible** and **ineligible** results |
| **Internship Matching** | Students who already have a specific internship in mind | The student selects a position from the list and the system compares the profile against that position's requirements |

In both modes, the student can view a Personalized Learning Roadmap containing a career roadmap and skill roadmaps for each missing skill.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Problem+Being+Addressed&left=true&width=650&height=60&color=FFD966&size=26&pause=1000">
</h2>

Many Computer Science students struggle to find even one internship that matches their current technical skills, qualifications and interests. They also find it hard to tell which skills they lack for the internships they want, which leads to an unclear career direction.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Project+Objectives&left=true&width=500&height=60&color=A8E6A3&size=26&pause=1000">
</h2>

- Match students with suitable internships based on skills, year level, and available duration.
- Compute a compatibility score for each internship.
- Identify the skills a student already has and the skills they are missing.
- Check whether a student meets an internship's minimum requirements.
- Recommend a learning map, career and skill roadmaps, to close skill gaps.
- Apply Object-Oriented Programming principles in a well-structured Java system.
- Support SDG 4: Quality Education by guiding students toward the skills they need.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Target+Users&left=true&width=500&height=60&color=F8A1C4&size=26&pause=1000">
</h2>

- Computer Science students looking for internships.
- Students who are unsure which internship or career path suits them.
- Students who already have a target internship and want to know how ready they are.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Main+Features&left=true&width=500&height=60&color=FFD966&size=26&pause=1000">
</h2>

**Student Profile Input** 
- Year level (1 - 4), available months (1 - 6), skills, and career interests
- Year level and available months are chosen from dropdown menus
- Skills and interests are picked from searchable chip lists to avoid duplicate and misspelled entries
- Input validation requires at least one skill and at least one career interest before continuing
- **Optional CV upload:** upload a PDF resume and the app extracts the student's year level and skills, then prefills the profile form so the student can review and confirm before continuing

**Internship Discovery Mode**
- Ranks internships by compatibility score
- Shows the eligible internships under **Recommended**
- Shows ineligible internships under **Other Opportunities** along with their eligibility issues
- Displays required, matched and missing skills per internship

**Internship Matching Mode**
- Lists all available internships so the student can pick one, with a search box to find roles, companies, or skills
- Filters by maximum year level and duration, and sorts by title or shortest duration
- Compares the student's profile against the selected internship
- Displays an animated compatibility score ring, eligibility, matched skills, and missing skills

**Personalized Learning Map for Both Modes**

This is shown directly on the results screens under "Your learning path".
- Career roadmap based on the target internship
- Skill roadmaps for each missing skill
- Duplicate roadmap links are removed
- Roadmaps open in the browser from roadmap.sh

**Availability Warning**
- If the student's available months are fewer than the internship's duration, a warning is shown instead of blocking the student
- The student can still view the result and decide whether to confirm flexible arrangements with the internship provider

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=How+the+Compatibility+Score+Works&left=true&width=850&height=60&color=A8E6A3&size=26&pause=1000">
</h2>

Each internship lists required skills and related interests, and the score is a weighted average.

```
score = (matched skills / required skills) x 70%
      + (matched interests / related interests) x 30%
```

The result is shown as a percentage from 0 to 100. Eligibility and availability are checked separately:
 
- **Eligibility:** A student is eligible for an internship when the student's year level is at least the internship's minimum year level
- **Availability:** If the student's available months are fewer than the internship's duration, an availability warning is shown, but the student is still eligible

Ineligible internships are still scored and shown, along with the reason/s the students is ineligible, and internships with a score of 0% are not shown.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Available+Internships&left=true&width=600&height=60&color=F8A1C4&size=26&pause=1000">
</h2>

The system currently includes 40 sample internship positions across software development, mobile development, data, AI, cybersecurity and infrastructure, testing, design, embedded systems, and IT support. Examples include Software Development, Frontend Developer, Data Science, Machine Learning, Cybersecurity, DevOps Engineering, UI/UX Design, and Technical Support Analyst internships. The company names and details are sample data.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Technologies+Used&left=true&width=600&height=60&color=FFD966&size=26&pause=1000">
</h2>
- **Language:** Java
- **Platform:** Android minSdk 24
- **Interface:** Android XML layouts with Material Components, ConstraintLayout, RecyclerView-style adapters, and custom views `ScoreRingView`, `DropdownSpinner`
- **Data Structure:** ArrayList, HashMap, HashSet, LinkedHashSet
- **Java features:** Abstract classes, generics, method overloading, lambda expressions, regular expressions, `Comparator` sorting, defensive copying
- **External Learning Resources:**
    - [roadmap.sh](https://roadmap.sh) for learning roadmaps
    - [PdfBox-Android](https://github.com/TomRoush/PdfBox-Android) (`com.tom-roush:pdfbox-android`) for testing text from PDF resumes
    - ViewPager 2 and Material Components (Android X)
- **Tools:** Android Studio, Gradle, Git and GitHub

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Team+Members+and+Roles&left=true&width=700&height=60&color=A8E6A3&size=26&pause=1000">
</h2>

| Name | Role |
|------|------|
Liam Keiji Buendia | Programmer I, Documentation II
Lyzette Jamias | UI/UX I, Programmer II
Kassandra Silagan | Documentation I, UI/UX II

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=OOP+Concepts+Demonstrated&left=true&width=750&height=60&color=F8A1C4&size=26&pause=1000">
</h2>

**Encapsulation** - The model classes `Student`, `Internship`, `MatchResult`, `InternshipMatchResult`, and `Roadmap` use private fields, constructors, and getters/setters for controlled access. Lists are defensively copied on the way in and out so outside code cannot change an object's internal state, and `Roadmap` is immutable as all fields are `final`.

**Abstraction** - `MatchingMode<R>` is an abstract generic class that defines the essential behavior shared by both modes, `execute(Student)`. 

**Inheritance** - `DiscoveryMode` and `InternshipMatchingMode` both extend `MatchingMode`, therefore reusing its common contract while supplying their own behavior. `ScoreRingView` and `DropdownSpinner` also extend Android's `View` and `AppCompatSpinner` to create custom components.

**Polymorphism** - `DiscoveryMode` and `InternshipMatchingMode` each override the abstract `execute(Student)` method inherited from `MatchingMode`, making the same operation behave differently depending on the mode. `Discovery` returns a ranked list of eligible and ineligible results while Matching returns a single detailed comparison for one selected internship, and both are needed because the two modes evaluate a student in different takeaways.

**Supporting design choices**
- **Composition** - A `MatchResult` contains an `Internship` and an `InternshipMatchResult` holds lists of `MatchResult` objects.
- **Separation of concerns** - Each service class has one job, such as skill matching, interest matching, scoring, eligibility, availability warnings, ranking, and learning map recommendations.
- **Repository pattern** - `InternshipRepository` and `RoadmapRepository` keep data separate from logic.
- **Method overloading** - `LearningMapService` accepts either a `MatchResult` or raw values, such as a list of missing skills.
- **Exception handling and validation** - Models throw `IllegalArgumentException` for invalid data and the app handles `NumberFormatException`, `IOException`, and missing internships. The profile form validates all input before continuing.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Project+Structure&left=true&width=600&height=60&color=FFD966&size=26&pause=1000">
</h2>

```
app/src/main/java/com/example/cs_path_draft/
├── models/                                Student, Internship, MatchResult, InternshipMatchResult, Roadmap
├── services/                             Matching, scoring, eligibility, availability warning, ranking, and learning map logic
├── repositories/                          InternshipRepository, RoadmapRepository
├── modes/                                 MatchingMode (abstract), DiscoveryMode, InternshipMatchingMode
├── cv/                                    CvTextExtractor (PDF text), CvParser (name, year level, skills)
├── ScoreRingView, DropdownSpinner         Custom UI components
├── *Activity.java                         Android screens (main menu, profile, selection, and results with learning map)

testing/Main.java                          Early console prototype to test the matching logic, not part of the Android build
```

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Instructions+for+Running+the+Program&left=true&width=900&height=60&color=A8E6A3&size=26&pause=1000">
</h2>

**Requirements**
- A recent version of [Android Studio](https://developer.android.com/studio) that supports the Android Gradle Plugin version listed in `gradle/libs.versions.toml`
- An internet connection to open the roadmap.sh links

1. Clone or download this repository. Extract it first if you downloaded a ZIP.

```
https://github.com/LyzetteJamias/CSPath.git
```

2. Open Android Studio and select **File > Open**, then choose the project folder.
3. Wait for Gradle to finish syncing.
4. Start an emulator. Select **Tools > Device Manager**.
5. Select **Pair Devices Using Wi-Fi** and turn on **Developer Options** if using a mobile phone.
6. Turn on **Wireless Debugging** and choose whether to pair by QR code or pairing code.
7. Scan the QR code or input the pairing code in Android Studio.
8. Click **Run ▶** or press `Shift + F10`.

**Using the app**
1. On the main screen, choose **Discover internships** or **Check compatibility**.
2. Enter your profile manually or upload a PDF resume to prefill the fields.
3. If entering manually, select your year level and available months in the dropdowns, then search and select your skills and career interests.
4. Review your selection.
5. Submit.
6. **Discover Internships**: Browse the Recommended and Other opportunities results. **Check Compatibility**: Pick an internship and view how you compare.
7. Scroll to **Your learning map** on the results screen to open your career roadmap and skill roadmaps.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Sample+Screenshots&left=true&width=600&height=60&color=F8A1C4&size=26&pause=1000">
</h2>

**Main Menu and Student Profile**

<table><tr><td align="center" width="25%"><img src="screenshots/home.png" width="200"><br><sub>Main menu</sub></td><td align="center" width="25%"><img src="screenshots/details.png" width="200"><br><sub>Profile details and CV import</sub></td><td align="center" width="25%"><img src="screenshots/select_skills.png" width="200"><br><sub>Skill selection</sub></td><td align="center" width="25%"><img src="screenshots/select_interests.png" width="200"><br><sub>Career interest selection</sub></td></tr></table>

**Internship Discovery**

<table><tr><td align="center" width="25%"><img src="screenshots/discovery_match_one.png" width="200"><br><sub>Recommended internship</sub></td><td align="center" width="25%"><img src="screenshots/discovery_match_one(1).png" width="200"><br><sub>Availability warning and learning path</sub></td><td align="center" width="25%"><img src="screenshots/discovery_match_one_roadmap.png" width="200"><br><sub>Roadmap opened on roadmap.sh</sub></td></tr></table>
<table><tr><td align="center" width="25%"><img src="screenshots/discovery_ineligible_one.png" width="200"><br><sub>Other opportunities (ineligible)</sub></td><td align="center" width="25%"><img src="screenshots/discovery_ineligible_one(1).png" width="200"><br><sub>Skills to develop for an ineligible role</sub></td></tr></table>

**Internship Matching**

<table><tr><td align="center" width="25%"><img src="screenshots/match_choose.png" width="200"><br><sub>Choose an internship</sub></td><td align="center" width="25%"><img src="screenshots/match_result.png" width="200"><br><sub>Compatibility report</sub></td><td align="center" width="25%"><img src="screenshots/match_result(1).png" width="200"><br><sub>Role overview and skills</sub></td><td align="center" width="25%"><img src="screenshots/match_result(2).png" width="200"><br><sub>Learning path</sub></td></tr></table>

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Known+Limitations&left=true&width=600&height=60&color=FFD966&size=26&pause=1000">
</h2>

- Internship and roadmap data are stored in the app's code, so changing them requires editing the source code and rebuilding.
- The 40 internships are sample data, not live listings from real companies.
- All required skills are weighted equally, and skill level or proficiency is not considered.
- Internships with a 0% score are hidden from the results.
- Profiles and results are not saved as they are lost when the app is closed.
- Opening roadmaps requires an internet connection.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Future+Improvements&left=true&width=600&height=60&color=A8E6A3&size=26&pause=1000">
</h2>

- Store internships in a database or online service so listings can be updated without changing the code.
- Save student profiles and past results on the device.
- Track learning progress by marking roadmap topics as completed.
- Add real internship listings from partner companies or job boards.
- Add more automated tests for the scoring and eligibility services.

<h2 align="left">
  <img src="https://readme-typing-svg.herokuapp.com/?lines=Project+Contributors&left=true&width=650&height=60&color=F8A1C4&size=26&pause=1000">
</h2>
<p> 
  <strong>Authors:</strong>
  <a href="https://github.com/yambaby">Liam Keiji Buendia</a>   |
  <a href="https://github.com/LyzetteJamias">Lyzette Jamias</a>  |
  <a href="https://github.com/shingibangibboongbboongbangi">Kassandra Silagan</a>
</p>
