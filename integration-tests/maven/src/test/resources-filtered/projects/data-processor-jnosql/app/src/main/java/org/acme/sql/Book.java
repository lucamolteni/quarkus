package org.acme.sql;

import jakarta.persistence.Entity;

import io.quarkus.data.hibernate.ManagedEntity;
import io.quarkus.data.hibernate.ManagedRepository;

@Entity
public class Book extends ManagedEntity {
    public String title;

    public interface Repository extends ManagedRepository<Book> {
    }
}
