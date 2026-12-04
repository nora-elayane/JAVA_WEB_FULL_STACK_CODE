package service ;

import model.Document;

import java.util.*;

public class Depot<T extends Document>{
    private final Map<String , T> indexId = new HashMap<>() ;
            private final NavigableMap<String  , List<T>> indexTitre = new TreeMap<>(String.CASE_INSENSITIVE_ORDER) ;

            public void ajouter(T doc) {
                indexId.put(T.getId() , doc) ;
                indexTitre.put()
            }
        }