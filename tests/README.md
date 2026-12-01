# FreshmanFit test cases

Run these from the repository root after compiling the app.

| Case | Inputs in order | Expected result |
| --- | --- | --- |
| Match both criteria | `2030`, `statistics` | One result: Amazon’s Business Intelligence Engineer Internship, with its application link. |
| No match | `2030`, `Economics` | `No internships match your graduation year and field.` |
| Invalid input | `abc`, `2030`, blank line, `Statistics` | The app asks again after the invalid year and blank field, then shows one match. |
| Missing CSV | Run `(cd build && java -cp . FreshmanFit)` | `Could not read data/internships.csv` |
