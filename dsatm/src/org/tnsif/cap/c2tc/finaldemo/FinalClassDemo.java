package org.tnsif.cap.c2tc.finaldemo;

class ImplementBySan {
    public void show() {
        System.out.println("AI integration done by hema");
    }
}

class Vishu extends ImplementBySan {
    @Override
    public void show() {
        System.out.println("AI integration done by vishu");
    }
}

public class FinalClassDemo {
    public static void main(String[] args) {
        Vishu v = new Vishu();
        v.show();
    }
}