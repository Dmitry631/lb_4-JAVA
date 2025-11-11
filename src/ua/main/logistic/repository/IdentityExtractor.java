package ua.main.logistic.repository;

@FunctionalInterface
public interface IdentityExtractor<T> {
    /**
     * @param item об'єкт
     * @return унікальний ідентифікатор (наприклад, String, Integer, UUID)
     */
    Object getIdentity(T item);
}
