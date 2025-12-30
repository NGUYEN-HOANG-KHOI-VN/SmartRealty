/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entities;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "PostLikes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PostLikes.findAll", query = "SELECT p FROM PostLikes p"),
    @NamedQuery(name = "PostLikes.findByPostId", query = "SELECT p FROM PostLikes p WHERE p.postLikesPK.postId = :postId"),
    @NamedQuery(name = "PostLikes.findByUserId", query = "SELECT p FROM PostLikes p WHERE p.postLikesPK.userId = :userId"),
    @NamedQuery(name = "PostLikes.findByCreatedAt", query = "SELECT p FROM PostLikes p WHERE p.createdAt = :createdAt")})
public class PostLikes implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected PostLikesPK postLikesPK;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @JoinColumn(name = "PostId", referencedColumnName = "PostId", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Posts posts;
    @JoinColumn(name = "UserId", referencedColumnName = "UserId", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Users users;

    public PostLikes() {
    }

    public PostLikes(PostLikesPK postLikesPK) {
        this.postLikesPK = postLikesPK;
    }

    public PostLikes(int postId, int userId) {
        this.postLikesPK = new PostLikesPK(postId, userId);
    }

    public PostLikesPK getPostLikesPK() {
        return postLikesPK;
    }

    public void setPostLikesPK(PostLikesPK postLikesPK) {
        this.postLikesPK = postLikesPK;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Posts getPosts() {
        return posts;
    }

    public void setPosts(Posts posts) {
        this.posts = posts;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (postLikesPK != null ? postLikesPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PostLikes)) {
            return false;
        }
        PostLikes other = (PostLikes) object;
        if ((this.postLikesPK == null && other.postLikesPK != null) || (this.postLikesPK != null && !this.postLikesPK.equals(other.postLikesPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.PostLikes[ postLikesPK=" + postLikesPK + " ]";
    }
    
}
