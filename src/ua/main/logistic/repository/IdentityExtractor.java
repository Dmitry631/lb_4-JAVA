package ua.main.logistic.repository;

@FunctionalInterface
public interface IdentityExtractor<T> {
    /**
     * @param item item
     * @return UID
     */
    Object getIdentity(T item);
}
