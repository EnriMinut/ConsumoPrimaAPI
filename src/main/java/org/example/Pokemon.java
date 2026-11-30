package org.example;

import java.util.List;

//crea una classe con gia get e set, ce gia il toString(); e serializza e deserializza in automatico
public record Pokemon(int id, String name, List<Types> types) {
    @Override
    public String toString() {
        return id + " " + name + " " + types.toString();
    }

}
