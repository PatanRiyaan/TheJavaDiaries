package BounteousNature.PYQSCODE;
/**
A list consists of two fields, namely: Data and Link
Note: A single list in a linked list structure is called a node.
An object is used to refer to the starting point of the completed list. 
e.g. if 'Start' is an object pointing towards the start of the list, then Start.(Data) is used to operate the data field.
Start.Link finds the location of the next data. Note Data, Start, Link are just names, based on the question they can change.
Note: the Data and Link of a List can NEVER be used unless it is REFERRED to with an OBJECT. 
The tail of List or end of the List structure is such that the last list's Link is set to NULL.

(1) Traversing the List
-> Begin with the first list by using its reference from <name>, say Start, object
-> Next using the object, go to the next link usnless thelast link is pointing to NULL.
Note: Traversal is possible in 'forward direction only' for a SINGLE LINKED LIST. That is, each list only processes the link
information of teh nest list but not hte previous list. Hence the name Single Linked List.
----
Note: If the first list is not refeered to any object then we may not be able to find out the location of the starting point in the memory

Insertion, Deletion, Reversal, Extracting an Element or a sublist, checking emptiness
 */
public class LinkedList
{
    static java.util.Scanner sc = new java.util.Scanner(System.in);
    //creating a linkedlist
    /**
    let us say HeadPtr is an object pointing at the start of the linked list,
    TempPtr and Ptr are just two temporary objects that will help us in traversing and performing other operations.
    N = number of lists to be created in the l.l.s. [linked list structure]
    Let Next be an object that points to the next linked list.
    Static methods do not require any object creation.
     */
    int data; //data is just the variable name. 
    LinkedList Next;//Next is the global pointer that points at the next list. Next stores the reference (address) of the next node.
    LinkedList(){//constructor to intialise the list to null, as currently no data or link is stored.
        data = 0;
        Next = null;
    }
    //The above is the elementary structure of linked list. Here LinkedList is the class, Next is the pointer object that points to next list and data contains its value.
    //Hence we have accomplished the required: ||Data||Next|| ---> ||Data||Next|| ---> null this is a linked list

    //Next we move to the creation of linked lists:
    void createAList(){
        //now that already a list was created the memory allocated for Data is empty so we enter the first data into the list
        this.data = sc.nextInt();//now that data has a value, we must store it in list. This is the first node in the list

        //Let n be the numebr of nodes that can be created, therefore:
        System.out.println("Enter the number of nodes: ");
        int n = sc.nextInt();

        //now let us get the two temporary objects
        LinkedList Temp, Ptr = this;//here this refers to Next that is Ptr behaves like Next here, linking and pointing to the next Node.
        /*
        this keyword: this.<variablename> refers to the variable of the current object
        this() refers to the default constructor in the class
        this refers to the current object directly, whose constructor or methods are still running
        The dot operator connects objects, classes, and their members, allowing you to "access" and use them.
         */
        for(int i = 1; i < n; i++){//already a node was created at the beginning that would be the beginning node.
            //using the Temp object to add the nodes
            Temp = new LinkedList();//Now this temporary object has the capability to use its own LinkedList Next pointer and acces to the global variable data, thanks to the object creation
            //A crazy thing to note here is that for every iteration a new node will be created!

            System.out.println("Enter the next data: ");
            Temp.data = sc.nextInt();
            Temp.Next = null;//Next stores the reference (address) of the next node. It marks the node as the last node (tail) initially.
            //this will be little hard to understand but what the above two lines are doing is as follows:
            // -> The new data which is coming is treated as the last linked list, that is why it points to null.
            // -> ||2||Next|| --> ||3||Next|| --> null; the data value 3 was entered as the last value of the list.

            Ptr.Next = Temp;//what this is doing is since Ptr = this, i.e., it refers to the currect LinkedList object, i.e., point to the same object
            //here we are appending the new node to the end. 
            Temp = null;//Temp does not point to any node now.
            Ptr = Ptr.Next;//points towards the next Node that is Temp which was appended to the list.

            /*
            Before: ||2025||Next||-->null
            Temp was created, Ptr pointed towards the same object, i.e., Next

            Now, temp is a lone warrior that stores a single data and points to null
            ||2025||Next||-->null

            How do we connect them?
            Well idea is simple. We create a sort of a copy or dummy of the original object using Ptr = this;
            so Ptr.Next points to the lone warrior or Temp here, i.e., 
            ||2025||Next|| --> ||2026||Next|| --> null 
             */
        }
    }

