/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "Advertisements")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Advertisements.findAll", query = "SELECT a FROM Advertisements a"),
    @NamedQuery(name = "Advertisements.findByAdId", query = "SELECT a FROM Advertisements a WHERE a.adId = :adId"),
    @NamedQuery(name = "Advertisements.findByTitle", query = "SELECT a FROM Advertisements a WHERE a.title = :title"),
    @NamedQuery(name = "Advertisements.findByImageUrl", query = "SELECT a FROM Advertisements a WHERE a.imageUrl = :imageUrl"),
    @NamedQuery(name = "Advertisements.findByTargetUrl", query = "SELECT a FROM Advertisements a WHERE a.targetUrl = :targetUrl"),
    @NamedQuery(name = "Advertisements.findByPosition", query = "SELECT a FROM Advertisements a WHERE a.position = :position"),
    @NamedQuery(name = "Advertisements.findByStartDate", query = "SELECT a FROM Advertisements a WHERE a.startDate = :startDate"),
    @NamedQuery(name = "Advertisements.findByEndDate", query = "SELECT a FROM Advertisements a WHERE a.endDate = :endDate"),
    @NamedQuery(name = "Advertisements.findByIsActive", query = "SELECT a FROM Advertisements a WHERE a.isActive = :isActive"),
    @NamedQuery(name = "Advertisements.findByCreatedAt", query = "SELECT a FROM Advertisements a WHERE a.createdAt = :createdAt")})
public class Advertisements implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "AdId")
    private Integer adId;
    @Size(max = 200)
    @Column(name = "Title")
    private String title;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "ImageUrl")
    private String imageUrl;
    @Size(max = 255)
    @Column(name = "TargetUrl")
    private String targetUrl;
    @Size(max = 50)
    @Column(name = "Position")
    private String position;
    @Column(name = "StartDate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date startDate;
    @Column(name = "EndDate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date endDate;
    @Column(name = "IsActive")
    private Boolean isActive;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    public Advertisements() {
    }

    public Advertisements(Integer adId) {
        this.adId = adId;
    }

    public Advertisements(Integer adId, String imageUrl) {
        this.adId = adId;
        this.imageUrl = imageUrl;
    }

    public Integer getAdId() {
        return adId;
    }

    public void setAdId(Integer adId) {
        this.adId = adId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getTargetUrl() {
        return targetUrl;
    }

    public void setTargetUrl(String targetUrl) {
        this.targetUrl = targetUrl;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (adId != null ? adId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Advertisements)) {
            return false;
        }
        Advertisements other = (Advertisements) object;
        if ((this.adId == null && other.adId != null) || (this.adId != null && !this.adId.equals(other.adId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.Advertisements[ adId=" + adId + " ]";
    }
    
}
