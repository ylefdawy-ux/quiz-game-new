package project1;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
import java.io.*;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class Quiz implements ActionListener {
    // list of question texts
    String [] questions  = {
           "What is a variable in programming?" ,
           "What does the keyword double represent?",
           "What is the purpose of the boolean data type?" ,
           "If a=5 , What is the output of printing 3 + (++a*4) ?" ,
           "What is a string?" ,
           "What does the operator == compare?" ,
           "What is a syntax error?" ,
           "What does System.out.println() do?" ,
           "What is the value of 5 % 2?" ,
           "What is a comment in Java?" ,
           "What does the for loop do?" ,
           "What is an array?" ,
           "What is indexing in arrays?" ,
           "What does break do inside a loop?" ,
           "What does continue do inside a loop?" ,
           "What is the default value of an int in Java?" ,
           "What is the purpose of the char type?" ,
           "What is concatenation?" ,
           "What is a double?" ,
           "What is a function/method?" ,
           "What does the return keyword do?" ,
           "What is a parameter?" ,
           "What is an argument?" ,
           "What is the main method in Java?" ,
           "What is the purpose of curly braces {}?" ,
           "What is type casting?" ,
           "What is a constant?" ,
           "What is a boolean expression?" ,
           "What is the result of true && false?" ,
           "What is the result of true || false?" ,
           "What is a nested loop?",
           "What is an array length?",
           "What is the difference between i++ and ++i?",
           "What does String.length() return?",
           "What is a 2D array?",
           "How do you access the last element in an array?",
           "What is a constructor?",
           "What is method overloading?",
           "What is the difference between == and .equals()?",
           "What is encapsulation in OOP?",
           "What is a class?",
           "What is an object?",
           "What is inheritance?",
           "What is polymorphism?",
           "What is abstraction?",
           "What is an interface?",
           "What is the difference between class and interface?",
           "What does static mean?",
           "What is a static method?",
           "What is a static variable?",
           "What is a package in Java?",
           "What is exception handling?",
           "What is the purpose of try and catch?",
           "What is the difference between checked and unchecked exceptions?",
           "What is recursion?",
           "What is a base case in recursion?",
           "What is a stack overflow error?",
           "What is the difference between ArrayList and array?",
           "What does ArrayList.add() do?",
           "What does ArrayList.get() return?",
           "What is time complexity?",
           "What is Big O notation?",
           "What is linear search?",
           "What is binary search?",
           "What is a stack?",
           "What is a queue?",
           "What is a linked list?",
           "What is a node in a linked list?",
           "What is a hash table?",
           "What is a constructor overloading?",
           "What is multithreading?",
           "What is a thread?",
           "What is thread synchronization?",
           "What is deadlock?",
           "What is a race condition?",
           "What is the difference between stack and heap memory?",
           "How does Java garbage collection work?",
           "What is the JVM?",
           "What is the JRE?",
           "What is the JDK?",
           "What is method overriding?",
           "What is dynamic binding?",
           "What is compile-time binding?",
           "What is a lambda expression?",
           "What is the difference between final, finally, and finalize?",
           "What is an abstract method?",
           "What is a singleton class?",
           "What is an immutable object?",
           "What is dependency injection?",
           "What is a design pattern?",
           "What is the MVC pattern?",
           "What is the Factory design pattern?",
           "What is the Observer pattern?",
           "What is serialization?",
           "What is deserialization?",
           "What is reflection in Java?",
           "What is a thread pool?",
           "What is memoization?",
           "What is tail recursion?",
           "What is the difference between pass by value and pass by reference?"
                         };
    // list of options for each question
    String [][] options = {
           {"A loop ", "A storage location ", "A function ", "A comment"},
           {"Text ", "Decimal number" ," Whole number" , "True/False"},
           {"Store true/false" , "Store numbers" , "Store addresses" , "Store text"},
           {"32 "," 23" , "27" , "45"},
           {"A loop "," A boolean value ", "Sequence of characters "," A number"},
           {"Memory location" , "Length ", "Types ", "Values"},
           {"Slow program "," Wrong output "," Violation of language rules" ," Wrong logic"},
           {"Declares variable "," Prints output" , "Stops program ", "Reads input"},
           {"3 ", "1 ", "5 ", "2"},
           {"Package" , "Ignored text "," Loop ", "Variable"},
           {"Compares values ", "Stores data ", "Declares variables "," Repeats code"},
           {"A class "," Collection of elements "," A package" ," A loop type"},
           {"Adding items ", "Looping ", "Sorting ", "Accessing by position"},
           {"Skips iteration" , "Restarts loop "," Stops loop" ," Reverses loop"},
           {"Starts new loop "," Ends loop "," Deletes code ", "Skips iteration"},
           {"1 ", "-1 ", "0 ", "null"},
           {"Store a character"  , "Store number" ," Store string" ," Store boolean"},
           {"Sorting text "," Joining strings ", "Comparing text ", "Subtracting strings"},
           {"Whole number "," Character" ," Boolean ", "Decimal number"},
           {"A loop ", "Block of code ", "A variable" , "A file"},
           {"Prints output ", "Ends program" , "Creates variable" ," Gives a value back"},
           {"Constructor "," Class name ", "Loop counter" , "Variable in method definition"},
           {"A data type ", "Value passed to a method ", "A boolean test" ," A package"},
           {"Database controller ", "Start of program ", "Loop manager "," Exception handler"},
           {"Print output "," Sort data ", "Group code blocks "," Store variables"},
           {"Breaking loops ", "Declaring variables ", "Comparing values ", "Changing data type"},
           {"Variable ", "Unchangeable value ", "Loop" , "Class"},
           {"Array index ", "File path ", "True/false expression "," Math formula"},
           {"error" ," false "," null "," true"},
           {"false "," null ", "error" , "true"},
           {"Loop inside file" ," Loop inside class "," Loop inside comment "," Loop inside a loop"},
           {"Max value ", "Index of last item ", "Sum of elements ", "Number of elements"},
           {"Different types ", "Same behavior "," Reverse values "," Order of increment"},
           {"Bytes used ", "Last index ", "Number of characters ", "ASCII value"},
           {"Sorted array "," Array of arrays" , "Boolean array" ," String array"},
           {"array[length] ", "array[last]" , "array[array.length-1] "," array[-1]"},
           {"Sorts data "," Initializes objects "," Destroys objects" ," Prints output"},
           {" Same name & same params" , "Same method name", "different parameters ", "Changing return type only"},
           {"Both check reference ", "Same meaning ", "Reference vs value comparison" , "Both check value only"},
           {"Sorting objects ", "Hiding data" ," Sharing data "," Printing objects"},
           {"A package "," Blueprint of objects ", "A file ", "A method"},
           {"Variable ", "Instance of class ", "Condition "," A file"},
           {"Repeating loops ", "One class extends another ", "Hiding data ", "Copying objects"},
           {"Data hiding "," Sorting" , "Different forms of same method "," One class only"},
           {"Sorting methods ", "Hiding implementation "," Removing loops ", "Hiding files"},
           {"Constructor "," Abstract method container "," Class "," Loop"},
           {"Interface creates objects "," Both same "," No difference ", "Class has implementation", "interface doesn't"},
           {"Temporary "," Constant" ," Belongs to class not object" ," Private"},
           {"Cannot run ", "Always private ", "Needs object ", "Called without object"},
           {"Loop variable "," Constant "," Shared variable" ," Temporary variable"},
           {"Looping methods ", "Grouping classes ", "Memory storage ", "Sorting"},
           {"Sorting arrays ", "Printing "," Managing loops ", "Managing errors"},
           {"Loop control ", "Handle exceptions "," Printing "," Importing"},
           {"Both runtime "," Compile-time vs runtime "," None "," Both compile-time"},
           {"Interface "," Method calling itself "," Loop inside loop ", "Error handler"},
           {"Ends program ", "Stops recursion "," Creates object "," Starts loop"},
           {"Too many arrays "," Large file ", "Too much recursion ", "Slow CPU"},
           {"Same ", "Dynamic vs fixed size "," Array faster always "," ArrayList faster"},
           {"Sorts list ", "Removes element ", "Adds element ", "Ends list"},
           {"First element always" ," Size" ," Element at index" ," Last item"},
           {"Memory size ", "Measure of performance "," Loop count "," Data type"},
           {"Output size "," Exception class" ," Variable type "," Algorithm complexity"},
           {"Sort array ", "Reverse array "," Check middle element "," Check elements one by one"},
           {"Random search "," Linear scanning "," Search by halving "," Search all"},
           {"FIFO structure ", "Tree ", "LIFO structure ", "Array only"},
           {"Random structure" , "FIFO structure "," LIFO structure "," Tree"},
           {"Tree "," Nodes linked ", "Stack extension" , "Array"},
           {"Variable "," Element with pointer" ," Loop" ," Class"},
           {"Recursion "," Key-value structure ", "Loop" , "Array"},
           {"Copy constructors "," Multiple constructors" ," Private constructor" ," One constructor only"},
           {"Looping ", "Multiple threads ", "Printing ", "One thread"},
           {"Class "," Small unit of execution "," Loop "," Variable"},
           {"Printing ", "Control thread access ", "Stop loops "," Sort threads"},
           {"Memory leak ", "Threads competing" ," Threads waiting forever" ," Loop error"},
           {"Memory overflow ", "Threads competing ", "Loops racing "," CPU overload"},
           {"Both stack ", "Same" , "Memory type difference "," Both heap"},
           {"Stops threads ", "Clears RAM ", "Deletes variables ", "Removes unused objects"},
           {"OS ", "Compiler" ," Library "," Java Virtual Machine"},
           {"Hardware ", "Environment to run Java "," Compiler" ," Editor"},
           {"Machine only" , "Developer kit" ," Runtime only "," Compiler only"},
           {"Overloading ", "Same method name "," Child replacing parent method "," Copying"},
           {"Static binding "," Runtime binding" ," Memory binding" ," Compile binding"},
           {"No linking "," Late linking ", "Resolved at compilation" , "Runtime resolution"},
           {"Thread "," Class "," Short anonymous function" ," Loop"},
           {"Two same ", "Keyword", "block", "method "," All same ", "None"},
           {"Method with body" ," Static method "," Method without body "," Constructor"},
           {"Thread class "," Many objects ", "Only one object allowed ", "No objects"},
           {"Temporary object ", "Always change" , "Cannot change ", "Static object"},
           {"Manual creation "," Casting "," Providing objects from outside" ," Threading"},
           {"Variable type "," Loop style "," Code bug ", "Reusable solution"},
           {"Memory-View-Class" , "Monitor-View-Core" ," Main-Variable-Class" ," Model-View-Controller"},
           {"Sorts data "," Destroys objects ", "Creates objects" , "Manages loops"},
           {"Calls loops "," Creates objects "," Notifies observers ", "Sorts arrays"},
           {"Encrypt file "," Delete object ", "Sort class ", "Convert object to bytes"},
           {"Save file ", "Create thread "," Convert bytes to object" ," Sort array"},
           {"Compile tool ", "Inspect classes at runtime ", "Memory scan" ," Loop tool"},
           {"Memory block "," Group of threads" ," One thread" ," Loop collection"},
           {"Looping ", "Encrypting ", "Caching results ", "Sorting data"},
           {"Memory recursion ", "Recursion optimized at end" ," Thread recursion "," Loop recursion"},
           {"Both value ", "Same ", "Value copy vs reference copy "," Both reference"}


    };
    // correct answer letters for each question
    char[] answers = {
           'B',
           'B',
           'A',
           'C',
           'C',
           'D',
           'C',
           'B',
           'B',
           'B',
           'D',
           'B',
           'D',
           'C',
           'D',
           'C',
           'A',
           'B',
           'D',
           'B',
           'D',
           'D',
           'B',
           'B',
           'C',
           'D',
           'B',
           'C',
           'B',
           'D',
           'D',
           'D',
           'D',
           'C',
           'B',
           'C',
           'B',
           'C',
           'C',
           'B',
           'B',
           'B',
           'B',
           'C',
           'B',
           'B',
           'D',
           'C',
           'D',
           'C',
           'B',
           'D',
           'B',
           'B',
           'B',
           'B',
           'C',
           'B',
           'C',
           'C',
           'B',
           'D',
           'D',
           'C',
           'C',
           'B',
           'B',
           'B',
           'B',
           'B',
           'B',
           'B',
           'B',
           'B',
           'C',
           'B',
           'C',
           'D',
           'D',
           'B',
           'B',
           'C',
           'B',
           'C',
           'C',
           'B',
           'C',
           'C',
           'C',
           'C',
           'D',
           'D',
           'C',
           'C',
           'D',
           'C',
           'B',
           'B',
           'C',
           'B',
           'C'
   };
   // game state variables
   int randomNumber ;
List<Integer> did = new ArrayList<>();//storing asked questions
   char guess ; // user guess
   char answer ; // current answer
   int index ; // current question index
   int correct_guesses=0 ; // count correct answers
   int total_questions = questions.length ; // total Qs
   double result ; // final percent
   int seconds = 15 ; // time per question
   String userName ; // user name for progress
   JFrame frame = new JFrame(); // main window
   JTextArea textArea = new JTextArea(); // question area
   JTextField textfield = new JTextField() ; // top bar
   JButton buttonA = new JButton() ; // button A
   JButton buttonB = new JButton() ; // button B
   JButton buttonC = new JButton() ; // button C
   JButton buttonD = new JButton() ; // button D
   JLabel answer_labelA = new JLabel() ; // label A text
   JLabel answer_labelB = new JLabel() ; // label B text
   JLabel answer_labelC = new JLabel() ; // label C text
   JLabel answer_labelD = new JLabel() ; // label D text
   JLabel time_label = new JLabel() ; // small "Time" label
   JLabel seconds_left = new JLabel() ; // shows seconds
   JLabel theCorrect = new JLabel() ; // (not used) helper
   JLabel correct_label = new JLabel() ; // "Correct answers:"
   JTextField number_right = new JTextField() ; // show count
   JTextField percentage = new JTextField() ; // show percent
   // timer runs every second and counts down
    Timer timer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            ;seconds -- ; // decrease seconds
            seconds_left.setText(String.valueOf(seconds)); // update label
            if(seconds <= 0 ){
                displayAnswer(); // time over, show answer
            }
        }
    }) ;
    public Quiz(String name) {
        this.userName = name;
        // Load progress if available
        if (ProgressManager.hasProgress(userName)) {
            int[] progress = ProgressManager.loadProgress(userName);
            index = progress[0];
            correct_guesses = progress[1];
            did = ProgressManager.loadDid(userName);
        }

        // window settings
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 620);
        frame.getContentPane().setBackground(new Color(48, 25, 52));
        frame.setLayout(null);
        frame.setResizable(false);

        // Add window listener to save progress on close
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                ProgressManager.saveProgress(userName, index, correct_guesses, did);
            }
        });

        // top bar
        textfield.setBounds(0, 0, 700, 60);
        textfield.setBackground(new Color(68, 45, 74));
        textfield.setForeground(new Color(236, 240, 241));
        textfield.setFocusable(false);
        textfield.setFont(new Font("Segoe UI", Font.BOLD, 20));
        textfield.setBorder(BorderFactory.createEmptyBorder());
        textfield.setHorizontalAlignment(JTextField.CENTER);
        textfield.setEditable(false);

        // question area
        textArea.setBounds(25, 70, 650, 100);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setBackground(new Color(68, 45, 74));
        textArea.setForeground(new Color(236, 240, 241));
        textArea.setFont(new Font("Segoe UI", Font.BOLD, 24));
        textArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        textArea.setEditable(false);

        // option buttons
        buttonA.setBounds(20, 180, 56, 56);
        buttonA.setFont(new Font("Segoe UI", Font.BOLD, 18));
        buttonA.addActionListener(this);
        buttonA.setFocusable(false);
        buttonA.setBackground(new Color(68, 45, 74));
        buttonA.setForeground(Color.WHITE);
        buttonA.setText("A");

        buttonB.setBounds(20, 250, 56, 56);
        buttonB.setFont(new Font("Segoe UI", Font.BOLD, 18));
        buttonB.addActionListener(this);
        buttonB.setFocusable(false);
        buttonB.setBackground(new Color(68, 45, 74));
        buttonB.setForeground(Color.WHITE);
        buttonB.setText("B");

        buttonC.setBounds(20, 320, 56, 56);
        buttonC.setFont(new Font("Segoe UI", Font.BOLD, 18));
        buttonC.addActionListener(this);
        buttonC.setFocusable(false);
        buttonC.setBackground(new Color(68, 45, 74));
        buttonC.setForeground(Color.WHITE);
        buttonC.setText("C");

        buttonD.setBounds(20, 390, 56, 56);
        buttonD.setFont(new Font("Segoe UI", Font.BOLD, 18));
        buttonD.addActionListener(this);
        buttonD.setFocusable(false);
        buttonD.setBackground(new Color(68, 45, 74));
        buttonD.setForeground(Color.WHITE);
        buttonD.setText("D");

        // answer labels
        answer_labelA.setBounds(100, 180, 575, 56);
        answer_labelA.setOpaque(true);
        answer_labelA.setBackground(new Color(247, 249, 250));
        answer_labelA.setForeground(new Color(44, 62, 80));
        answer_labelA.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        answer_labelA.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));

        answer_labelB.setBounds(100, 250, 575, 56);
        answer_labelB.setOpaque(true);
        answer_labelB.setBackground(new Color(247, 249, 250));
        answer_labelB.setForeground(new Color(44, 62, 80));
        answer_labelB.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        answer_labelB.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));

        answer_labelC.setBounds(100, 320, 575, 56);
        answer_labelC.setOpaque(true);
        answer_labelC.setBackground(new Color(247, 249, 250));
        answer_labelC.setForeground(new Color(44, 62, 80));
        answer_labelC.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        answer_labelC.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));

        answer_labelD.setBounds(100, 390, 575, 56);
        answer_labelD.setOpaque(true);
        answer_labelD.setBackground(new Color(247, 249, 250));
        answer_labelD.setForeground(new Color(44, 62, 80));
        answer_labelD.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        answer_labelD.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));

        // timer labels
        seconds_left.setBounds(600, 10, 80, 40);
        seconds_left.setBackground(new Color(255, 20, 147));
        seconds_left.setForeground(Color.WHITE);
        seconds_left.setFont(new Font("Segoe UI", Font.BOLD, 18));
        seconds_left.setBorder(BorderFactory.createEmptyBorder());
        seconds_left.setOpaque(true);
        seconds_left.setHorizontalAlignment(JTextField.CENTER);
        seconds_left.setText(String.valueOf(seconds));

        time_label.setBounds(540, 10, 60, 20);
        time_label.setBackground(new Color(68, 45, 74));
        time_label.setForeground(new Color(189, 195, 199));
        time_label.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        time_label.setHorizontalAlignment(JTextField.CENTER);
        time_label.setText("Time");

        // correct answers UI
        correct_label.setBounds(100, 450, 140, 18);
        correct_label.setBackground(new Color(68, 45, 74));
        correct_label.setForeground(new Color(189, 195, 199));
        correct_label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        correct_label.setHorizontalAlignment(JTextField.LEFT);
        correct_label.setText("Correct answers:");

        number_right.setBounds(100, 470, 140, 36);
        number_right.setBackground(new Color(68, 45, 74));
        number_right.setForeground(new Color(255, 20, 147));
        number_right.setFont(new Font("Segoe UI", Font.BOLD, 18));
        number_right.setBorder(BorderFactory.createEmptyBorder());
        number_right.setHorizontalAlignment(JTextField.CENTER);
        number_right.setEditable(false);
        number_right.setText("(" + correct_guesses + "/" + total_questions + ")");

        percentage.setBounds(460, 460, 120, 60);
        percentage.setBackground(new Color(68, 45, 74));
        percentage.setForeground(new Color(255, 20, 147));
        percentage.setFont(new Font("Segoe UI", Font.BOLD, 26));
        percentage.setBorder(BorderFactory.createEmptyBorder());
        percentage.setHorizontalAlignment(JTextField.CENTER);
        percentage.setEditable(false);

        // add to frame and start
        frame.add(time_label) ;
        frame.add(seconds_left);
        frame.add(answer_labelA);
        frame.add(answer_labelB);
        frame.add(answer_labelC);
        frame.add(answer_labelD);
        frame.add(buttonA);
        frame.add(buttonB);
        frame.add(buttonC);
        frame.add(buttonD);
        frame.add(textArea);
        frame.add(textfield);
        frame.add(correct_label);
        frame.add(number_right);
        frame.setVisible(true);
        nextQuestion();
   }
   public void nextQuestion() {
if(did.size() >= total_questions){
    results();
    return;

}
else {
 textfield.setText("Question " + (index + 1) + " of " + total_questions);
    if(did.isEmpty()){
        Random random = new Random();
        randomNumber = random.nextInt(total_questions);
    }
    else{
        while (did.contains(randomNumber)){
            Random random = new Random();
            randomNumber = random.nextInt(total_questions);
        }
    }
    did.add(randomNumber);
textArea.setText(questions[randomNumber]);
    answer_labelA.setText(options[randomNumber][0]);
    answer_labelB.setText(options[randomNumber][1]);
    answer_labelC.setText(options[randomNumber][2]);
    answer_labelD.setText(options[randomNumber][3]);
    timer.start();
}


   }


    @Override
    public void actionPerformed(ActionEvent e) {
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);

        if(e.getSource() == buttonA) {
            answer = 'A' ;
            if(answer == answers[randomNumber]) {
                correct_guesses++ ;
            }
        }
        if(e.getSource() == buttonB) {
            answer = 'B' ;
            if(answer == answers[randomNumber]) {
                correct_guesses++ ;
            }
        }
        if(e.getSource() == buttonC) {
            answer = 'C' ;
            if(answer == answers[randomNumber]) {
                correct_guesses++ ;
            }
        }
        if(e.getSource() == buttonD) {
            answer = 'D' ;
            if(answer == answers[randomNumber]) {
                correct_guesses++ ;
            }
        }
        displayAnswer();
    }
    public void displayAnswer() {
        timer.stop();
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);
       
        Color correctBg = new Color(200, 230, 201); 
        Color incorrectBg = new Color(255, 235, 238); 
        Color textColor = new Color(44, 62, 80);

        if (answers[randomNumber] == 'A') {
            answer_labelA.setBackground(correctBg);
            answer_labelA.setForeground(textColor);
        } else {
            answer_labelA.setBackground(incorrectBg);
            answer_labelA.setForeground(textColor);
        }
        if (answers[randomNumber] == 'B') {
            answer_labelB.setBackground(correctBg);
            answer_labelB.setForeground(textColor);
        } else {
            answer_labelB.setBackground(incorrectBg);
            answer_labelB.setForeground(textColor);
        }
        if (answers[randomNumber] == 'C') {
            answer_labelC.setBackground(correctBg);
            answer_labelC.setForeground(textColor);
        } else {
            answer_labelC.setBackground(incorrectBg);
            answer_labelC.setForeground(textColor);
        }
        if (answers[randomNumber] == 'D') {
            answer_labelD.setBackground(correctBg);
            answer_labelD.setForeground(textColor);
        } else {
            answer_labelD.setBackground(incorrectBg);
            answer_labelD.setForeground(textColor);
        }
        
        number_right.setText("(" + correct_guesses + "/" + total_questions + ")");
