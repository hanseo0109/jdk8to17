package me.lecture.lambda;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

public class Foo {
    public static void main(String[] args) {
        Foo foo = new Foo();
        foo.run();
    }

    private void run() {
        int baseNumber = 10;

        class LocalClass{
            void printBaseNumber(){
                System.out.println("LocalClass baseNumber = " + baseNumber);
            }
        }

        // 익명 클래스
        Consumer<Integer> integerConsumer = new Consumer<Integer>(){
            public void accept(Integer baseNumber){
                System.out.println(baseNumber);
            }
        };

        // lambda
        // ㄴ lambda는 localclass나 Anonym class와 다르게 선언된 메서드
        IntConsumer printInt = (i) -> {
            System.out.println("baseNumber = " + baseNumber);
        };

        printInt.accept(0);
//        baseNumber++;     // error : 이펙티브 파이널 위반
    }
}
