package chap5.p59;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class ComparableExample {
    static void main() {
        TreeSet<Person> treeSet = new TreeSet<Person>();

        treeSet.add(new Person("홍길동", 45));
        treeSet.add(new Person("김자바", 25));
        treeSet.add(new Person("박지원", 31));

        Iterator<Person> iterator = treeSet.iterator();
//        NavigableSet<Person> descendingSet = treeSet.descendingSet();
//        for(Person person : descendingSet){
//            System.out.println(person.name + " : " + person.age);
//        }
        System.out.println();
        while(iterator.hasNext()){
                Person person = iterator.next();
                System.out.println(person.name + " : " + person.age);
        }
    }
}
