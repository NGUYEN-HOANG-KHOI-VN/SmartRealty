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
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "Features")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Features.findAll", query = "SELECT f FROM Features f"),
    @NamedQuery(name = "Features.findByFeatureId", query = "SELECT f FROM Features f WHERE f.featureId = :featureId"),
    @NamedQuery(name = "Features.findByFeatureName", query = "SELECT f FROM Features f WHERE f.featureName = :featureName"),
    @NamedQuery(name = "Features.findByFeatureSlug", query = "SELECT f FROM Features f WHERE f.featureSlug = :featureSlug")})
public class Features implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "FeatureId")
    private Integer featureId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "FeatureName")
    private String featureName;
    @Size(max = 50)
    @Column(name = "FeatureSlug")
    private String featureSlug;
    @JoinTable(name = "PropertyFeature", joinColumns = {
        @JoinColumn(name = "FeatureId", referencedColumnName = "FeatureId")}, inverseJoinColumns = {
        @JoinColumn(name = "PropertyId", referencedColumnName = "PropertyId")})
    @ManyToMany
    private Collection<Properties> propertiesCollection;

    public Features() {
    }

    public Features(Integer featureId) {
        this.featureId = featureId;
    }

    public Features(Integer featureId, String featureName) {
        this.featureId = featureId;
        this.featureName = featureName;
    }

    public Integer getFeatureId() {
        return featureId;
    }

    public void setFeatureId(Integer featureId) {
        this.featureId = featureId;
    }

    public String getFeatureName() {
        return featureName;
    }

    public void setFeatureName(String featureName) {
        this.featureName = featureName;
    }

    public String getFeatureSlug() {
        return featureSlug;
    }

    public void setFeatureSlug(String featureSlug) {
        this.featureSlug = featureSlug;
    }

    @XmlTransient
    public Collection<Properties> getPropertiesCollection() {
        return propertiesCollection;
    }

    public void setPropertiesCollection(Collection<Properties> propertiesCollection) {
        this.propertiesCollection = propertiesCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (featureId != null ? featureId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Features)) {
            return false;
        }
        Features other = (Features) object;
        if ((this.featureId == null && other.featureId != null) || (this.featureId != null && !this.featureId.equals(other.featureId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.Features[ featureId=" + featureId + " ]";
    }
    
}
