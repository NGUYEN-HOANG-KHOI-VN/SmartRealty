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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author KHOI
 */
@Entity
@Table(name = "RolePrices")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RolePrices.findAll", query = "SELECT r FROM RolePrices r"),
    @NamedQuery(name = "RolePrices.findByRolePriceId", query = "SELECT r FROM RolePrices r WHERE r.rolePriceId = :rolePriceId"),
    @NamedQuery(name = "RolePrices.findByRoleName", query = "SELECT r FROM RolePrices r WHERE r.roleName = :roleName"),
    @NamedQuery(name = "RolePrices.findByPrice", query = "SELECT r FROM RolePrices r WHERE r.price = :price"),
    @NamedQuery(name = "RolePrices.findByDurationDays", query = "SELECT r FROM RolePrices r WHERE r.durationDays = :durationDays")})
public class RolePrices implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RolePriceId")
    private Integer rolePriceId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "RoleName")
    private String roleName;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "Price")
    private BigDecimal price;
    @Column(name = "DurationDays")
    private Integer durationDays;

    public RolePrices() {
    }

    public RolePrices(Integer rolePriceId) {
        this.rolePriceId = rolePriceId;
    }

    public RolePrices(Integer rolePriceId, String roleName, BigDecimal price) {
        this.rolePriceId = rolePriceId;
        this.roleName = roleName;
        this.price = price;
    }

    public Integer getRolePriceId() {
        return rolePriceId;
    }

    public void setRolePriceId(Integer rolePriceId) {
        this.rolePriceId = rolePriceId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (rolePriceId != null ? rolePriceId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RolePrices)) {
            return false;
        }
        RolePrices other = (RolePrices) object;
        if ((this.rolePriceId == null && other.rolePriceId != null) || (this.rolePriceId != null && !this.rolePriceId.equals(other.rolePriceId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.RolePrices[ rolePriceId=" + rolePriceId + " ]";
    }
    
}
