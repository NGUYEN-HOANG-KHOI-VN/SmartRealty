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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "Projects")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Projects.findAll", query = "SELECT p FROM Projects p"),
    @NamedQuery(name = "Projects.findByProjectId", query = "SELECT p FROM Projects p WHERE p.projectId = :projectId"),
    @NamedQuery(name = "Projects.findByProjectName", query = "SELECT p FROM Projects p WHERE p.projectName = :projectName"),
    @NamedQuery(name = "Projects.findByDescription", query = "SELECT p FROM Projects p WHERE p.description = :description"),
    @NamedQuery(name = "Projects.findByAddress", query = "SELECT p FROM Projects p WHERE p.address = :address"),
    @NamedQuery(name = "Projects.findByTotalArea", query = "SELECT p FROM Projects p WHERE p.totalArea = :totalArea"),
    @NamedQuery(name = "Projects.findByBuildingArea", query = "SELECT p FROM Projects p WHERE p.buildingArea = :buildingArea"),
    @NamedQuery(name = "Projects.findByConstructionDate", query = "SELECT p FROM Projects p WHERE p.constructionDate = :constructionDate"),
    @NamedQuery(name = "Projects.findByCompletionDate", query = "SELECT p FROM Projects p WHERE p.completionDate = :completionDate"),
    @NamedQuery(name = "Projects.findByStatus", query = "SELECT p FROM Projects p WHERE p.status = :status"),
    @NamedQuery(name = "Projects.findByLegalStatus", query = "SELECT p FROM Projects p WHERE p.legalStatus = :legalStatus"),
    @NamedQuery(name = "Projects.findByPriceRange", query = "SELECT p FROM Projects p WHERE p.priceRange = :priceRange"),
    @NamedQuery(name = "Projects.findByProjectLogo", query = "SELECT p FROM Projects p WHERE p.projectLogo = :projectLogo"),
    @NamedQuery(name = "Projects.findByProjectMapUrl", query = "SELECT p FROM Projects p WHERE p.projectMapUrl = :projectMapUrl"),
    @NamedQuery(name = "Projects.findByCreatedAt", query = "SELECT p FROM Projects p WHERE p.createdAt = :createdAt")})
public class Projects implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ProjectId")
    private Integer projectId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "ProjectName")
    private String projectName;
    @Size(max = 2147483647)
    @Column(name = "Description")
    private String description;
    @Size(max = 255)
    @Column(name = "Address")
    private String address;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "TotalArea")
    private Double totalArea;
    @Column(name = "BuildingArea")
    private Double buildingArea;
    @Column(name = "ConstructionDate")
    @Temporal(TemporalType.DATE)
    private Date constructionDate;
    @Column(name = "CompletionDate")
    @Temporal(TemporalType.DATE)
    private Date completionDate;
    @Size(max = 50)
    @Column(name = "Status")
    private String status;
    @Size(max = 255)
    @Column(name = "LegalStatus")
    private String legalStatus;
    @Size(max = 100)
    @Column(name = "PriceRange")
    private String priceRange;
    @Size(max = 255)
    @Column(name = "ProjectLogo")
    private String projectLogo;
    @Size(max = 255)
    @Column(name = "ProjectMapUrl")
    private String projectMapUrl;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @JoinColumn(name = "LocationId", referencedColumnName = "LocationId")
    @ManyToOne(optional = false)
    private Locations locationId;
    @JoinColumn(name = "UserId", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users userId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "projectId")
    private Collection<ProjectImages> projectImagesCollection;
    @OneToMany(mappedBy = "targetProjectId")
    private Collection<Reviews> reviewsCollection;

    public Projects() {
    }

    public Projects(Integer projectId) {
        this.projectId = projectId;
    }

    public Projects(Integer projectId, String projectName) {
        this.projectId = projectId;
        this.projectName = projectName;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getTotalArea() {
        return totalArea;
    }

    public void setTotalArea(Double totalArea) {
        this.totalArea = totalArea;
    }

    public Double getBuildingArea() {
        return buildingArea;
    }

    public void setBuildingArea(Double buildingArea) {
        this.buildingArea = buildingArea;
    }

    public Date getConstructionDate() {
        return constructionDate;
    }

    public void setConstructionDate(Date constructionDate) {
        this.constructionDate = constructionDate;
    }

    public Date getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(Date completionDate) {
        this.completionDate = completionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLegalStatus() {
        return legalStatus;
    }

    public void setLegalStatus(String legalStatus) {
        this.legalStatus = legalStatus;
    }

    public String getPriceRange() {
        return priceRange;
    }

    public void setPriceRange(String priceRange) {
        this.priceRange = priceRange;
    }

    public String getProjectLogo() {
        return projectLogo;
    }

    public void setProjectLogo(String projectLogo) {
        this.projectLogo = projectLogo;
    }

    public String getProjectMapUrl() {
        return projectMapUrl;
    }

    public void setProjectMapUrl(String projectMapUrl) {
        this.projectMapUrl = projectMapUrl;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Locations getLocationId() {
        return locationId;
    }

    public void setLocationId(Locations locationId) {
        this.locationId = locationId;
    }

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
    }

    @XmlTransient
    public Collection<ProjectImages> getProjectImagesCollection() {
        return projectImagesCollection;
    }

    public void setProjectImagesCollection(Collection<ProjectImages> projectImagesCollection) {
        this.projectImagesCollection = projectImagesCollection;
    }

    @XmlTransient
    public Collection<Reviews> getReviewsCollection() {
        return reviewsCollection;
    }

    public void setReviewsCollection(Collection<Reviews> reviewsCollection) {
        this.reviewsCollection = reviewsCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (projectId != null ? projectId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Projects)) {
            return false;
        }
        Projects other = (Projects) object;
        if ((this.projectId == null && other.projectId != null) || (this.projectId != null && !this.projectId.equals(other.projectId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.Projects[ projectId=" + projectId + " ]";
    }
    
}
