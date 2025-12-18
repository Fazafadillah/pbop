
package P10;

public class No3 {

    static class SuperClass {
        protected String data="Ini data superclass";

        public void tampil(){
            System.out.println(data);
        }
    }

    static class SubClass extends SuperClass {

        public void tampil(){
            System.out.println("Override -> "+data);
        }
    }
}
