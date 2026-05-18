package com.shop.electronicshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Data
@MappedSuperclass
public abstract class BaseEntity {
    @Temporal(TemporalType.TIMESTAMP)//yyyy-MM-dd
    @Column(name = "created")
    @CreationTimestamp
    private Date created;

    @Column(name = "creator")
    private String creator;

    @Temporal(TemporalType.TIMESTAMP)
    @UpdateTimestamp
    @Column(name = "updated")
    private Date updated;

    @Column(name = "updater")
    private String updater;

    @PrePersist
    public void onCreate() {
        this.creator = this.getUsername();
    }

    @PreUpdate
    public void onUpdate() {
        this.updater = this.getUsername();
    }

    private String getUsername() {
//        return  ((User) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        return "";
    }

}
