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
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "PropertyComments")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PropertyComments.findAll", query = "SELECT p FROM PropertyComments p"),
    @NamedQuery(name = "PropertyComments.findByPropertyCommentId", query = "SELECT p FROM PropertyComments p WHERE p.propertyCommentId = :propertyCommentId"),
    @NamedQuery(name = "PropertyComments.findByContent", query = "SELECT p FROM PropertyComments p WHERE p.content = :content"),
    @NamedQuery(name = "PropertyComments.findByCreatedAt", query = "SELECT p FROM PropertyComments p WHERE p.createdAt = :createdAt")})
public class PropertyComments implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PropertyCommentId")
    private Integer propertyCommentId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 500)
    @Column(name = "Content")
    private String content;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @JoinColumn(name = "PropertyId", referencedColumnName = "PropertyId")
    @ManyToOne(optional = false)
    private Properties propertyId;
    @JoinColumn(name = "UserId", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users userId;

    public PropertyComments() {
    }

    public PropertyComments(Integer propertyCommentId) {
        this.propertyCommentId = propertyCommentId;
    }

    public PropertyComments(Integer propertyCommentId, String content) {
        this.propertyCommentId = propertyCommentId;
        this.content = content;
    }

    public Integer getPropertyCommentId() {
        return propertyCommentId;
    }

    public void setPropertyCommentId(Integer propertyCommentId) {
        this.propertyCommentId = propertyCommentId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Properties getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Properties propertyId) {
        this.propertyId = propertyId;
    }

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (propertyCommentId != null ? propertyCommentId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PropertyComments)) {
            return false;
        }
        PropertyComments other = (PropertyComments) object;
        if ((this.propertyCommentId == null && other.propertyCommentId != null) || (this.propertyCommentId != null && !this.propertyCommentId.equals(other.propertyCommentId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.PropertyComments[ propertyCommentId=" + propertyCommentId + " ]";
    }
    
}
