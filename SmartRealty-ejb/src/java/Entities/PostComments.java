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
@Table(name = "PostComments")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PostComments.findAll", query = "SELECT p FROM PostComments p"),
    @NamedQuery(name = "PostComments.findByPostCommentId", query = "SELECT p FROM PostComments p WHERE p.postCommentId = :postCommentId"),
    @NamedQuery(name = "PostComments.findByContent", query = "SELECT p FROM PostComments p WHERE p.content = :content"),
    @NamedQuery(name = "PostComments.findByCreatedAt", query = "SELECT p FROM PostComments p WHERE p.createdAt = :createdAt")})
public class PostComments implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PostCommentId")
    private Integer postCommentId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "Content")
    private String content;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @OneToMany(mappedBy = "parentCommentId")
    private Collection<PostComments> postCommentsCollection;
    @JoinColumn(name = "ParentCommentId", referencedColumnName = "PostCommentId")
    @ManyToOne
    private PostComments parentCommentId;
    @JoinColumn(name = "PostId", referencedColumnName = "PostId")
    @ManyToOne(optional = false)
    private Posts postId;
    @JoinColumn(name = "UserId", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users userId;

    public PostComments() {
    }

    public PostComments(Integer postCommentId) {
        this.postCommentId = postCommentId;
    }

    public PostComments(Integer postCommentId, String content) {
        this.postCommentId = postCommentId;
        this.content = content;
    }

    public Integer getPostCommentId() {
        return postCommentId;
    }

    public void setPostCommentId(Integer postCommentId) {
        this.postCommentId = postCommentId;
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

    @XmlTransient
    public Collection<PostComments> getPostCommentsCollection() {
        return postCommentsCollection;
    }

    public void setPostCommentsCollection(Collection<PostComments> postCommentsCollection) {
        this.postCommentsCollection = postCommentsCollection;
    }

    public PostComments getParentCommentId() {
        return parentCommentId;
    }

    public void setParentCommentId(PostComments parentCommentId) {
        this.parentCommentId = parentCommentId;
    }

    public Posts getPostId() {
        return postId;
    }

    public void setPostId(Posts postId) {
        this.postId = postId;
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
        hash += (postCommentId != null ? postCommentId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PostComments)) {
            return false;
        }
        PostComments other = (PostComments) object;
        if ((this.postCommentId == null && other.postCommentId != null) || (this.postCommentId != null && !this.postCommentId.equals(other.postCommentId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.PostComments[ postCommentId=" + postCommentId + " ]";
    }
    
}
