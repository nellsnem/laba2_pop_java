package org.example;
import java.util.Random;

public class ArrClass {
    private int globalMin = Integer.MAX_VALUE;
    private int globalMinIndex = -1;
    private int finishedCount = 0;

    private final int dim;
    private final int threadNum;
    public final int[] arr;

    public ArrClass(int dim, int threadNum) {
        this.dim = dim;
        arr = new int[dim];
        this.threadNum = threadNum;

        Random random = new Random();
        for(int i = 0; i < dim; i++){

            arr[i] = random.nextInt(1000)+1;
        }
        int specialIndex = random.nextInt(dim);
        arr[specialIndex] = -(random.nextInt(1000)+1);
        System.out.println("Negative element "
                + specialIndex + ": " + arr[specialIndex]);
    }

    public int[] threadMin() {
        ThreadMin[] threads = new ThreadMin[threadNum];
        int chunkSize = dim / threadNum;

        for (int t = 0; t < threadNum; t++) {

            int start = t * chunkSize;
            int end;

            if (t == threadNum - 1)
            {
                end = dim;
            }
            else
            {
                end = start + chunkSize;
            }
            threads[t] = new ThreadMin(start, end, this);
            threads[t].start();
        }
        return getResult();
    }


    public int[] partMin(int startIndex, int finishIndex){

        int localMin = arr[startIndex];
        int localMinIndex = startIndex;

        for(int i = startIndex + 1; i < finishIndex; i++){
            if (arr[i] < localMin) {

                localMin = arr[i];
                localMinIndex = i;
            }
        }
        return new int[]{localMin, localMinIndex};
    }

    synchronized public void collectMin(int localMin, int localMinIndex) {
        if (localMin < globalMin) {

            globalMin = localMin;
            globalMinIndex = localMinIndex;
        }
    }

    synchronized public void incThreadCount() {

        finishedCount++;
        notify();
    }

    synchronized private int[] getResult() {
        while (finishedCount < threadNum) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return new int[]{globalMin, globalMinIndex};
    }
}