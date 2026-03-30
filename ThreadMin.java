package org.example;
public class ThreadMin extends Thread{

    private final int startIndex;
    private final int finishIndex;
    private final ArrClass arrClass;

    public ThreadMin(int startIndex, int finishIndex, ArrClass arrClass) {
        this.startIndex = startIndex;
        this.finishIndex = finishIndex;
        this.arrClass = arrClass;
    }

    @Override
    public void run() {

        int[] localResult = arrClass.partMin(startIndex, finishIndex);
        arrClass.collectMin(localResult[0], localResult[1]);
        arrClass.incThreadCount();

    }
}