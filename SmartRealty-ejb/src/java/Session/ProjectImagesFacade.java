/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Session;

import Entities.ProjectImages;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author KHOI
 */
@Stateless
public class ProjectImagesFacade extends AbstractFacade<ProjectImages> {

    @PersistenceContext(unitName = "SmartRealty-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ProjectImagesFacade() {
        super(ProjectImages.class);
    }
    
}
