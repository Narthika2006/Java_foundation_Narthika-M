import com.dao.SampleDao;
import com.dao.impl.SampleDaoImpl;
import com.entity.Student;
import com.enums.SortDirection;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SampleTest {
    SampleDao dao = new SampleDaoImpl();

    List<Student> list;
    Student s1;
    Student s2; 
    Student s3;
    Student s4;
    Student s5;

    @BeforeEach  // before testing the each test case
    public void init(){
        s1 = new Student(1,"Nar", 23, "london");
        s2 = new Student(2, "Rav", 20, "surrey");
        s3 = new Student(3, "Pooj", 22, "london");
        s4 = new Student(4, "Poova", 21, "manchester");
        s5 = new Student(5, "anu", 25, "surrey");
        list = Arrays.asList(s1,s2,s3,s4,s5);

    }
    @Test
    void sampleTest(){
        Assertions.assertEquals(5,2+3);
        Assertions.assertEquals(6,dao.sum(2,4));
        Assertions.assertEquals(2,dao.sum(-2,4));
        Assertions.assertEquals(-6,dao.sum(-2,-4));
    }

    @Test
   public void computeGrade(){
        Assertions.assertEquals("List cannot be null or empty.",
                Assertions.assertThrows(InvalidListException.class,() -> dao.computeGrade(null)).getMessage());

        List<Double> list =List.of(34d,56d);
        Assertions.assertEquals("Number of Subjects should be between 3 and 7",
                Assertions.assertThrows(InvalidListException.class,() -> dao.computeGrade(list)).getMessage());

        List<Double> list1 =List.of(34d,56d,90D,34D,21D,67D,90D,89D,78D,91D);
        Assertions.assertEquals("Number of Subjects should be between 3 and 7",
                Assertions.assertThrows(InvalidListException.class,() -> dao.computeGrade(list1)).getMessage());

        List<Double> list2 = List.of(75d,86d, -45d);
        List<Double> list3 = List.of(75d,86d,54D,65D, 101d);
        Assertions.assertEquals("The marks should be between 1 and 100",
                Assertions.assertThrows(InvalidInputException.class,() -> dao.computeGrade(list2)).getMessage());

        Assertions.assertEquals("The marks should be between 1 and 100",
                Assertions.assertThrows(InvalidInputException.class,() -> dao.computeGrade(list3)).getMessage());

        List<Double> list4 = List.of(75d,86d,84D,65D );
        Assertions.assertEquals("A",dao.computeGrade(list4));

        List<Double> list5 = List.of(75d,86d,54D,65D );

        Assertions.assertEquals("B",dao.computeGrade(list5));

        List<Double> list6 = List.of(55d,56d,54D,65D);

        Assertions.assertEquals("C",dao.computeGrade(list6));
    }

    @Test
    public void getCityFromStudentList(){
        //checks for null
        Assertions.assertEquals("List cannot be null or empty",
                Assertions.assertThrows(InvalidListException.class,()->dao.getCityFromStudentList(null)).getMessage());

        //checks for empty list
       List<Student> l = new ArrayList<>();
       Assertions.assertEquals("List cannot be null or empty",
               Assertions.assertThrows(InvalidListException.class,()->dao.getCityFromStudentList(l)).getMessage());
        List<String> cities = Arrays.asList("london", "surrey","manchester" );

       Assertions.assertEquals(cities,dao.getCityFromStudentList(list));

    }

    @Test
    public void countStudentsByCity(){
        //checks for list is null
        Assertions.assertEquals("List cannot be null or empty",
                Assertions.assertThrows(InvalidListException.class,()->dao.countStudentsByCity(null,"london")).getMessage());
        //checks for empty list
        List<Student> l = new ArrayList<>();
        Assertions.assertEquals("List cannot be null or empty",
                Assertions.assertThrows(InvalidListException.class,()->dao.countStudentsByCity(l,"london")).getMessage());
         //checks for city value null
        Assertions.assertEquals("City cannot be null",
                Assertions.assertThrows(InvalidInputException.class,()-> dao.countStudentsByCity(list,null)).getMessage());
         //functional check
        Assertions.assertEquals(2,dao.countStudentsByCity(list,"london"));


        Assertions.assertEquals(2,dao.countStudentsByCity(list,"surrey"));


        Assertions.assertEquals(1,dao.countStudentsByCity(list,"manchester"));

    }

    @Test
    public void sortStudentByAge(){
        //checks for null
        Assertions.assertEquals("List cannot be null or empty",
                Assertions.assertThrows(InvalidListException.class,()->dao.sortStudentByAge(null, SortDirection.ASC)).getMessage());
        //checks for empty list
        List<Student> l = new ArrayList<>();
        Assertions.assertEquals("List cannot be null or empty",
                Assertions.assertThrows(InvalidListException.class,()->dao.sortStudentByAge(l,SortDirection.DESC)).getMessage());
        //checks for sorting direction null
        Assertions.assertEquals("Sorting Direction cannot be null ",
                Assertions.assertThrows(InvalidInputException.class,() -> dao.sortStudentByAge(list,null)).getMessage());

        //functional validation
         List<Student> sortedList =   Arrays.asList(s2,s4,s3,s1,s5);
        Assertions.assertEquals(sortedList,dao.sortStudentByAge(list,SortDirection.ASC));

        Assertions.assertEquals(sortedList.reversed(),dao.sortStudentByAge(list,SortDirection.DESC));


    }

}
