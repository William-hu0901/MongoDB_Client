package org.daodao.jdbc.util;

/**
 * Application constants for MongoDB Client project.
 * All database configurations should be loaded from external files.
 */
public class Constants {
    
    public static final String MONGODB_CONNECTION_STRING_PROPERTY = "mongodb.connection.string";
    public static final String MONGODB_DATABASE_NAME_PROPERTY = "mongodb.database.name";
    public static final String MONGODB_COLLECTION_NAME_PROPERTY = "mongodb.collection.name";
    
    public static final String DEFAULT_MONGODB_CONNECTION_STRING = "mongodb://localhost:27017";
    public static final String DEFAULT_DATABASE_NAME = "testdb";
    public static final String DEFAULT_COLLECTION_NAME = "users";
    
}
