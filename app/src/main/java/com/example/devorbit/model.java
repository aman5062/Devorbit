package com.example.devorbit;

public class model {
    String Image;
    String discription;
    String title;

    public model(String image, String discription, String title, String video) {
        Image = image;
        this.discription = discription;
        this.title = title;
        this.video = video;
    }

    String video;

    public model() {
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }

    public String getDiscription() {
        return discription;
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }
}
