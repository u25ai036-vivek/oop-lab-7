package com.Lab7;

import java.util.Scanner;

enum Result {
    CORRECT, WRONG, UNANSWERED
}

class Questions {

    char[] anskey={'C','A','B','D'};
    int correct_ans=0;
    int wrong_ans=0;
    int unattempt_ans=0;
    Result result;

    void AnsChecker(char [] ans_submitted)
    {
        System.out.println("QUESTION      SUBMITTED ANS    CORRECT ANS      RESULT");
        for(int i=0;i<anskey.length;i++)
        {
            char sub_ans=Character.toUpperCase(ans_submitted[i]);

            char ans=anskey[i];

            if(sub_ans=='X')
            {
                result=Result.UNANSWERED;
                unattempt_ans++;
            }
            else if(sub_ans==ans)
            {
                result=Result.CORRECT;
                correct_ans++;
            }
            else
            {
                result=Result.WRONG;
                wrong_ans++;
            }
 
        System.out.println("   "+(i+1)+"                "+sub_ans+"                  "+ans+"          "+result);
        }


        System.out.println("No of correct answers:"+correct_ans);
        
        System.out.println("No of wrong answers:"+wrong_ans);
        
        System.out.println("No of unattempted questions:"+unattempt_ans);
        
        if(correct_ans>=2)
        {
        	System.out.println("The Student has Passed");
        }
        else
        {
        	System.out.println("The Student has Failed");
        }
    }

}

public class McqQuestions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the answers of questions 1 to 4");
        char[] ans = new char[4];

    for (int i = 0; i < 4; i++) {
        ans[i] = sc.next().charAt(0);
    }

        Questions q1=new Questions();

        q1.AnsChecker(ans);

        sc.close();
    }

}

