package CreationalDesignPattern.singleton;

/**
 * Created by rishikapoor on 06/12/2016.
 * Enum class is a special type of Java Class which contains constants, Enum is inherently serializable
 * we don't need to implement serializable interface.
 * Enum has a private implicit constructor which instantiates INSTANCE when Enum Class is called
 */
public enum EnumSingleton { // changed "class" to enum
    INSTANCE; // Semi Colon required when new attributes and Methods are added
    private int id;
    private String name;
    EnumSingleton() {} // removed "public"
    public int getId() {
        return id;
    }
    public void setId( int id ) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName( String name ) {
        this.name = name;
    }

    public static void main(String args[])
    {
        EnumSingleton.INSTANCE.setName("Rishi");
        System.out.println(EnumSingleton.INSTANCE.getName());
    }
}
