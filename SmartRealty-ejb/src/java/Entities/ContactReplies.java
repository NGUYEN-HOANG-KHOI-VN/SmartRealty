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
@Table(name = "ContactReplies")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ContactReplies.findAll", query = "SELECT c FROM ContactReplies c"),
    @NamedQuery(name = "ContactReplies.findByReplyId", query = "SELECT c FROM ContactReplies c WHERE c.replyId = :replyId"),
    @NamedQuery(name = "ContactReplies.findByMessage", query = "SELECT c FROM ContactReplies c WHERE c.message = :message"),
    @NamedQuery(name = "ContactReplies.findByCreatedAt", query = "SELECT c FROM ContactReplies c WHERE c.createdAt = :createdAt")})
public class ContactReplies implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ReplyId")
    private Integer replyId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1000)
    @Column(name = "Message")
    private String message;
    @Column(name = "CreatedAt")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @JoinColumn(name = "ContactId", referencedColumnName = "ContactId")
    @ManyToOne(optional = false)
    private Contacts contactId;
    @JoinColumn(name = "FromUserId", referencedColumnName = "UserId")
    @ManyToOne(optional = false)
    private Users fromUserId;

    public ContactReplies() {
    }

    public ContactReplies(Integer replyId) {
        this.replyId = replyId;
    }

    public ContactReplies(Integer replyId, String message) {
        this.replyId = replyId;
        this.message = message;
    }

    public Integer getReplyId() {
        return replyId;
    }

    public void setReplyId(Integer replyId) {
        this.replyId = replyId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Contacts getContactId() {
        return contactId;
    }

    public void setContactId(Contacts contactId) {
        this.contactId = contactId;
    }

    public Users getFromUserId() {
        return fromUserId;
    }

    public void setFromUserId(Users fromUserId) {
        this.fromUserId = fromUserId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (replyId != null ? replyId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ContactReplies)) {
            return false;
        }
        ContactReplies other = (ContactReplies) object;
        if ((this.replyId == null && other.replyId != null) || (this.replyId != null && !this.replyId.equals(other.replyId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.ContactReplies[ replyId=" + replyId + " ]";
    }
    
}
