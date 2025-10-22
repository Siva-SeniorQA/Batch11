import org.testng.annotations.*;

public class Annotations {

@BeforeTest
void display()
    {
        System.out.println("beforeTest Sucessfully ");
    }
    @BeforeSuite
    void display1()
    {
        System.out.println("beforesuite Sucessfully ");
    }
    @Test
    void test()
    {
        System.out.println("Test Sucessfully ");
    }
    @BeforeClass
    void display2()
    {
        System.out.println("beforeClass Sucessfully ");
    }
@BeforeMethod
    void display3()
    {
        System.out.println("Beforemethod Sucessfully ");
    }
@AfterSuite
    void display4()
    {
        System.out.println("AfterSuite Sucessfully ");
    }
@AfterTest
    void display5()
    {
        System.out.println("AfterTest Sucessfully ");
    }
@AfterClass
    void display6()
    {
        System.out.println("AfterClass Sucessfully ");
    }
    @AfterMethod
    void display7()
    {
        System.out.println("AfterMethod Sucessfully ");
    }
}
