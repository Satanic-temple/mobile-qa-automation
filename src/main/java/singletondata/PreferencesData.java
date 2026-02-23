package singletondata;


import Pojo.API.preferences.Category;
import Pojo.API.preferences.Preference;
import Pojo.API.preferences.PreferencesResponse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PreferencesData {

    PreferencesResponse preferencesResponse;

    private static final ThreadLocal<PreferencesData> instance = new ThreadLocal<>();

    private PreferencesData(){}

    public static PreferencesData getInstance(){
        if(instance.get()==null){
            instance.set(new PreferencesData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public PreferencesResponse getPreferencesResponse(){
        return preferencesResponse;
    }

    public void setPreferencesResponse(PreferencesResponse preferencesResponse){
        this.preferencesResponse = preferencesResponse;
    }

    public List<String> getEnabledCategoryIds() {
        if(getPreferencesResponse() == null || getPreferencesResponse().getPreferences() == null){
            return Collections.emptyList();
        }
        return getPreferencesResponse().getPreferences().stream().filter(p->p.getCategories() != null)
        .flatMap(p->p.getCategories().stream().filter(c->c.getEnabled() != null && c.getEnabled()))
        .map(Category::getId)
        .collect(Collectors.toList());
    }


}



