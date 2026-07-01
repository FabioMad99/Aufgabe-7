package zoo;

public sealed interface Animal
        permits Bird, Fish, Reptile, Mammal {
}