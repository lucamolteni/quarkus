package org.acme.nosql;

import jakarta.data.repository.Repository;

import org.eclipse.jnosql.mapping.NoSQLRepository;

@Repository(provider = "Eclipse_JNoSQL")
public interface CustomerRepository extends NoSQLRepository<Customer, String> {
}
