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
@Table(name = "Wiki")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Wiki.findAll", query = "SELECT w FROM Wiki w"),
    @NamedQuery(name = "Wiki.findByWikiId", query = "SELECT w FROM Wiki w WHERE w.wikiId = :wikiId"),
    @NamedQuery(name = "Wiki.findByTitle", query = "SELECT w FROM Wiki w WHERE w.title = :title"),
    @NamedQuery(name = "Wiki.findBySlug", query = "SELECT w FROM Wiki w WHERE w.slug = :slug"),
    @NamedQuery(name = "Wiki.findByContent", query = "SELECT w FROM Wiki w WHERE w.content = :content"),
    @NamedQuery(name = "Wiki.findByCategory", query = "SELECT w FROM Wiki w WHERE w.category = :category"),
    @NamedQuery(name = "Wiki.findByStatus", query = "SELECT w FROM Wiki w WHERE w.status = :status"),
    @NamedQuery(name = "Wiki.findByCreatedAt", query = "SELECT w FROM Wiki w WHERE w.createdAt = :createdAt")})
public class Wiki implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "WikiId")
    private Integer wikiId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "Title")
    private String title;
    @Size(max = 200)
    @Column(name = "Slug")
    private String slug;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "Content")
    private String content;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "Category")
    private String category;
    @Size(max = 20)
    @Column(name = "Status")
    private String status;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @JoinColumn(name = "CreatedBy", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users createdBy;

    public Wiki() {
    }

    public Wiki(Integer wikiId) {
        this.wikiId = wikiId;
    }

    public Wiki(Integer wikiId, String title, String content, String category) {
        this.wikiId = wikiId;
        this.title = title;
        this.content = content;
        this.category = category;
    }

    public Integer getWikiId() {
        return wikiId;
    }

    public void setWikiId(Integer wikiId) {
        this.wikiId = wikiId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Users getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Users createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (wikiId != null ? wikiId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Wiki)) {
            return false;
        }
        Wiki other = (Wiki) object;
        if ((this.wikiId == null && other.wikiId != null) || (this.wikiId != null && !this.wikiId.equals(other.wikiId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.Wiki[ wikiId=" + wikiId + " ]";
    }
    
}
