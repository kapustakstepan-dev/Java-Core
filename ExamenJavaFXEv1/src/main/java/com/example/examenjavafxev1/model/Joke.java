package com.example.examenjavafxev1.model;

public class Joke {
    private boolean favorite;
    private String value;

    public Joke(String value) {
        this.value = value;
    }


    @Override
    public String toString() {
        return "Joke = "+value;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
