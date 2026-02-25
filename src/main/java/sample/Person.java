package sample;

public class Person {
    String name;
    String emailId;
    String gender;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    Person(Builder builder) {
        this.name = builder.name;
        this.emailId = builder.emailId;
        this.gender = builder.gender;
    }


    public static class Builder {
        String name;
        String emailId;
        String gender;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setEmailId(String emailId) {
            this.emailId = emailId;
            return this;
        }

        public Builder setGender(String gender) {
            this.gender = gender;
            return this;
        }

        public Person build() {

            return new Person(this);
        }

    }
}