    //(1) Prepend or Insertion at the beginning:
    void prepend(LinkedList root, int x){//here LinkedList root is the starting point of the list
        LinkedList temp = new LinkedList();
        temp.data = x;
        temp.Next = null;
        //the above two steps are common and compuslary

        temp.Next = root;//this makes the temp object to connect the new data directly to the availabel list.
        /*
        Before: ||2024||Next||-->||2025||Next||-->null
        x = 2023
        In Temp: ||2023||Next||-->null
        when temp.next = root
        ||2023||Next||-->[root = ||2024||Next||-->||2025||Next||-->null] } this whole thing is stored in temp
         */
        root = temp;// that is why we rewrite root as temp. Actually, we are shifting the root/start pointer to temp;

        //has to end like this:
        temp = null;
    }

    //(2) Append or Insertion at the end:
    void append(LinkedList root, int x){
        LinkedList temp = new LinkedList();
        temp.data = x;
        temp.Next = null;
        //idea behind appending: since root points to start of the node; one has to traverse till the end of the node;
        //for that we require a temporary pointer say ptr.
        LinkedList ptr = root;//but this refers to the current object which is calling apped function; what we need to use is the node root provided to us
        while(ptr.Next != null)
            ptr = ptr.Next;
        //ultimately ptr points to the end of the list
        //then we append:
        ptr.Next = temp;
    }

    //(3) Insertion at the middle:
    /*
    root = ptr ->|2|-->|3|-->|4|-->|6|-->|7|-->null 
    Loc = 3, location of node 6
    Iteration 1: root->|2|-->[ptr->|3|]-->|4|-->|6|-->|7|-->null (i = 1 < 3) i++
    Iteration 2: root->|2|-->|3|-->[ptr->|4|]-->|6|-->|7|-->null (i = 2 < 3) i++
    Iteration fails: root->|2|-->ptr->|3|-->|4|-->[ptr->|6|]-->|7|-->null because i = 3 < 3 is false
    Now we need to insert the temp node at position 3, while pointer points at 2;
    in the original linked list, we see that when data 5 is put after 4, then 6 becomes its immediate next neighbour.
    so, temp.next must point to the then next neighbour of data 4, i.e., 6
    i.e., temp.next = ptr.next; = 6
     */
    void middle(LinkedList root, int Data, int Loc){
        LinkedList temp = new LinkedList();
        temp.data = Data;
        temp.Next = null;
        LinkedList ptr = root;
        for(int i = 1; i < Loc; i++)
            ptr = ptr.Next;
        temp.Next = ptr.Next;//inorder to understand the reason look above
        ptr.Next = temp;//now at the position of 6 we have 5, simple
    }

    //(4)Deletion
    // here n refers to what index one needs to delete;
    //lets understand this with an example;
    /*
    root = [ptr->|2|]-->|3|-->|4|-->|6|-->|7|-->null 
    lets say I want to delete element 4
    so my first step would be to point to 4;
    or what I could do is when ptr reaches 3 I can point the next to null, so it cuts off 4, 6, 7
    lets say we have another pointer ptr1 which points to 4 as soons as we land on 3.

    So at the end of the loop ptr points at 3 while ptr1 points at 4.
    then ptr1.next points at 6; therefore ptr.next = ptr1.next that is 3 points to 6
    next, I can ask 6 to take the place of 4;
    here ptr = prevptr in code, and ptr1 = ptr in code;
     */
    void delete(LinkedList root, int n){
        LinkedList ptr = root;
        LinkedList prevptr = root;
        for(int i = 1; i < n; i++){
            prevptr = ptr;
            ptr = ptr.Next;
        }
        prevptr.Next = ptr.Next;
        ptr.Next = null;
    }

    //(5) Reversal
    /*
    ok, we need 3 pointers namely curr {current node}, prev {previous node}, and next {next node}
    while prev and next point to null, curr points to root.
    Idea is one by one reverse the pointers. The data says in the same position just changing the direction
    [curr = root ->1]->2->3->null TO prev->3->2->1->null
    the
    (1) next = curr.Next = 2; 1 -> curr.Next = prev = null; 
    prev = curr  = 1; curr = next = 2
    [curr = root ->1]->2->3->null => curr {before change} = 1 -> curr.Next = prev = null; then curr = next = 2

    (2) next = curr.Next = 3; 2-> curr.Next = prev = 1;
    prev = curr = 2; curr = next = 3;
    next = 3; curr.Next = prev = 1 => curr {before change} = 2 -> 1 = curr.Next = prev; then curr {modified} = next = 3

    (4) next = curr.Next = null; 3 -> curr.Next = prev = 2;
    prev = curr = 3; curr = next = null;
    next = null; curr{before modifying} = 3 -> curr.Next {supposed to be null} = prev = 2; 
    prev = curr = 3; curr {modified} = next = null
    loop stops.
    rott = prev = 3;//because prev points to the start of the reversed list
    beautiful method;
     */
    void reversal(LinkedList root, LinkedList ptr1){
        //method 1:
        LinkedList prev = null, curr = root, next = null;
        while(curr != null){
            next = curr.Next;//first save next
            curr.Next = prev;//reverses the link
            prev = curr;//move prev forward
            curr = next;//move curr forward
        }
        root = prev;
        //method 2: efficient
        ptr1 = null;//new reversed list initially empty
        LinkedList ptr = new LinkedList();
        while(root != null){
            ptr = root;//pick current node
            root = root.Next;//move root forward
            ptr.Next = ptr1;//attach in front of reversed list
            ptr1 = ptr;//update head of reversed list;
        }
    }

