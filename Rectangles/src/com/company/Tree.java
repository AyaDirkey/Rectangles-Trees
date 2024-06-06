package com.company;

import java.io.*;
import java.util.*;

import static java.lang.Math.sqrt;

public class Tree {
    private Node root;
    private HashSet<String>DP;
    private Stack<TupleIIB>memo;
    private int totalNumber;
    private ArrayList<Tree> combinationsTrees;
    private ArrayList<Integer> possibleLengths;
    public Tree() {
        this.root=null;
        this.DP=new HashSet<>();
        this.memo=new Stack<>();
        this.totalNumber=0;
        this.combinationsTrees=new ArrayList<>();
        this.possibleLengths=new ArrayList<>();
    }

    public Tree(Node root){
        this.root=root;
        this.DP=new HashSet<>();
        this.memo=new Stack<>();
        this.totalNumber=0;
        this.combinationsTrees=new ArrayList<>();
    }

    public Node getRoot() {
        return root;
    }

    public ArrayList<Tree> getCombinationsTrees() {
        return combinationsTrees;
    }

    public int getTotalNumber() {
        return totalNumber;
    }

    public String[] customSplit(String text, String... separators){
        String allSeparators=String.join("|",separators);
        return text.split(allSeparators);
    }

    public Node buildFromString(String need,Node current) throws Exception{
        if(need==null)return null;
        //get the index at the end of the left child (a paper, doesn't start with '(')
        if(need.charAt(0)!='('){
            int x=0;
            for(int i=0;i<need.length();i++){
                if(need.charAt(i)==']'){
                    x=i;
                    break;
                }
            }
            //check if string need is a paper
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
            //create root
            if(need.charAt(x+1)=='|') current=new Node("|",0,0);
            else current=new Node("-",0,0);
            current.setLeftChild(buildFromString(need.substring(0,x+1),current.getLeftChild()));
            if(need.charAt(x+2)=='(')current.setRightChild(buildFromString(need.substring(x+3,need.length()-1),current.getRightChild()));
            else current.setRightChild(buildFromString(need.substring(x+2,need.length()),current.getRightChild()));
            if(current.getName().equals("|")){
                current.setWidth(current.getLeftChild().getWidth() + current.getRightChild().getWidth());
                current.setHeight(current.getLeftChild().getHeight());
                if(current.getLeftChild().getHeight()!=current.getRightChild().getHeight())throw new Exception();
            }
            else if(current.getName().equals("-")) {
                current.setWidth(current.getLeftChild().getWidth());
                current.setHeight(current.getLeftChild().getHeight() + current.getRightChild().getHeight());
                if(current.getLeftChild().getWidth()!=current.getRightChild().getWidth())throw new Exception();
            }
            return current;
        }
        //if left child starts with '(' (is a subtree)
        Stack<Character>st=new Stack<>();
        st.push(need.charAt(0));
        //get the index at the end of the left child
        int x=0;
        for(int i=1;i<need.length();i++){
            if(st.empty())break;
            if(need.charAt(i)=='(')st.push('(');
            else if(need.charAt(i)==')') st.pop();
            x=i;
        }
        //create root
        if(need.charAt(x+1)=='|') current=new Node("|",0,0);
        else current=new Node("-",0,0);
        current.setLeftChild(buildFromString(need.substring(1,x),current.getLeftChild()));
        if(need.charAt(x+2)=='(')current.setRightChild(buildFromString(need.substring(x+3,need.length()-1),current.getRightChild()));
        else current.setRightChild(buildFromString(need.substring(x+2,need.length()),current.getRightChild()));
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

    public void buildFromPaper(String[] all,int in) throws Exception{
        Queue<TupleNIV> queue=new LinkedList<>();
        TupleNIV start=new TupleNIV(null,0,0,in,all[in].length()-1);
        queue.add(start);
        while(!queue.isEmpty()){
            TupleNIV temp=queue.remove();
            int good=-1;
            //Check if borders have invalid char
            for(int i=temp.getTlx();i<=temp.getBrx();i++){
                if( (all[i].charAt(temp.getTly())!='|') && (all[i].charAt(temp.getTly())!='-') )throw new Exception();
                if( (all[i].charAt(temp.getBry())!='|') && (all[i].charAt(temp.getBry())!='-') )throw new Exception();
            }
            for(int i=temp.getTly();i<=temp.getBry();i++){
                if( (all[temp.getBrx()].charAt(i)!='-') && (all[temp.getBrx()].charAt(i)!='|') )throw new Exception();
                if( (all[temp.getTlx()].charAt(i)!='-') && (all[temp.getTlx()].charAt(i)!='|') )throw new Exception();
            }
            //Looking for horizontal root
            boolean inChars=false;
            for(int i=temp.getTlx()+1;i<temp.getBrx();i++){
                boolean flag=true;
                for(int j=temp.getTly()+1;j<temp.getBry();j++){
                    if(all[i].charAt(j)!='-'){
                        flag=false;
                        break;
                    }
                    inChars=true;
                }
                if(!flag)continue;
                good=i;
                break;
            }
            //if horizontal root was found
            if(good!=-1){
                Node node=new Node("-",temp.getBrx()-temp.getTlx(),(temp.getBry()-temp.getTly())/2);
                if(temp.getParent()==null){
                    this.root=node;
                }
                else{
                    if(temp.getParent().getLeftChild()==null)temp.getParent().setLeftChild(node);
                    else temp.getParent().setRightChild(node);
                }
                TupleNIV leftChild=new TupleNIV(node,temp.getTlx(),temp.getTly(),good,temp.getBry());
                TupleNIV rightChild=new TupleNIV(node,good,temp.getTly(),temp.getBrx(),temp.getBry());
                queue.add(leftChild);
                queue.add(rightChild);
                continue;
            }
            //Looking for vertical root
            for(int j=temp.getTly()+1;j<temp.getBry();j++){
                boolean flag=true;
                for(int i=temp.getTlx()+1;i<temp.getBrx();i++){
                    if(all[i].charAt(j)!='|'){
                        flag=false;
                        break;
                    }
                    inChars=true;
                }
                if(!flag)continue;
                good=j;
                break;
            }
            //if vertical root was found
            if(good!=-1){
                Node node=new Node("|",temp.getBrx()-temp.getTlx(),(temp.getBry()-temp.getTly())/2);
                if(temp.getParent()==null){
                    this.root=node;
                }
                else{
                    if(temp.getParent().getLeftChild()==null)temp.getParent().setLeftChild(node);
                    else temp.getParent().setRightChild(node);
                }
                TupleNIV leftChild=new TupleNIV(node,temp.getTlx(),temp.getTly(),temp.getBrx(),good);
                TupleNIV rightChild=new TupleNIV(node,temp.getTlx(),good,temp.getBrx(),temp.getBry());
                queue.add(leftChild);
                queue.add(rightChild);
                continue;
            }
            //if a root was found incomplete throw exception
            if(inChars) throw new Exception();
            //checking if '-' or '|' were found inside a paper
            for(int i=temp.getTlx()+1;i<temp.getBrx();i++){
                for(int j=temp.getTly()+1;j<temp.getBry();j++){
                    if(all[i].charAt(j) == '-' || all[i].charAt(j) == '|')
                        throw new Exception();
                }
            }
            //looking for paper's name
            String name="";
            for(int i=temp.getTlx()+1;i<temp.getBrx();i++){
                boolean done=false;
                for(int j=temp.getTly()+1;j<temp.getBry();j++){
                    if(all[i].charAt(j)==' ') {
                        if (i == temp.getBrx() - 1 && j == temp.getBry() - 1) {
                            throw new Exception(); //if no name was found throw exception
                        }
                        continue;
                    }
                    int k=j;
                    while(all[i].charAt(k)!=' ' && all[i].charAt(k)!='-' && all[i].charAt(k)!='|'){
                        name+=all[i].charAt(k);
                        k++;
                    }
                    done=true;
                    break;
                }
                if(done)break;
            }
            //create Paper
            Node node=new Node(name,temp.getBrx()-temp.getTlx(),(temp.getBry()-temp.getTly())/2);
            if(temp.getParent()==null){
                this.root=node;
            }
            else{
                if(temp.getParent().getLeftChild()==null)temp.getParent().setLeftChild(node);
                else temp.getParent().setRightChild(node);
            }
        }
    }

    public void importStringFile(File file) throws Exception {
        try{
            BufferedReader br=new BufferedReader(new FileReader(file));
            String line;
            String need=null;
            while((line=br.readLine())!=null){
                need=line;
            }
            br.close();
            need=need.replace(" ","");
            this.root=this.buildFromString(need,this.getRoot());
        }catch (Exception e){
            throw e;
        }
    }

    public void exportStringFile(File file){
        try{
            String pr=this.exportStringDFS(this.root);
            FileWriter fw=new FileWriter(file);
            if(this.root.getRightChild()!=null||(this.root.getLeftChild()!=null && this.root.getRightChild()!=null))pr=pr.substring(1,pr.length()-1);
            fw.write(pr);
            fw.flush();
            fw.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public String  exportStringDFS(Node current){
        if(current==null)return "";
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
            char[][] pr;
            pr=exportPaperDFS();
            FileWriter fw=new FileWriter(file);

            for(int i=0;i<=this.root.getHeight();i++){
                for(int j=0;j<=2*this.root.getWidth();j++){
                    fw.write(pr[i][j]);
                }
                fw.write(System.lineSeparator());
            }
            fw.flush();
            fw.close();
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    public char[][] exportPaperDFS(){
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
            //if node is a paper (not a root)
            if(!temp.getNode().getName().equals("|") && !temp.getNode().getName().equals("-")){
                Node node=temp.getNode();
                //add horizontal border lines
                for(int i=0;i<=2*node.getWidth();i++){
                    ret[temp.getX()][temp.getY()+i]='-';
                    ret[temp.getX()+node.getHeight()][temp.getY()+i]='-';
                }
                //add vertical border lines
                for(int i=1;i<=node.getHeight()-1;i++){
                    ret[temp.getX()+i][temp.getY()]='|';
                    ret[temp.getX()+i][temp.getY()+2*node.getWidth()]='|';
                }
                //add name
                int midx,midy;
                midx=temp.getX()+node.getHeight()/2;
                midy=temp.getY()+node.getWidth();
                int len=node.getName().length();
                int st=midy-len/2;
                for(int i=0;i<len;i++){
                    ret[midx][st+i]=node.getName().charAt(i);
                }
                continue;
            }
            //make edges of the root '-' to be '|' for the rectangle look
            if(temp.getCnt()==2){
                if(temp.getNode().getName().equals("-")){
                    Node node=temp.getNode();
                    ret[temp.getX()+node.getLeftChild().getHeight()][temp.getY()]='|';
                    ret[temp.getX()+node.getLeftChild().getHeight()][temp.getY()+2*node.getRightChild().getWidth()]='|';
                }
            }
            // deal with right child (if left was already made)
            else if(temp.getCnt()==1){
                temp.setCnt(2);
                stack.push(temp);
                TupleNIII temp2=new TupleNIII(temp.getNode().getRightChild(),0,temp.getX(),temp.getY());
                if(temp.getNode().getName().equals("|"))temp2.setY(temp.getY()+2*temp.getNode().getLeftChild().getWidth());
                else temp2.setX(temp.getX()+temp.getNode().getLeftChild().getHeight());
                stack.push(temp2);
            }
            // deal with left child
            else {
                temp.setCnt(1);
                stack.push(temp);
                TupleNIII temp2=new TupleNIII(temp.getNode().getLeftChild(),0,temp.getX(),temp.getY());
                stack.push(temp2);
            }
        }
        return ret;
    }

    public void importPaper(File file) throws Exception {
        try{
            BufferedReader br=new BufferedReader(new FileReader(file));
            int in=-1;
            String[] all=new String[1010];
            String line;
            int lenAll=-1;
            while((line=br.readLine())!=null){
                in++;
                all[in]=line;
                if(lenAll==-1)lenAll=line.length();
                else if(line.length()!=lenAll)throw new Exception();
            }
            this.buildFromPaper(all,in);
            br.close();
        }catch (Exception e){
            e.printStackTrace();
            throw e;
        }
    }
    public void buildPossibilities(ArrayList<Node> nodes){
        int totalArea=0;
        this.possibleLengths.clear();
        //calculate total area
        for(Node x:nodes){
            totalArea+=x.getHeight()*x.getWidth();
        }
        //find all possible lengths and heights of the rectangle
        for(int i=1;i<=sqrt(totalArea);i++){
            if(totalArea%i==0){
                this.possibleLengths.add(i);
                if(i!=totalArea/i)this.possibleLengths.add(totalArea/i);
            }
        }
        Collections.sort(this.possibleLengths);
    }
    public int lowerBound(ArrayList<Integer>lengths,int value){
        int l=0;
        int r=lengths.size()-1;
        int ret=value;
        while(l<=r){
            int mid;
            mid=l+r;
            mid/=2;
            if(lengths.get(mid)>=value){
                ret=lengths.get(mid);
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return ret;
    }
    public boolean checkPerfectPacking(ArrayList<Node> currentNodes){
        if(currentNodes.isEmpty())return false;
        if(currentNodes.size()==1)return true;
        int maxWidth,maxHeight;
        int totalArea=0;
        maxWidth=maxHeight=0;
        for(Node x:currentNodes){
            maxWidth=Math.max(maxWidth,x.getWidth());
            maxHeight=Math.max(maxHeight,x.getHeight());
            totalArea+=x.getHeight()*x.getWidth();
        }
        maxWidth=lowerBound(this.possibleLengths,maxWidth);
        maxHeight=lowerBound(this.possibleLengths,maxHeight);
        if(maxWidth*maxHeight>totalArea)return false;
        Collections.sort(currentNodes,new NodeComparator());
        String name="";
        for(int i=0;i<currentNodes.size();i++){
            name+=currentNodes.get(i).getDPName();
        }
        if(this.DP.contains(name))return false;
        this.DP.add(name);
        for(int i=0;i<currentNodes.size();i++){
            for(int j=i+1;j<currentNodes.size();j++){
                if(currentNodes.get(i).getWidth()==currentNodes.get(j).getWidth()){
                    ArrayList<Node>next=new ArrayList<>();
                    for(int k=0;k<currentNodes.size();k++){
                        if(k==i||k==j)continue;
                        next.add(currentNodes.get(k));
                    }
                    Node node=new Node("-",currentNodes.get(i).getHeight()+currentNodes.get(j).getHeight(),currentNodes.get(i).getWidth());
                    next.add(node);
                    TupleIIB temp=new TupleIIB(i,j,false);
                    this.memo.push(temp);
                    if(checkPerfectPacking(next))return true;
                    this.memo.pop();
                }
                if(currentNodes.get(i).getHeight()==currentNodes.get(j).getHeight()){
                    ArrayList<Node>next=new ArrayList<>();
                    for(int k=0;k<currentNodes.size();k++){
                        if(k==i||k==j)continue;
                        next.add(currentNodes.get(k));
                    }
                    Node node=new Node("|",currentNodes.get(i).getHeight(),currentNodes.get(i).getWidth()+currentNodes.get(j).getWidth());
                    next.add(node);
                    TupleIIB temp=new TupleIIB(i,j,true);
                    this.memo.push(temp);
                    if(checkPerfectPacking(next))return true;
                    this.memo.pop();
                }
            }
        }
        return false;
    }

    public Node buildFromStack(ArrayList<Node>nodes){
        ArrayList<TupleIIB>operations=new ArrayList<>();
        while(!memo.isEmpty()){
            operations.add(memo.pop());
        }
        for(int i=operations.size()-1;i>=0;i--){
            Collections.sort(nodes,new NodeComparator());
            int x,y;
            boolean z;
            x=operations.get(i).getX();
            y=operations.get(i).getY();
            if(x<y){
                int a=x;
                x=y;
                y=a;
            }
            z=operations.get(i).getZ();
            if(z){
                Node temp=new Node("|",nodes.get(x).getHeight(),nodes.get(x).getWidth()+nodes.get(y).getWidth());
                temp.setRightChild(nodes.get(x));
                temp.setLeftChild(nodes.get(y));
                nodes.remove(x);
                nodes.remove(y);
                nodes.add(temp);
            }else{
                Node temp=new Node("-",nodes.get(x).getHeight()+nodes.get(y).getHeight(),nodes.get(x).getWidth());
                temp.setRightChild(nodes.get(x));
                temp.setLeftChild(nodes.get(y));
                nodes.remove(x);
                nodes.remove(y);
                nodes.add(temp);
            }
        }
        return nodes.get(0);
    }

    public void allCombinations(ArrayList<Node> allNodes, ArrayList<Node>tempNodes, int index){
        if(index==allNodes.size()){
            this.DP.clear();
            this.memo.clear();
            this.buildPossibilities(tempNodes);
            if(this.checkPerfectPacking(new ArrayList<>(tempNodes))){
                this.totalNumber++;
                ArrayList<Node>tt=new ArrayList<>(tempNodes);
                Tree temp=new Tree(this.buildFromStack(tt));
                this.combinationsTrees.add(temp);
            }
            return;
        }
        allCombinations(allNodes,tempNodes,index+1);
        tempNodes.add(allNodes.get(index));
        allCombinations(allNodes,tempNodes,index+1);
        tempNodes.remove(tempNodes.size()-1);
    }

    public int specifier(ArrayList<Node>nodes,boolean type){
        if(!type){
            this.totalNumber=0;
            this.combinationsTrees.clear();
            allCombinations(nodes,new ArrayList<>(),0);
            return this.totalNumber;
        }
        this.DP.clear();
        this.memo.clear();
        this.buildPossibilities(nodes);
        if(this.checkPerfectPacking(nodes)){
            this.root=this.buildFromStack(nodes);
            return 1;
        }
        return 0;
    }

    public int checkerFromFile(File file,boolean type) {
        try{
            BufferedReader br=new BufferedReader(new FileReader(file));
            ArrayList<Node>nodes=new ArrayList<>();
            String line;
            while((line=br.readLine())!=null){
                String[] data=new String[3];
                data=line.split("\\[|,|\\]");
                String name;
                int height;
                int width;
                name = data[0];
                width = Integer.parseInt(data[1]);
                height = Integer.parseInt(data[2]);
                Node node=new Node(name,height,width);
                nodes.add(node);
            }
            br.close();
            return this.specifier(nodes,type);
        }catch (Exception e){
            e.printStackTrace();
            return -1;
        }
    }

    public void rotateRectangle(){
        if(this.root==null)return;
        Queue<Node>queue=new LinkedList<>();
        queue.add(this.root);
        while(!queue.isEmpty()){
            Node temp=queue.remove();
            int x=temp.getWidth();
            temp.setWidth(temp.getHeight());
            temp.setHeight(x);
            if((!temp.getName().equals("|")) && (!temp.getName().equals("-")))continue;
            if(temp.getName().equals("|"))temp.setName("-");
            else temp.setName("|");
            queue.add(temp.getLeftChild());
            queue.add(temp.getRightChild());
        }
    }
}
