package fr.diginamic;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class DemoMongoApplication {


        public static void main(String[] args) throws IOException {
            Properties props = new Properties();
            InputStream input = DemoMongoApplication.class
                    .getClassLoader()
                    .getResourceAsStream("application.properties");
            props.load(input);

            String host = props.getProperty("mongodb.host");
            String dbName = props.getProperty("mongodb.database");
            String collName = props.getProperty("mongodb.collection");


            String uri = "mongodb://" + host + "/";


            MongoManager mongoManager = new MongoManager(uri, dbName, collName);


            // Utilisation
            System.out.println(mongoManager.listDatabases());

        /** Ajout d'un fruit
         * A. Insérer des documents
         * Insérez de nouveaux fruits et légumes dans la collection products.**/

            Document fruits1 =new Document("name", "Fruit du dragon ")
                    .append("category","Asiatique")
                    .append("color","multi")
                    .append("price",1.99)
                    .append("quantity",10);
            Map<String, Object> newFruit=mongoManager.createOneDocument(fruits1);
            System.out.println(newFruit);

            /**
            B. Mettre à jour des documents
            1. Mettez à jour le prix et la quantité d'un produit spécifique.
             **/

            Map<String, Object> updatedOne = mongoManager.updateOneDocument(
                    new Document("name", "Fruit du dragon "),
                    new Document("$set", new Document("price", 31))
            );
            System.out.println("update_one_document: " + updatedOne);


            /**2. Ajoutez une nouvelle propriété à un produit existant.
              **/
            Map<String, Object> updatedOne2 = mongoManager.updateOneDocument(
                    new Document("name", "Fruit du dragon "),
                    new Document("$set", new Document("acidites", "moyen"))
            );
            /**2. Supprimer une nouvelle propriété à un produit existant.
             **/
            Map<String, Object> updatedOne3 = mongoManager.updateOneDocument(
                    new Document("name", "Fruit du dragon"),
                    new Document("$unset", new Document("acidites", ""))
            );
            /**C. Manipuler des tableaux
             1. Ajoutez un élément à un tableau. document Apple ajouter 'alternative_colors' ; 'Green'.**/

            Map<String, Object> ajoutTableau= mongoManager.updateOneDocument(
                    new Document("name", "Apple"),
                    new Document("$addToSet",
                            new Document("alternative_colors", "Green"))
            );
            /**Ajout de plusieur élément au tableau.**/

            Map<String, Object> updateAlt2 = mongoManager.updateOneDocument(
                    new Document("name", "Apple"),
                    new Document("$addToSet",
                            new Document("alternative_colors",
                                    new Document("$each",
                                            Arrays.asList("Blue","Red", "Purple"))))
            );

            /**Suppression d'un élément d'un tableau.**/
            Map<String, Object> updateAlt3 = mongoManager.updateOneDocument(
                    new Document("name", "Apple"),
                    new Document("$pull",
                            new Document("alternative_colors", "Purple"))
            );
            /**Suppression du dernier élément d'un tableau.**/
            Map<String, Object> updateAlt4 = mongoManager.updateOneDocument(
                    new Document("name", "Apple"),
                    new Document("$pop",
                            new Document("alternative_colors", 1))
            );
        /** D. Supprimer des documents
         1. Supprimez un fruit spécifique grâce à son _id de la collection products.**/

            Map<String, Object> deleteById = mongoManager.deleteOneDocument(
                    new Document("_id", new ObjectId("693c1c5e1b73df24cf007bc4"))
            );

           /** Supprimez tous les fruits qui ont la color "multi".**/
            Map<String, Object> deleteGreen = mongoManager.deleteManyDocuments(
                    new Document("color", "multi")
            );
            /**E. Requêtes de recherche
             1. Recherchez tous les produits de couleur rouge.**/

            List<Document> rouges = mongoManager.readManyDocuments(
                    new Document("color", "Red")
            );
            System.out.println(rouges);

            /** 2. Recherchez tous les produits dont le prix est inférieur à 2.00.**/

            List<Document> moins2 = mongoManager.readManyDocuments(
                    new Document("price", new Document("$lt",2.00))
            );
            System.out.println(moins2);

            /** 3. Recherchez le fruit qui à la plus grande quantité.**/

            mongoManager.closeConnection();
        }

    }



