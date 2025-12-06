public class NewPerson {
    protected String fullName;
    protected int registrationNumber;
    protected String email;
    /**
     * Constructor
     * @param fn FullName
     * @param rn RegistrationNumber
     * @param email Email Id
     */
    public NewPerson(String fn,int rn,String email)
    {
        this.fullName = fn;
        this.registrationNumber = rn;
        this.email = email;
    }
    public NewPerson()
    {
    }
    //Using getter and setter for all 3 attributes
    public String getFullName()
    {
        return fullName;
    }

    public void setFullName(String fn)
    {
        this.fullName = fn;
    }

    public int getRegistrationNumber()
    {
        return registrationNumber;
    }
    public void setRegistrationNumber(int rn)
    {
        this.registrationNumber = rn;
    }

    public String getEmail()
    {
        return email;
    }
    public void setEmail(String email)
    {
        this.email = email;
    }

}
