package interview;

public class Employee {

        int id;
        String name;
        public int getId() {
            return id;
        }
        public void setId(int id) {
            this.id = id;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object obj) {
            if(this==obj)
                return true;
            if(obj==null ||getClass() !=obj.getClass())
                return false;

            Employee e=(Employee)obj;
            return  (this.getId()==e.getId());
        }

        public int hashCode() {
            return getId();
        }
    }