Timer pause = new Timer(1000, new ActionListener() {
    @Override

public void actionPerformed(ActionEvent e) {
        
        Color neutralBg = new Color(247, 249, 250);
        Color neutralText = new Color(44, 62, 80);
        answer_labelA.setBackground(neutralBg);
        answer_labelB.setBackground(neutralBg);
        answer_labelC.setBackground(neutralBg);
        answer_labelD.setBackground(neutralBg);
        answer_labelA.setForeground(neutralText);
        answer_labelB.setForeground(neutralText);
        answer_labelC.setForeground(neutralText);
        answer_labelD.setForeground(neutralText);
        answer = ' ' ;
        seconds = 15 ;
        seconds_left.setText(String.valueOf(seconds));
        buttonA.setEnabled(true);
        buttonB.setEnabled(true);
        buttonC.setEnabled(true);
        buttonD.setEnabled(true);
        index++ ;
        nextQuestion();
    }
}) ;
        pause.setRepeats(false);
        pause.start();
        // Save progress after each question
        ProgressManager.saveProgress(userName, index + 1, correct_guesses, did);
    }

    public void results(){
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);
        result =( (correct_guesses/(double)total_questions) * 100 );
        textfield.setText("Results -_-  ! " );
        textArea.setText("");
        answer_labelA.setText("");
        answer_labelB.setText("");
        answer_labelC.setText("");
        answer_labelD.setText("");
        number_right.setText("("+correct_guesses + "/" + total_questions+")");
        percentage.setText(result + "%");
        frame.add(percentage);

        // Reset progress after quiz completion
        ProgressManager.resetProgress(userName);
    }
}