package SortingExercise;

public class StudentSorterSTUDENTSIDE {

    /*
     * Student Side (Exercise):
     *
     * Goal:
     * You will implement Insertion Sort for an array of Student objects.
     * The same method should be able to sort in two different ways:
     *   - byGrade = true  -> sort by grade (ascending)
     *   - byGrade = false -> sort by studentId (ascending)
     *
     * What you need to do:
     * 1) Complete the insertion sort logic inside the loop.
     * 2) Use the byGrade flag to decide which field to compare.
     *
     * Important note about stability:
     * When sorting by grade, we want a STABLE sort.
     * That means if two students have the same grade, their relative order
     * (who appeared first in the original list) should stay the same.
     * To keep it stable, only shift when the left student's grade is STRICTLY greater:
     *     students[j].grade > key.grade
     * Do NOT use >=, because that would move equal-grade students and break stability.
     */


    public static void insertionSortStudent(Student[] students, boolean byGrade) {
        //TODO EXERCİSE-1
        for (int i = 1; i < students.length; i++) {
            Student key = students[i];
            int j = i - 1;


            if (byGrade) {
                while (j >= 0 && students[j].grade > key.grade) {
                    students[j + 1] = students[j];
                    j--;
                }
            } else {
                while (j >= 0 && students[j].studentId > key.studentId) {
                    students[j + 1] = students[j];
                    j--;
                }
            }


            students[j + 1] = key;
        }



        }

    //EXERCISE-2-
    // Binary Insertion Sort:
    // - Find insert position using binary search on the sorted left part [0..i-1]
    // - Shift elements to make room
    // - Insert key
    //
    // byGrade = true  -> sort by grade (ascending, stable)
    // byGrade = false -> sort by studentId (ascending)
    /* DELETE FOR EXERCISE-2-
    public static void binaryInsertionSortStudent(Student[] students, boolean byGrade) {

    // Step 1: start from the second element


        // Step 2: store the current student


        // Step 3: decide key (grade or studentId)


    // Step 4: find insertion position in [0..i-1]
    int pos = binarySearchInsertPos(students, key, 0, i - 1, byGrade);

    // Step 5: shift elements to make room


    // Step 6: insert the student


   }

// Returns insertion index in sorted range [left..right].
    // This version is STABLE: it returns the position AFTER the last equal element (upper bound).
    private static int binarySearchInsertPos(Student[] a, int key, int left, int right, boolean byGrade) {
        //TODO
    }
    DELETE FOR EXERCISE-2- */
    public static void binaryInsertionSortStudent(Student[] students, boolean byGrade) {

        // Step 1: start from the second element
        for (int i = 1; i < students.length; i++) {

            // Step 2: store the current student
            Student keyStudent = students[i];

            // Step 3: decide key (grade or studentId)
           int key = byGrade ? students[i].grade : students[i].studentId;

            // Step 4: find insertion position in [0..i-1]
            int pos = binarySearchInsertPos(students, key, 0, i - 1, byGrade);

            // Step 5: shift elements to make room
            for (int j = i; j > pos; j--) {
                students[j] = students[j - 1];
            }

            // Step 6: insert the student
            students[pos] = keyStudent;
        }
    }

}



