package org.daodao.jdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.bson.Document;
import org.daodao.jdbc.connectors.MongoConnector;
import org.daodao.jdbc.exceptions.MongoException;
import org.daodao.jdbc.exceptions.PropertyException;


import java.util.List;

public class JdbcClientMain {
    
    private static final Logger log = LoggerFactory.getLogger(JdbcClientMain.class);

    public static void main(String[] args) {
        new JdbcClientMain().run();
    }

    private void run() {
        try {
            actionOnMongoDB();
        } catch (Exception e) {
            log.error("Application error: ", e);
        }
    }
    
    private void actionOnMongoDB() {
        MongoConnector mongoConnector = null;
        try {
            mongoConnector = new MongoConnector();
            mongoConnector.connect();
            log.info("Successfully connected to MongoDB database.");
            
            if (mongoConnector.isDatabaseEmpty()) {
                log.info("Database is empty, initializing with sample data...");
                mongoConnector.initializeDatabase();
                log.info("Database initialized successfully.");
            }
            
            List<Document> allDocuments = mongoConnector.findAllDocuments();
            log.info("Total documents in database: {}", allDocuments.size());
            
            for (Document doc : allDocuments) {
                log.info("Document: Name={}, Email={}, Age={}, City={}", 
                        doc.getString("name"), 
                        doc.getString("email"), 
                        doc.getInteger("age"), 
                        doc.getString("city"));
            }
            
            Document johnDoc = mongoConnector.findDocumentByEmail("john.doe@example.com");
            if (johnDoc != null) {
                log.info("Found John Doe: {}", johnDoc.toJson());
                
                boolean updated = mongoConnector.updateDocumentByEmail("john.doe@example.com", "Boston", 31);
                if (updated) {
                    log.info("Successfully updated John Doe's information");
                }
            }
            
            List<Document> youngUsers = mongoConnector.findDocumentsByAgeRange(20, 30);
            log.info("Found {} users aged between 20-30", youngUsers.size());
            
        } catch (MongoException e) {
            log.error("MongoDB error occurred: ", e);
        } catch (Exception e) {
            log.error("Unexpected error occurred with MongoDB: ", e);
        } finally {
            if (mongoConnector != null) mongoConnector.disconnect();
        }
    }
    

}