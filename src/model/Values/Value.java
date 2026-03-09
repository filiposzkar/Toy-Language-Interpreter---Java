package model.Values;

import model.Types.Type;

public interface Value {
    Type get_type();
    boolean equal(Object another);
}
