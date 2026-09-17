# Library-String-Transformations

Provides word counting, title casing, vowel removal, Pig Latin, word reversal and hex conversion.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Provides word counting, title casing, vowel removal, Pig Latin, word reversal and hex conversion.
- Provides word counting, title casing, vowel transformation, pig Latin and character validation.
- Capitalizes word initials and removes non-initial vowels using shared StringToolsNS.
- Offers uppercase, lowercase and first-capital conversion and word count.
- Interactive consumer invokes StringToolsNS.reverseWords and prints transformed text.
- Interactive consumer demonstrates all five StringToolS static operations.

## Stack and structure

Java SE; Java SE. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`components/` retains related source projects and their original build files; the root Ant build compiles their shared sources together. APIs and alternative entrypoints are retained without merging their algorithms.

## Prerequisites and commands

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

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

## Verification

Build passed. Interactive application flow was not exercised. 

## Known limitations

- No main; transformations normalize case and spacing; compare related StringToolS before publishing.
- Constructor throws unsupported operation; removeVowels retains initial vowels; pig Latin strips punctuation and changes whitespace.
- Helper preserves vowels at word starts; this is not removal of every vowel. Machine-specific shared-source reference must be replaced.
- Requires Myclasses; helper retains initial string, so transformations are not consistently chained.
- Depends on sibling Myclasses; belongs with that library, not independent repository.
- Belongs with StringToolS library; local project dependency path must be replaced.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. Related components and API variants are retained in this repository rather than split into duplicate repositories. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
