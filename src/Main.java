import java.util.*;
import java.util.stream.Collectors;

class Student implements Comparable<Student> {
    int age;
    String name;

    public Student(int age, String name)
    {
        this.age =age;
        this.name=name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
    public int getAge()
    {
        return age;
    }
    public String getName()
    {
        return name;
    }


    @Override
    public int compareTo(Student o) {
        return 0;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Comparator<Student> comparator = new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                if(o1.age>o2.age)
                    return 1;
                else
                    return -1;
            }
        };

        List<Student> studs = new ArrayList<>();
        studs.add(new Student(19,"Girish"));
        studs.add(new Student(12,"Priyanka"));
        studs.add(new Student(3,"Sahasra"));
        studs.add(new Student(24,"Happy"));
        studs.add(new Student(24,"Gappy"));

        //Collections.sort(studs,comparator);

//        studs.stream().sorted((s1,s2)->{
//            if(s1.age>s2.age)
//                return 1;
//            else
//                return -1;
//        }).forEach(System.out::println);


//        studs.stream().sorted(Comparator.comparing(Student::getAge).thenComparing(Student::getName)).skip(2)
//                .forEach(System.out::println);

      //  studs.stream().map(Student::getName).sorted(Comparator.comparing(Student::getName).reversed()).forEach(System.out::println);
          studs.stream().filter(s->s.getAge()>11).map(Student::getName).forEach(System.out::println);

       //  Map<Integer,List<Student>> map=  studs.stream().collect(Collectors.groupingBy(Student::getAge)),collect(Collectors.mapping(Student::getName),Collectors.toList()));
        Map<Integer, List<String>> map =

                studs.stream()

                        .collect(Collectors.groupingBy(

                                Student::getAge,

                                Collectors.mapping(

                                        Student::getName,

                                        Collectors.toList()

                                )

                        ));
        System.out.println(map);
//        for(Student s : studs)
//        System.out.println(s);
    }
}
