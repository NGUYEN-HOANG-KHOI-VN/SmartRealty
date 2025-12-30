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
@Table(name = "Reviews")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Reviews.findAll", query = "SELECT r FROM Reviews r"),
    @NamedQuery(name = "Reviews.findByReviewId", query = "SELECT r FROM Reviews r WHERE r.reviewId = :reviewId"),
    @NamedQuery(name = "Reviews.findByRating", query = "SELECT r FROM Reviews r WHERE r.rating = :rating"),
    @NamedQuery(name = "Reviews.findByComment", query = "SELECT r FROM Reviews r WHERE r.comment = :comment"),
    @NamedQuery(name = "Reviews.findByCreatedAt", query = "SELECT r FROM Reviews r WHERE r.createdAt = :createdAt")})
public class Reviews implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ReviewId")
    private Integer reviewId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "Rating")
    private short rating;
    @Size(max = 500)
    @Column(name = "Comment")
    private String comment;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @JoinColumn(name = "TargetProjectId", referencedColumnName = "ProjectId")
    @ManyToOne
    private Projects targetProjectId;
    @JoinColumn(name = "TargetPropertyId", referencedColumnName = "PropertyId")
    @ManyToOne
    private Properties targetPropertyId;
    @JoinColumn(name = "FromUserId", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users fromUserId;
    @JoinColumn(name = "TargetUserId", referencedColumnName = "UserId")
    @ManyToOne
    private Users targetUserId;

    public Reviews() {
    }

    public Reviews(Integer reviewId) {
        this.reviewId = reviewId;
    }

    public Reviews(Integer reviewId, short rating) {
        this.reviewId = reviewId;
        this.rating = rating;
    }

    public Integer getReviewId() {
        return reviewId;
    }

    public void setReviewId(Integer reviewId) {
        this.reviewId = reviewId;
    }

    public short getRating() {
        return rating;
    }

    public void setRating(short rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Projects getTargetProjectId() {
        return targetProjectId;
    }

    public void setTargetProjectId(Projects targetProjectId) {
        this.targetProjectId = targetProjectId;
    }

    public Properties getTargetPropertyId() {
        return targetPropertyId;
    }

    public void setTargetPropertyId(Properties targetPropertyId) {
        this.targetPropertyId = targetPropertyId;
    }

    public Users getFromUserId() {
        return fromUserId;
    }

    public void setFromUserId(Users fromUserId) {
        this.fromUserId = fromUserId;
    }

    public Users getTargetUserId() {
        return targetUserId;
    }

    public void setTargetUserId(Users targetUserId) {
        this.targetUserId = targetUserId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (reviewId != null ? reviewId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Reviews)) {
            return false;
        }
        Reviews other = (Reviews) object;
        if ((this.reviewId == null && other.reviewId != null) || (this.reviewId != null && !this.reviewId.equals(other.reviewId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.Reviews[ reviewId=" + reviewId + " ]";
    }
    
}
