/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entities;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "AdPackages")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AdPackages.findAll", query = "SELECT a FROM AdPackages a"),
    @NamedQuery(name = "AdPackages.findByPackageId", query = "SELECT a FROM AdPackages a WHERE a.packageId = :packageId"),
    @NamedQuery(name = "AdPackages.findByPackageName", query = "SELECT a FROM AdPackages a WHERE a.packageName = :packageName"),
    @NamedQuery(name = "AdPackages.findByPrice", query = "SELECT a FROM AdPackages a WHERE a.price = :price"),
    @NamedQuery(name = "AdPackages.findByDurationDays", query = "SELECT a FROM AdPackages a WHERE a.durationDays = :durationDays"),
    @NamedQuery(name = "AdPackages.findByPriorityScore", query = "SELECT a FROM AdPackages a WHERE a.priorityScore = :priorityScore"),
    @NamedQuery(name = "AdPackages.findByDescription", query = "SELECT a FROM AdPackages a WHERE a.description = :description")})
public class AdPackages implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PackageId")
    private Integer packageId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "PackageName")
    private String packageName;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "Price")
    private BigDecimal price;
    @Basic(optional = false)
    @NotNull
    @Column(name = "DurationDays")
    private int durationDays;
    @Column(name = "PriorityScore")
    private Integer priorityScore;
    @Size(max = 500)
    @Column(name = "Description")
    private String description;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private Collection<PropertyAds> propertyAdsCollection;

    public AdPackages() {
    }

    public AdPackages(Integer packageId) {
        this.packageId = packageId;
    }

    public AdPackages(Integer packageId, String packageName, BigDecimal price, int durationDays) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.price = price;
        this.durationDays = durationDays;
    }

    public Integer getPackageId() {
        return packageId;
    }

    public void setPackageId(Integer packageId) {
        this.packageId = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public Integer getPriorityScore() {
        return priorityScore;
    }

    public void setPriorityScore(Integer priorityScore) {
        this.priorityScore = priorityScore;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @XmlTransient
    public Collection<PropertyAds> getPropertyAdsCollection() {
        return propertyAdsCollection;
    }

    public void setPropertyAdsCollection(Collection<PropertyAds> propertyAdsCollection) {
        this.propertyAdsCollection = propertyAdsCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (packageId != null ? packageId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AdPackages)) {
            return false;
        }
        AdPackages other = (AdPackages) object;
        if ((this.packageId == null && other.packageId != null) || (this.packageId != null && !this.packageId.equals(other.packageId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.AdPackages[ packageId=" + packageId + " ]";
    }
    
}
