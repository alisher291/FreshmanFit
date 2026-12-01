# FreshmanFit

FreshmanFit is a Java terminal app that helps freshmen find internships in a small, curated dataset. Enter your graduation year and a field of interest to see matching listings and application links.

## Run it

You need a Java JDK. This project was developed with JDK 25 and uses no external libraries.

```bash
git clone https://github.com/alisher291/FreshmanFit.git
cd FreshmanFit
mkdir -p build
javac -d build src/FreshmanFit.java
java -cp build FreshmanFit
```
Windows: You can run the commands above as written in Git Bash. If you’re using Command Prompt, use mkdir build instead of mkdir -p build.


Run the app from the repository root so it can find `data/internships.csv`. Try `2030` and `Statistics` to see one matching listing. Field names are case-insensitive.

## CSV format

The file `data/internships.csv` starts with this header:

```csv
title,company,graduation_years,fields,application_url
```

Use one row per internship. Separate the five columns with commas, and use semicolons to list multiple years or fields within a column. The current reader does not support commas inside a column value. Check the original posting for current availability and full eligibility requirements.

See [test cases](tests/README.md) for sample inputs and expected results.

## Roadmap

- [x] Export search results to a file.
- [ ] Save selected internships to a favorites list.
- [ ] Sort matches by application deadline.
- [ ] Add filters for location and remote work.

To export, run `java -cp build FreshmanFit --export`.
The app saves matching listings to `freshmanfit-results.csv` in the project folder.
