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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "PropertyAds")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PropertyAds.findAll", query = "SELECT p FROM PropertyAds p"),
    @NamedQuery(name = "PropertyAds.findByAdId", query = "SELECT p FROM PropertyAds p WHERE p.adId = :adId"),
    @NamedQuery(name = "PropertyAds.findByStartDate", query = "SELECT p FROM PropertyAds p WHERE p.startDate = :startDate"),
    @NamedQuery(name = "PropertyAds.findByEndDate", query = "SELECT p FROM PropertyAds p WHERE p.endDate = :endDate")})
public class PropertyAds implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "AdId")
    private Integer adId;
    @Column(name = "StartDate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date startDate;
    @Basic(optional = false)
    @NotNull
    @Column(name = "EndDate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date endDate;
    @JoinColumn(name = "PackageId", referencedColumnName = "PackageId")
    @ManyToOne(optional = false)
    private AdPackages packageId;
    @JoinColumn(name = "PropertyId", referencedColumnName = "PropertyId")
    @ManyToOne(optional = false)
    private Properties propertyId;

    public PropertyAds() {
    }

    public PropertyAds(Integer adId) {
        this.adId = adId;
    }

    public PropertyAds(Integer adId, Date endDate) {
        this.adId = adId;
        this.endDate = endDate;
    }

    public Integer getAdId() {
        return adId;
    }

    public void setAdId(Integer adId) {
        this.adId = adId;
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

    public AdPackages getPackageId() {
        return packageId;
    }

    public void setPackageId(AdPackages packageId) {
        this.packageId = packageId;
    }

    public Properties getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Properties propertyId) {
        this.propertyId = propertyId;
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
        if (!(object instanceof PropertyAds)) {
            return false;
        }
        PropertyAds other = (PropertyAds) object;
        if ((this.adId == null && other.adId != null) || (this.adId != null && !this.adId.equals(other.adId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.PropertyAds[ adId=" + adId + " ]";
    }
    
}
