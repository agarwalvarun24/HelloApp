public class UC7 {

    public static void main(String[] args) {

        // If no names provided, print default greeting
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // String.join() joins all names with ", " delimiter in one clean line
        // No loop, no StringBuilder, no substring trimming needed
        String names = String.join(", ", args);

        // Print final greeting
        System.out.println("Hello, " + names + "!");
    }
}

Step 3 — Compile and Run:
Compile:
bashjavac HelloStringJoin.java
Test 1 — No argument (default):
bashjava HelloStringJoin
Hello, World!
Test 2 — Single name:
bashjava HelloStringJoin Alice
Hello, Alice!
Test 3 — Multiple names:
bashjava HelloStringJoin Alice Bob Charlie
Hello, Alice, Bob, Charlie!

Step 4 — Add to Git and commit:
bashgit add HelloStringJoin.java
git commit -m "feat(UC7): Add HelloStringJoin - String.join() to concatenate multiple names"

Step 5 — Merge into dev:
bashgit checkout dev
git merge --no-ff feature/UC7-string-join -m "merge: UC7 feature/UC7-string-join into dev"

Step 6 — Push to GitHub:
bashgit push origin feature/UC7-string-join
git push origin dev

Key Concept Used — String.join():
javaString names = String.join(", ", args);
PartMeaning", "The delimiter placed between each nameargsThe array of names to joinNo trailing delimiterjoin() handles it automatically
UC6 vs UC7 — Side by Side:
UC6 substring()UC7 String.join()ApproachStringBuilder + loop + trimOne single lineLines of code~5 lines1 lineTrailing delimiter fixManual substring()AutomaticOutputHello, Alice, Bob, Charlie!Hello, Alice, Bob, Charlie!
String.join() is the cleanest and most modern way to join strings in Java — no loop, no manual trimming, just one line does it all. 🚀Sonnet 4.6