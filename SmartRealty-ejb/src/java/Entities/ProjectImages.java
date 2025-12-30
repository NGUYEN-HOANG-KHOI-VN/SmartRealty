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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "ProjectImages")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ProjectImages.findAll", query = "SELECT p FROM ProjectImages p"),
    @NamedQuery(name = "ProjectImages.findByImageId", query = "SELECT p FROM ProjectImages p WHERE p.imageId = :imageId"),
    @NamedQuery(name = "ProjectImages.findByImageUrl", query = "SELECT p FROM ProjectImages p WHERE p.imageUrl = :imageUrl"),
    @NamedQuery(name = "ProjectImages.findByCaption", query = "SELECT p FROM ProjectImages p WHERE p.caption = :caption")})
public class ProjectImages implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ImageId")
    private Integer imageId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "ImageUrl")
    private String imageUrl;
    @Size(max = 255)
    @Column(name = "Caption")
    private String caption;
    @JoinColumn(name = "ProjectId", referencedColumnName = "ProjectId")
    @ManyToOne(optional = false)
    private Projects projectId;

    public ProjectImages() {
    }

    public ProjectImages(Integer imageId) {
        this.imageId = imageId;
    }

    public ProjectImages(Integer imageId, String imageUrl) {
        this.imageId = imageId;
        this.imageUrl = imageUrl;
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public Projects getProjectId() {
        return projectId;
    }

    public void setProjectId(Projects projectId) {
        this.projectId = projectId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (imageId != null ? imageId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ProjectImages)) {
            return false;
        }
        ProjectImages other = (ProjectImages) object;
        if ((this.imageId == null && other.imageId != null) || (this.imageId != null && !this.imageId.equals(other.imageId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.ProjectImages[ imageId=" + imageId + " ]";
    }
    
}
