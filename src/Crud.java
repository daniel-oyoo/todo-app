//Alternative for scalability and robustness
import java.util.ArrayList;
import java.util.Random;

public class Crud {
//    int j;//Keep track of the number of elements N/B j-1 = index (specific)
    //form an arraylist store and display
    //create/view task
    void createTask(String note){
        ArrayList<String>task=new ArrayList<>();
        task.add(note);
        viewTask(task);
    }
    //view/update task
    void viewTask(ArrayList<String> task){
        if(!(task.isEmpty())){
            System.out.println("Available task");
            for(String tsk : task){
                System.out.print(task.size()+" "+tsk);
            }
        }else{
            System.out.print("Empty tasks");
        }
//        updateTask(4,"dante",task);
    }
    //update/view task
    void updateTask(int index,String taskName,ArrayList<String> task){
        if(!(task.isEmpty())){
            task.set(index-1,taskName);
        }else{
            System.out.print("Task not found");
        }
        viewTask(task);
    }
    //delete/create new task
    void updateTask(int index,ArrayList<String> task){
        String [] names = {"tom","punge","kpmaru","hyakimaru"};
        if(!(task.isEmpty())){
            task.remove(index-1);
        }else{
            System.out.print("Task not found");
        }
//       for(int k = 0;k<4;k++) {
//            createTask(names[k]);
//        }
    }
    //Main method entry point
    public static void main(String [] args){
        Crud crud = new Crud();
        crud.createTask("Punge");
//        Main mn = new Main(crud);

    }
}
