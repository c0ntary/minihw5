public class Person {
    private final String name;
    private final int age;
    private final double salary;

    private Person(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.salary = builder.salary;
    }

    public static class Builder {
        private String name;
        private int age;
        private double salary;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setSalary(double salary) {
            this.salary = salary;
            return this;
        }

        public Person build() {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Имя не может быть пустым");
            }
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Возраст некорректен");
            }
            if (salary < 0) {
                throw new IllegalArgumentException("Зарплата не может быть отрицательной");
            }
            return new Person(this);
        }
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return name + " | " + age + " | " + salary;
    }
}
