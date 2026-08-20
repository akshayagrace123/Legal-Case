package legalcase.main;

import java.util.*;

import legalcase.lawyer.Lawyer;
import legalcase.judge.Judge;
import legalcase.judge.Hearing;
import legalcase.judge.CasePriorityQueue;
import legalcase.client.Client;
import legalcase.util.SortingUtility;

class Case {

    String caseId;
    String caseTitle;

    Case(String caseId, String caseTitle) {
        this.caseId = caseId;
        this.caseTitle = caseTitle;
    }

    public String toString() {
        return caseId + " - " + caseTitle;
    }
}

public class MainApp {

    static LinkedList<Case> caseList = new LinkedList<>();
    static Queue<Case> caseQueue = new LinkedList<>();
    static Stack<String> undoStack = new Stack<>();

    static CasePriorityQueue priorityQueue = new CasePriorityQueue();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== LegalCase Management System =====");
            System.out.println("1. Register Case");
            System.out.println("2. View Cases");
            System.out.println("3. Schedule Next Case");
            System.out.println("4. Undo Last Action");
            System.out.println("5. Court Circular Queue Demo");
            System.out.println("6. Add Lawyer");
            System.out.println("7. Add Judge");
            System.out.println("8. Add Client");
            System.out.println("9. Schedule Hearing");
            System.out.println("10. Add Priority Case");
            System.out.println("11. Show Next Priority Case");
            System.out.println("12. Sort Case Numbers");
            System.out.println("13. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerCase(sc);
                    break;

                case 2:
                    viewCases();
                    break;

                case 3:
                    scheduleCase();
                    break;

                case 4:
                    undoAction();
                    break;

                case 5:
                    courtCircularQueue();
                    break;

                case 6:
                    addLawyer(sc);
                    break;

                case 7:
                    addJudge(sc);
                    break;

                case 8:
                    addClient(sc);
                    break;

                case 9:
                    scheduleHearing(sc);
                    break;

                case 10:
                    addPriorityCase(sc);
                    break;

                case 11:
                    priorityQueue.showNextCase();
                    break;

                case 12:
                    sortCases();
                    break;

                case 13:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 13);

        sc.close();
    }

    // Register Case
    static void registerCase(Scanner sc) {

        System.out.print("Enter Case ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Case Title: ");
        String title = sc.nextLine();

        Case newCase = new Case(id, title);

        caseList.add(newCase);
        caseQueue.add(newCase);

        System.out.println("Case Registered Successfully");

        undoStack.push("Register Case " + id);
    }

    // View Cases
    static void viewCases() {

        if (caseList.isEmpty()) {
            System.out.println("No cases registered.");
            return;
        }

        System.out.println("Registered Cases:");

        for (Case c : caseList) {
            System.out.println(c);
        }
    }

    // Schedule Case
    static void scheduleCase() {

        if (caseQueue.isEmpty()) {
            System.out.println("No cases in queue.");
            return;
        }

        Case next = caseQueue.poll();

        System.out.println("Next Case Scheduled: " + next.caseId);

        undoStack.push("Schedule Case " + next.caseId);
    }

    // Undo Action
    static void undoAction() {

        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        System.out.println("Undo Action: " + undoStack.pop());
    }

    // Circular Queue Demo
    static void courtCircularQueue() {

        String[] courts = {"Court1", "Court2", "Court3"};

        System.out.println("Court Allocation:");

        for (String c : courts) {
            System.out.println(c);
        }
    }

    // Add Lawyer
    static void addLawyer(Scanner sc) {

        System.out.print("Enter Lawyer ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Lawyer Name: ");
        String name = sc.nextLine();

        Lawyer lawyer = new Lawyer(id, name);
        lawyer.display();
    }

    // Add Judge
    static void addJudge(Scanner sc) {

        System.out.print("Enter Judge ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Judge Name: ");
        String name = sc.nextLine();

        Judge judge = new Judge(id, name);
        judge.display();
    }

    // Add Client
    static void addClient(Scanner sc) {

        System.out.print("Enter Client ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Client Name: ");
        String name = sc.nextLine();

        Client client = new Client(id, name);
        client.display();
    }

    // Schedule Hearing
    static void scheduleHearing(Scanner sc) {

        System.out.print("Enter Case ID: ");
        String caseId = sc.nextLine();

        System.out.print("Enter Hearing Date: ");
        String date = sc.nextLine();

        Hearing hearing = new Hearing(caseId, date);
        hearing.display();
    }

    // Priority Case
    static void addPriorityCase(Scanner sc) {

        System.out.print("Enter Case ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Priority (High / Medium / Low): ");
        String priority = sc.nextLine();

        priorityQueue.addCase(id, priority);

        System.out.println("Priority Case Added Successfully");
    }

    // Sorting Demo
    static void sortCases() {

        System.out.println("Sorting Case Numbers:");

        int arr[] = {5, 3, 8, 1, 2};

        SortingUtility.bubbleSort(arr);
    }
}