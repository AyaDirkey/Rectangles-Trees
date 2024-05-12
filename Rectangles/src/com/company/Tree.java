package com.company;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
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
            String pr=this.exportStringDFS(this.root);
            FileWriter fw=new FileWriter(file);
            if(this.root.getRightChild()!=null||this.root.getLeftChild()!=null)pr=pr.substring(1,pr.length()-1);
            fw.write(pr);
            fw.flush();
            fw.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public String  exportStringDFS(Node current){
        if(current.getName().equals("|")||current.getName().equals("-")){
            String ret;
            ret="("+exportStringDFS(current.getLeftChild())+" "+current.getName()+" "+exportStringDFS(current.getRightChild())+")";
            return ret;
        }
        else{
            return current.printNode();
        }
    }

    public void exportPaper(File file){
        try{
            char[][] pr=new char[1010][1010];
            for(int i=0;i<this.root.getHeight();i++){
                for(int j=0;j<2*this.root.getWidth();j++){
                    pr[i][j]=' ';
                }
            }
            TupleNIII tuple=new TupleNIII(this.root,0,0,0);
            Stack<TupleNIII>stack=new Stack<>();
            stack.push(tuple);
            while(!stack.empty()){
                TupleNIII temp=stack.pop();
                //System.out.println(temp.getNode().getName()+" "+temp.getCnt()+" "+temp.getX()+" "+temp.getY());
                if(!temp.getNode().getName().equals("|") && !temp.getNode().getName().equals("-")){
                    Node node=temp.getNode();
                    for(int i=0;i<2*node.getWidth();i++){
                        pr[temp.getX()][temp.getY()+i]='-';
                        pr[temp.getX()+node.getHeight()-1][temp.getY()+i]='-';
                    }
                    for(int i=1;i<node.getHeight()-1;i++){
                        pr[temp.getX()+i][temp.getY()]='|';
                        pr[temp.getX()+i][temp.getY()+2*node.getWidth()-1]='|';
                    }
                    /*for(int i=0;i<=node.getHeight();i++){
                        for(int j=0;j<=2*node.getWidth();j++){
                            System.out.print(pr[temp.getX()+i][temp.getY()+j]);
                        }
                        System.out.println();
                    }*/
                    int midx,midy;
                    midx=temp.getX()+node.getHeight()/2;
                    midy=temp.getY()+node.getWidth()/2;
                    int len=node.getName().length();
                    int st=midy-len/2;
                    for(int i=0;i<len;i++){
                        pr[midx][st+i]=node.getName().charAt(i);
                    }
                    continue;
                }
                if(temp.getCnt()==2)continue;
                else if(temp.getCnt()==1){
                    TupleNIII temp2=new TupleNIII(temp.getNode().getRightChild(),0,temp.getX(),temp.getY());
                    if(temp.getNode().getName().equals("|"))temp2.setY(temp.getY()+2*temp.getNode().getLeftChild().getWidth()-1);
                    else temp2.setX(temp.getX()+temp.getNode().getLeftChild().getHeight()-1);
                    stack.push(temp2);
                }
                else {
                    temp.setCnt(1);
                    stack.push(temp);
                    TupleNIII temp2=new TupleNIII(temp.getNode().getLeftChild(),0,temp.getX(),temp.getY());
                    /*if(temp.getNode().getName().equals("|"))temp2.setY(temp.getY()+2*temp.getNode().getWidth());
                    else temp2.setX(temp.getX()+temp.getNode().getHeight());*/
                    stack.push(temp2);
                }
            }
            //pr=exportPaperDFS();
            FileWriter fw=new FileWriter(file);

            for(int i=0;i<this.root.getHeight();i++){
                for(int j=0;j<2*this.root.getWidth();j++){
                    fw.write(pr[i][j]);
                    //System.out.print(pr[i][j]);
                }
                //System.out.println();
                fw.write(System.lineSeparator());
            }
            fw.write('|');
            fw.flush();
            fw.close();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    /*public char[][] exportPaperDFS(){
        char[][] ret=new char[1010][1010];
        if(this.root==null)return ret;
        for(int i=0;i<this.root.getHeight();i++){
            for(int j=0;j<2*this.root.getWidth();j++){
                ret[i][j]=' ';
            }
        }
        TupleNIII tuple=new TupleNIII(this.root,0,0,0);
        Stack<TupleNIII>stack=new Stack<>();
        stack.push(tuple);
        while(!stack.empty()){
            TupleNIII temp=stack.pop();
            if(!temp.getNode().getName().equals("|") && !temp.getNode().getName().equals("-")){
                Node node=temp.getNode();
                for(int i=1;i<=2*node.getWidth();i++){
                    ret[temp.getX()][temp.getY()+i-1]='-';
                    ret[temp.getX()+node.getHeight()-1][temp.getY()+i-1]='-';
                }
                for(int i=1;i<node.getHeight()-1;i++){
                    ret[temp.getX()+i][temp.getY()]='|';
                    ret[temp.getX()+i][temp.getY()+node.getWidth()]='|';
                }
                for(int i=0;i<=node.getHeight();i++){
                    for(int j=0;j<=2*node.getWidth();j++){
                        System.out.print(ret[temp.getX()+i][temp.getY()+j]);
                    }
                    System.out.println();
                }
                int midx,midy;
                midx=temp.getX()+node.getHeight()/2;
                midy=temp.getY()+node.getWidth()/2;
                int len=node.getName().length();
                int st=midy-len/2;
                for(int i=0;i<len;i++){
                    ret[midx][st+i]=node.getName().charAt(i);
                }
                continue;
            }
            if(temp.getCnt()==2)continue;
            else if(temp.getCnt()==1){
                temp.setCnt(2);
                stack.push(temp);
                TupleNIII temp2=new TupleNIII(temp.getNode().getRightChild(),0,temp.getX(),temp.getY());
                if(temp.getNode().getName().equals("|"))temp2.setY(temp.getY()+2*temp.getNode().getWidth());
                else temp2.setX(temp.getX()+temp.getNode().getHeight());
                stack.push(temp2);
            }
            else {
                temp.setCnt(1);
                stack.push(temp);
                TupleNIII temp2=new TupleNIII(temp.getNode().getLeftChild(),0,temp.getX(),temp.getY());
                if(temp.getNode().getName().equals("|"))temp2.setY(temp.getY()+2*temp.getNode().getWidth());
                else temp2.setX(temp.getX()+temp.getNode().getHeight());
                stack.push(temp2);
            }
        }
        return ret;
    }*/
}
