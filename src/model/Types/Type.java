package model.Types;

import model.Values.Value;

//define an interface when you want to describe a family of behaviors that multiple classes can share
public interface Type {
    boolean equals(Object another);
    String toString();
    Value default_value();
}
