db.createCollection("schema_products", {
  validator: {
    $jsonSchema: {
      bsonType: "object",
      required: ["name", "category", "color", "price", "quantity"],
      properties: {
        name: { bsonType: "string" },
        category: { enum: ["fruit", "vegetable"] },
        color: { bsonType: "string" },
        price: { bsonType: "double" },
        quantity: { bsonType: "int" },
        acidites: { bsonType: "string"},  //future element
        }
      }
    }
  }
)