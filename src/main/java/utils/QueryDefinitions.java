package utils;

import org.bson.conversions.Bson;


public class QueryDefinitions {
    private String category;
    private String collectionName;
    private Bson filter;
    private Bson projection;
    private Bson sort;

    public  QueryDefinitions(String category, String collectionName, Bson filter, Bson projection, Bson sort) {
        this.category = category;
        this.collectionName = collectionName;
        this.filter = filter;
        this.projection = projection;
        this.sort = sort;
    }


    public String getCategories(){
        return category;
    }
    public String getCollectionNames(){
        System.out.println(collectionName);
        return collectionName;
    }
  public  Bson getFilters(){
        return  filter;
  }
    public  Bson getProjection(){
        return  projection;
    }
    public  Bson getSorts(){
        return  sort;
    }
}
