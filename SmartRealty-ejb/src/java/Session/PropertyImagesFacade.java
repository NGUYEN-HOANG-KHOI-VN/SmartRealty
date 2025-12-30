/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Session;

import Entities.PropertyImages;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author KHOI
 */
@Stateless
public class PropertyImagesFacade extends AbstractFacade<PropertyImages> {

    @PersistenceContext(unitName = "SmartRealty-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PropertyImagesFacade() {
        super(PropertyImages.class);
    }
    
}
