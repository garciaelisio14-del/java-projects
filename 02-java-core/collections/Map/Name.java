public class Name implements Comparable<Name>{
    private String firstName, lastName;
    public Name(String firstName, String lastName){
        if (firstName == null || lastName == null)
            throw new NullPointerException();
            this.firstName = firstName;
            this.lastName = lastName;
    }

    public String firstName(){ return firstName;}
    public String lastName(){ return lastName;}

    @Override
    public boolean equals(Object o){
        if (!(o instanceof Name))
            return false;
        Name n = (Name)o;
        return firstName.equals(n.firstName) && lastName.equals(n.lastName);
    }

    @Override
    public int hashCode(){
        return 31 * firstName.hashCode() + lastName.hashCode();
    }

    public String toString(){
        return firstName + " " + lastName;
    }

    @Override
    public int compareTo(Name name){
        int cmp = lastName.compareTo(name.lastName);
        return (cmp != 0 ? cmp : firstName.compareTo(name.firstName));
    }
}
