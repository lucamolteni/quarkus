package org.acme.sql;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.acme.nosql.CustomerRepository;

import io.quarkus.arc.Unremovable;

@Unremovable
@ApplicationScoped
public class Library {
    @Inject
    Book.Repository books;

    @Inject
    CustomerRepository customers;
}
