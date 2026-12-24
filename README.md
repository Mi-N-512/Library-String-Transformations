<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="String Transformations: Provides word counting, title casing, vowel removal, Pig Latin, word reversal and hex conversion.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Provides word counting, title casing, vowel removal, Pig Latin, word reversal and hex conversion. It asks its questions in small pop-up windows and prints the answer to the console.

This is a revision exercise.

## See it in action

### CapsAndVowles

<p align="center">
  <img src="docs/images/demo-1.webp" width="640" alt="Animated walkthrough: one window and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/run1-step-01.png" width="360" alt="Input window asking &quot;Enter a string&quot; with &quot;The quick brown fox&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Enter a string” Sample answer: <code>The quick brown fox</code></td>
  </tr>
</table>

What it prints:

```text
The orginal string is: The quick brown fox
The string in first caps is: The Quick Brown Fox
The string in with vowels removed is: Th Qck Brwn Fx
```

### ChangeString

<p align="center">
  <img src="docs/images/demo-2.webp" width="622" alt="Animated walkthrough: 4 windows and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-01.png" width="360" alt="Input window asking &quot;Enter a string&quot; with &quot;The quick brown fox&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-02.png" width="360" alt="Input window asking &quot;Input a choice 1. Convert to upper case 2. Convert to lower case 3. Change to First Capslk 4. Exit&quot; with &quot;1&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Enter a string” Sample answer: <code>The quick brown fox</code></td>
    <td align="center"><b>Step 2.</b> It asks “Input a choice 1. Convert to upper case 2. Convert to lower case 3. Change to First Capslk 4. Exit” Sample answer: <code>1</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-03.png" width="360" alt="Input window asking &quot;Input a choice 1. Convert to upper case 2. Convert to lower case 3. Change to First Capslk 4. Exit&quot; with &quot;3&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-04.png" width="360" alt="Input window asking &quot;Input a choice 1. Convert to upper case 2. Convert to lower case 3. Change to First Capslk 4. Exit&quot; with &quot;4&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 3.</b> It asks “Input a choice 1. Convert to upper case 2. Convert to lower case 3. Change to First Capslk 4. Exit” Sample answer: <code>3</code></td>
    <td align="center"><b>Step 4.</b> It asks “Input a choice 1. Convert to upper case 2. Convert to lower case 3. Change to First Capslk 4. Exit” Sample answer: <code>4</code></td>
  </tr>
</table>

What it prints:

```text
The new string is: THE QUICK BROWN FOX
The new string is: The Quick Brown Fox
The new string is: The Quick Brown Fox
There are 4 words in the string
```

### TestReverse

<p align="center">
  <img src="docs/images/demo-3.webp" width="640" alt="Animated walkthrough: one window and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/run3-step-01.png" width="360" alt="Input window asking &quot;Enter a string&quot; with &quot;The quick brown fox&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Enter a string” Sample answer: <code>The quick brown fox</code></td>
  </tr>
</table>

What it prints:

```text
The string reversed is:  eht kciuq nworb xof
```

### TestStringToolS

<p align="center">
  <img src="docs/images/demo-4.webp" width="640" alt="Animated walkthrough: one window and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/run4-step-01.png" width="360" alt="Input window asking &quot;Enter a string&quot; with &quot;The quick brown fox&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Enter a string” Sample answer: <code>The quick brown fox</code></td>
  </tr>
</table>

What it prints:

```text
The number of words in the string is 4
The string in first caps is The Quick Brown Fox
The string with no vowels is th qck brwn fx
The string in pig latin is  hetay uickqay rownbay oxfay
The string has no punctuation is true
```

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Main features

- Provides word counting, title casing, vowel removal, Pig Latin, word reversal and hex conversion.
- Provides word counting, title casing, vowel transformation, pig Latin and character validation.
- Capitalizes word initials and removes non-initial vowels using shared StringToolsNS.
- Offers uppercase, lowercase and first-capital conversion and word count.
- Interactive consumer invokes StringToolsNS.reverseWords and prints transformed text.
- Interactive consumer demonstrates all five StringToolS static operations.

## Build and run

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

Declared dependencies: Local Myclasses/src/myClasses/StringToolsNS.java is present; include shared source or portable sibling build linkage.; Local Myclasses/src/myClasses/StringToolsNS.java is present; include shared source or portable sibling build linkage.; Sibling Myclasses source providing myClasses.StringToolsNS; Sibling StringToolS library source.

```text
ant compile
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" teststringtools.TestStringToolS
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `teststringtools.TestStringToolS`
- `testreverse.TestReverse`
- `changestring.ChangeString`
- `capsandvowles.CapsAndVowles`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Known limitations

- No main; transformations normalize case and spacing; compare related StringToolS before publishing.
- Constructor throws unsupported operation; removeVowels retains initial vowels; pig Latin strips punctuation and changes whitespace.
- Helper preserves vowels at word starts; this is not removal of every vowel. Machine-specific shared-source reference must be replaced.
- Requires Myclasses; helper retains initial string, so transformations are not consistently chained.
- Depends on sibling Myclasses; belongs with that library, not independent repository.
- Belongs with StringToolS library; local project dependency path must be replaced.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`components/` retains related source projects and their original build files; the root Ant build compiles their shared sources together. APIs and alternative entrypoints are retained without merging their algorithms.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. Related components and API variants are retained in this repository rather than split into duplicate repositories. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
