package zoo;

import zoo.enclosure.Enclosure;

import java.util.*;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Zoo {

    private static final Logger logger = Logger.getLogger(Zoo.class.getName());

    private final List<Enclosure<? extends Animal>> enclosures = new ArrayList<>();

    private Stream<Animal> animalStream() {
        return enclosures.stream()
                .flatMap(e -> e.getInhabitants().stream());
    }

    public void addEnclosure(Enclosure<? extends Animal> enclosure) {
        logger.info("addEnclosure called: " + enclosure.getName());
        enclosures.add(enclosure);
        logger.fine("Total enclosures: " + enclosures.size());
    }

    public List<Enclosure<? extends Animal>> getEnclosures() {
        logger.info("getEnclosures called");
        logger.fine("Returning " + enclosures.size() + " enclosures");
        return List.copyOf(enclosures);
    }

    public Enclosure<? extends Animal> findEnclosureByName(String name) {
        logger.info("findEnclosureByName: " + name);

        Enclosure<? extends Animal> result = enclosures.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst()
                .orElse(null);

        if (result == null) {
            logger.warning("Enclosure not found: " + name);
        } else {
            logger.fine("Enclosure found: " + name);
        }

        return result;
    }

    public List<Animal> getAllAnimals() {
        logger.info("getAllAnimals called");

        List<Animal> result = animalStream().toList();
        logger.fine("Total animals: " + result.size());

        return result;
    }

    public List<Mammal> getAllMammals() {
        logger.info("getAllMammals called");

        List<Mammal> result = animalStream()
                .filter(Mammal.class::isInstance)
                .map(Mammal.class::cast)
                .toList();

        logger.fine("Total mammals: " + result.size());

        return result;
    }

    public List<Animal> getAnimalsByPredicate(Predicate<Animal> predicate) {
        logger.info("getAnimalsByPredicate called");

        List<Animal> result = animalStream()
                .filter(predicate)
                .toList();

        logger.fine("Filtered animals: " + result.size());

        return result;
    }

    private Map<String, Long> animalCountByType() {
        return animalStream()
                .collect(Collectors.groupingBy(
                        a -> a.getClass().getSimpleName(),
                        Collectors.counting()
                ));
    }

    public Map<String, Long> countAnimalsByType() {
        logger.info("countAnimalsByType called");

        Map<String, Long> result = animalCountByType();
        logger.fine("Types counted: " + result.size());

        return result;
    }

    public List<Enclosure<? extends Animal>> getOvercrowdedEnclosures(int limit) {
        logger.info("getOvercrowdedEnclosures called with limit " + limit);

        List<Enclosure<? extends Animal>> result = enclosures.stream()
                .filter(e -> e.getInhabitants().size() > limit)
                .toList();

        if (result.isEmpty()) {
            logger.fine("No overcrowded enclosures found");
        } else {
            logger.warning("Overcrowded enclosures found: " + result.size());
        }

        return result;
    }

    public String summary() {
        logger.info("summary called");

        long totalAnimals = animalStream().count();

        String details = animalCountByType().entrySet().stream()
                .map(e -> e.getValue() + " " + e.getKey())
                .collect(Collectors.joining(", "));

        String result = "Zoo mit " + enclosures.size()
                + " Gehegen und " + totalAnimals
                + " Tieren: " + details;

        logger.fine("Summary generated");

        return result;
    }
}