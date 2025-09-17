package com.sasy.tgccodes.entities;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;

@Entity
public class Code {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String code;

    private String expansion;
    @Column(unique = true, nullable = false)
    private String photoUrl;


    @Column
    private Boolean validity = false;

    public Code(String code, String expansion, String photoUrl, Boolean validity) {
        this.code = code;
        this.expansion = expansion;
        this.photoUrl = photoUrl;
        this.validity = (validity != null) ? validity : false; // fallback
    }

    public Code() {

    }


    public Boolean getValidity() {
        return validity;
    }

    public void setValidity(Boolean validity) {
        this.validity = validity;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public String getExpansion() {
        return expansion;
    }

    public void setExpansion(String expansion) {
        this.expansion = expansion;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


}