package com.company;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Tree {
    private Node root;

    public Tree() {
        root=null;
    }

    public Node getRoot() {
        return root;
    }

    public String[] customSplit(String text, String... separators){
        String allSeparators=String.join("|",separators);
        return text.split(allSeparators);
    }

    public Node build(String need,Node current){
        if(need==null)return null;
        if(need.charAt(0)!='('){
            int x=0;
            for(int i=0;i<need.length();i++){
                if(need.charAt(i)==']'){
                    x=i;
                    break;
                }
            }
            if(x+1==need.length()) {
                String[] data = need.split("\\[|,|\\]");
                String name;
                int height;
                int width;
                name = data[0];
                width = Integer.parseInt(data[1]);
                height = Integer.parseInt(data[2]);
                Node ret=new Node(name,height,width);
                return ret;
            }
            if(need.charAt(x+1)=='|') current=new Node("|",0,0);
            else current=new Node("-",0,0);
            current.setLeftChild(build(need.substring(0,x+1),current.getLeftChild()));
            if(need.charAt(x+2)=='(')current.setRightChild(build(need.substring(x+3,need.length()-1),current.getRightChild()));
            else current.setRightChild(build(need.substring(x+2,need.length()),current.getRightChild()));
            if(current.getName().equals("|")){
                current.setWidth(current.getLeftChild().getWidth() + current.getRightChild().getWidth());
                current.setHeight(current.getLeftChild().getHeight());
            }
            else if(current.getName().equals("-")) {
                current.setWidth(current.getLeftChild().getWidth());
                current.setHeight(current.getLeftChild().getHeight() + current.getRightChild().getHeight());

            }
            return current;
        }
        Stack<Character>st=new Stack<>();
        st.push(need.charAt(0));
        int x=0;
        for(int i=1;i<need.length();i++){
            if(st.empty())break;
            if(need.charAt(i)=='(')st.push('(');
            else if(need.charAt(i)==')') st.pop();
            x=i;
        }
        if(need.charAt(x+1)=='|') current=new Node("|",0,0);
        else current=new Node("-",0,0);
        current.setLeftChild(build(need.substring(1,x),current.getLeftChild()));
        if(need.charAt(x+2)=='(')current.setRightChild(build(need.substring(x+3,need.length()-1),current.getRightChild()));
        else current.setRightChild(build(need.substring(x+2,need.length()),current.getRightChild()));
        if(current.getName().equals("|")){
            current.setWidth(current.getLeftChild().getWidth() + current.getRightChild().getWidth());
            current.setHeight(current.getLeftChild().getHeight());
        }
        else if(current.getName().equals("-")) {
            current.setWidth(current.getLeftChild().getWidth());
            current.setHeight(current.getLeftChild().getHeight() + current.getRightChild().getHeight());

        }
        return current;
    }

    public void importStringFile(File file){
        try{
            BufferedReader br=new BufferedReader(new FileReader(file));
            String line;
            String need=null;
            while((line=br.readLine())!=null){
                need=line;
            }
            need=need.replace(" ","");
            this.root=this.build(need,this.getRoot());
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void exportStringFile(File file){
        try{
            String pr=this.exportDFS(this.root);
            FileWriter fw=new FileWriter(file);
            if(this.root.getRightChild()!=null||this.root.getLeftChild()!=null)pr=pr.substring(1,pr.length()-1);
            fw.write(pr);
            fw.flush();
            fw.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public String  exportDFS(Node current){
        if(current.getName().equals("|")||current.getName().equals("-")){
            String ret;
            ret="("+exportDFS(current.getLeftChild())+" "+current.getName()+" "+exportDFS(current.getRightChild())+")";
            return ret;
        }
        else{
            return current.printNode();
        }
    }
}
