package ua.main.logistic.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class GenericRepository<T> {
    private static final Logger LOGGER = Logger.getLogger(GenericRepository.class.getName());

    private final List<T> items = new ArrayList<>();
    private final IdentityExtractor<T> extractor;

    public GenericRepository(IdentityExtractor<T> extractor) {
        this.extractor = extractor;
    }

    public boolean add(T item) {
        if(item == null)
            return false;

        Object identity = extractor.getIdentity(item);


        if (findByIdentity(identity).isPresent()) {
            LOGGER.warning("Try add duplicate: " + identity);
            return false;
        }

        items.add(item);
        LOGGER.info("ADD element. ID: " + identity);
        return true;
    }

    public boolean remove(T item) {
        boolean removed = items.remove(item);
        if (removed) {
            LOGGER.info("Delete element: " + item);
        } else {
            LOGGER.warning("Try remove absent item: " + item);
        }
        return removed;
    }

    public List<T> getAll() {
        LOGGER.info("Copy array (" + items.size() + " it.)");
        return new ArrayList<>(items);
    }

    public Optional<T> findByIdentity(Object identity) {
        LOGGER.info("Search item by ID: " + identity);


        return items.stream()
                .filter(item -> extractor.getIdentity(item).equals(identity))
                .findFirst();
    }
}