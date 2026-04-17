package Project;

/**
 * TestRunner
 *
 * A simple command-line test class for Milestone 1.
 * Run this from the terminal to verify that AIModel, PersonalPlan,
 * and ProPlan all behave correctly.
 *
 * Compile : javac *.java
 * Run     : java TestRunner
 *
 * @version 1.0
 */
public class TestRunner {

    public static void main(String[] args) {

        // ── Test 1: AIModel base class ──────────────────────────────────────
        System.out.println("========================================");
        System.out.println("TEST 1 — AIModel base class");
        System.out.println("========================================");
        AIModel base = new AIModel("Gemini-Base", 150.0, 7, "32K");
        System.out.println(base.display());

        // ── Test 2: PersonalPlan — valid quota ──────────────────────────────
        System.out.println("\n========================================");
        System.out.println("TEST 2 — PersonalPlan (valid quota)");
        System.out.println("========================================");
        PersonalPlan personal = new PersonalPlan("Claude-Personal", 200.0, 13, "100K", 500);
        System.out.println(personal.display());

        // ── Test 3: PersonalPlan — negative quota rejected ──────────────────
        System.out.println("\n========================================");
        System.out.println("TEST 3 — PersonalPlan (negative quota rejected)");
        System.out.println("========================================");
        personal.setMonthlyQuota(-10);
        System.out.println("Quota after rejected set: " + personal.getMonthlyQuota());

        // Valid update
        personal.setMonthlyQuota(300);
        System.out.println("Quota after valid set   : " + personal.getMonthlyQuota());

        // ── Test 4: ProPlan — add and remove team members ───────────────────
        System.out.println("\n========================================");
        System.out.println("TEST 4 — ProPlan (slot management)");
        System.out.println("========================================");
        ProPlan pro = new ProPlan("GPT-Pro", 500.0, 70, "128K", 3);
        System.out.println(pro.display());

        System.out.println();
        pro.addTeamMember("Sita");
        pro.addTeamMember("Ram");
        pro.addTeamMember("Hari");
        pro.addTeamMember("Gita"); // should fail — no slots left
        System.out.println(pro.display());

        System.out.println();
        pro.removeTeamMember("Ram");
        System.out.println(pro.display());

        // ── Test 5: Polymorphism — display() override ───────────────────────
        System.out.println("\n========================================");
        System.out.println("TEST 5 — Polymorphic display() calls");
        System.out.println("========================================");
        AIModel[] models = { base, personal, pro };
        for (int i = 0; i < models.length; i++) {
            System.out.println("--- Object " + i + " ---");
            System.out.println(models[i].display());
            System.out.println();
        }
    }
}