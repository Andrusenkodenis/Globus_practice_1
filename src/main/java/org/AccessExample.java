package org;

public class AccessExample {

    public int a = 1;
    protected int b = 2;
    int c = 3;          // default
    private int d = 4;

    public void showPrivate() {
        System.out.println(d);
    }

}
