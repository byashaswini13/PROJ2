import java.util.*;

// Subject class
class Subject {
    String name;
    String teacher;
    String room;

    Subject(String name, String teacher, String room) {
        this.name = name;
        this.teacher = teacher;
        this.room = room;
    }
}

public class SmartTimetable {

    static List<Subject> subjects = new ArrayList<>();
    static String[] slots = {"Slot1", "Slot2", "Slot3", "Slot4"};
    static Subject[] timetable = new Subject[slots.length];

    // ✔ Updated: No unnecessary restriction
    static boolean isSafe(Subject subject, int slot) {
        // Since only one subject per slot → always safe
        return timetable[slot] == null;
    }

    // ✔ Assign slot
    static void assignSlot(int slot, Subject subject) {
        timetable[slot] = subject;
    }

    // ✔ Backtracking
    static boolean backtrack(int index) {
        if (index == subjects.size()) {
            return true;
        }

        Subject current = subjects.get(index);

        for (int i = 0; i < slots.length; i++) {
            if (isSafe(current, i)) {
                assignSlot(i, current);

                if (backtrack(index + 1)) {
                    return true;
                }

                // Undo
                timetable[i] = null;
            }
        }
        return false;
    }

    // ✔ Generate timetable
    static void generateTimetable() {
        if (backtrack(0)) {
            System.out.println("✅ Valid Timetable Generated:\n");

            for (int i = 0; i < slots.length; i++) {
                Subject s = timetable[i];
                System.out.println(slots[i] + " -> " + s.name +
                        " | Teacher: " + s.teacher +
                        " | Room: " + s.room);
            }
        } else {
            System.out.println("❌ No valid timetable possible.");
        }
    }

    public static void main(String[] args) {

        // ✔ You can now reuse teachers and rooms
        subjects.add(new Subject("Math", "A", "R1"));
        subjects.add(new Subject("Physics", "B", "R2"
         
        ));
        subjects.add(new Subject("Chemistry", "A", "R3")); // same teacher OK
        subjects.add(new Subject("Biology", "C", "R1"));   // same room OK

        generateTimetable();
    }
}