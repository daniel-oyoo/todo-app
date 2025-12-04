import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Main {
//     Crud main;
//     public Main(Crud main){
//         this.main=main;
//     }
    public static void main(String[] args) {
        //Arrays to store tasks as text
        ArrayList<String> tasks = new ArrayList<>();
        Crud  main=new Crud();
        //scanner with resources doesnt need closing
        int i = 0; //For keeping count of task for easy update/delete
        int choice;//Hold option operations on tasks
        try (Scanner scanner = new Scanner(System.in)){
            System.out.print("Welcome to TODO app ========\n");
            //Display screen once atleast
            do {
                try {
                    System.out.print("1.Create task" +
                            "\n2 view task" +
                            "\n3 update task" +
                            "\n4 delete task" +
                            "\n5 Exit \n");
                    System.out.print("Enter your choice here (1,2,3,4,5 ) > ");
                    choice = scanner.nextInt();
                    scanner.nextLine();//consume new line to prevent errors without it you will run into infinite errors
                } catch (InputMismatchException e) {
                    System.out.print("invalid input");
                    choice = scanner.nextInt();
                    scanner.nextLine();
                }
                switch (choice) {
                    case 1:

                        System.out.println("Write your task below >");
                        String notes = scanner.nextLine();
//                        main.createTask(notes);//alternative
                        tasks.add(notes);//add notes to array list
                        //Display tasks step by step as they are created
                        for (String str : tasks) {
                            System.out.println((tasks.size() + " " + str));
                        }
                        break;
                    case 2:
//                        main.viewTask(tasks);//alternative
                        if (!(tasks.isEmpty())){
                            System.out.println("Available tasks :");
                            for (String str : tasks) {
                                System.out.println((tasks.size() + " " + str));
                            }}else{System.out.println("Empty tasks");
                            }
                            break;
                    case 3:
                        if (!(tasks.isEmpty())) {//check if element exists
                            for (String str : tasks) {
                                System.out.println((tasks.size() + " " + str));
                            }
                            System.out.print("Enter the number of task to be updated( 1 - 20) :");
                            i = scanner.nextInt();//index to be deleted
                            scanner.nextLine();//consume new line
                            System.out.println("Enter your new Task down below >");
                            String newNotes = scanner.nextLine();
//                            main.updateTask(i,newNotes,tasks);//alternative
                            tasks.set(i - 1, newNotes);//update it to new one
                        } else {
                            System.out.println("Task not found ");
                        }
                        break;
                    case 4:
                        if (!(tasks.isEmpty())) {//if the list is not empty show available task
                            System.out.println("Available tasks :");
                            for (String str : tasks) {
                                System.out.println((tasks.size() + " " + str));
                            }
                            System.out.print("Enter no of task to be deleted(1-20) :");//all no of strings/elements -these are not indexes
                            i = scanner.nextInt();
                            scanner.nextLine();//consume new line to prevent errors with nextLine
                            tasks.remove(i-1);
                        } else {
                            System.out.print("You've got nothing here !!\n");}
//                        main.updateTask(i,tasks);//alternative
                        break;
                    case 5:
                        //exit program
                        System.out.print("Exiting......");
                        System.exit(0);
                        break;
                    default:
                        System.out.print("Invalid choice try again \n ");
                        break;
                }
            }while (tasks.size() < 20);//change this 20 to whatever number you like
        }
    }
 }