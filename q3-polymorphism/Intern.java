// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 3: Polymorphism

class Intern extends Employee {
    public Intern(String name, String id) { super(name, id, 1200); }
    @Override public String getRole() { return "Intern"; } 
}