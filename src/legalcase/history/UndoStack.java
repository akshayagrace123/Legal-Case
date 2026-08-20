package legalcase.history;

import java.util.Stack;

public class UndoStack {

    Stack<String> stack = new Stack<>();

    public void pushAction(String action){

        stack.push(action);
    }

    public void undo(){

        if(!stack.isEmpty())
        System.out.println("Undo: "+stack.pop());
    }
}