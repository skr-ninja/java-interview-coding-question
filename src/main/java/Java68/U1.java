package Java68;

import java.util.Objects;

public class U1 {
    public String name;

    public U1(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        U1 u1 = (U1) object;
        return Objects.equals(name, u1.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