    //(6) Searching
    //ptr.Next!=null is used in append function only because we need to stop at the last node, i.e., ptr points to the second last node
    // but for cases like traversing, searching, reversing, and printing
    // we use ptr!=null; in this ptr has to point to the last node;
    void seraching(LinkedList root, int se){//se = search element
        LinkedList ptr = root;
        int k = 0;
        while(ptr != null){
            if(ptr.data == se){System.out.println("Found!"); return;}
            ptr = ptr.Next;
        }
        System.out.println("Not Found.");
    }

    //(7) Display
    void display(LinkedList root){
        LinkedList ptr = root;// when LinkedList root is not given use this
        while(ptr!=null){
            System.out.println(ptr.data);
            ptr = ptr.Next;
        }
    }

    //(8) Extracting an element
    void extractElement(LinkedList root, int x){
        LinkedList prev = null, curr = root;
        while(curr != null){
            if(curr.data == x){
                if(prev == null) root = curr.Next; // first node
                else prev.Next = curr.Next;
                return;
            }
            prev = curr;
            curr = curr.Next;
        }
    }
    
    //(9) Extracting a sublist
    LinkedList extractSublist(LinkedList root, int start, int end){
        LinkedList prev = null, curr = root;
        for(int i = 1; i < start; i++){
            prev = curr;
            curr = curr.Next;
        }
        LinkedList subStart = curr;
        for(int i = start; i < end; i++){
            curr = curr.Next;
        }
        LinkedList subEnd = curr;
        if(prev != null) prev.Next = subEnd.Next;
        else root = subEnd.Next;
        subEnd.Next = null;
        return subStart;
    }

    //(10)counting
    int count(LinkedList root, int catchele){
        int c = 0;
        LinkedList ptr = root;
        while(ptr!=null){
            if(ptr.data == catchele)   c++;
            ptr = ptr.Next;
        }
        return c;
    }

    //extra: Splitting of a list
    void split(LinkedList start, int x){
        LinkedList ptr = this;
        for(int c = 0; c < x; c++) ptr = ptr.Next;//move till the required splitting.
        start = ptr.Next;
    }

    //extra: Merging of a list
    void merge(LinkedList start){
        LinkedList ptr = this;
        while(ptr.Next != null) ptr = ptr.Next;//ptr points at second last element
        ptr = ptr.Next;//ptr at last node
        ptr.Next = start;
    }
    /**
    Linked List:
    Data Structure: Non-contiguous
    Memory Allocation: Typically allocated one by one to individual elements
    Insertion/Deletion: Efficient
    Access: Sequential
    -------------------------
    Array:
    Data Structure: Contiguous
    Memory Allocation: Typically allocated to the whole array
    Insertion/Deletion: Inefficient
    Access: Random
    -------------------
    Applications of Linked Lists in Computer Science
    Data Structures: Implement stacks, queues, and adjacency lists in graphs.
    Compilers: Symbol table management.
    Real-World Applications
    Undo/Redo functionality: Represent actions in applications.
    --------------------
    A linked list is a linear data structure, containing a sequence of nodes. Each node consists of data and the link to the next node. 
    It is a data structure that uses a recursive data type called Node.
    The size of a linked list isn’t fixed. It can vary by adding new nodes or by deleting the existing nodes. 
    This is an advantage over arrays.

    To create a node, dynamic memory allocation is needed. 
    In Java, the new keyword is used to allocate dynamic memory from the space available in the heap memory.

    In Java, occupied memory is deallocated automatically when an object in memory is not referred by a reference variable. 
    This automatic deallocation of memory is known as garbage collection.

    An attempt to delete a node from an empty linked list leads to underflow.
     */
}