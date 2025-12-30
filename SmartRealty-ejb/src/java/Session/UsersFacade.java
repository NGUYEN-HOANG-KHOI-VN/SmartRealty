package Session;

import Entities.Users;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;

@Stateless
public class UsersFacade extends AbstractFacade<Users> {

    @PersistenceContext(unitName = "SmartRealty-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UsersFacade() {
        super(Users.class);
    }

    // Kiểm tra đăng nhập
    public Users login(String email, String password) {
        try {
            return (Users) em.createQuery("SELECT u FROM Users u WHERE u.email = :email AND u.passwordHash = :pass")
                    .setParameter("email", email)
                    .setParameter("pass", password) // Lưu ý: Nên dùng mã hóa BCrypt thay vì text thuần
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
    
    // Kiểm tra email đã tồn tại chưa (dành cho đăng ký)
    public boolean checkEmailExists(String email) {
        Long count = (Long) em.createQuery("SELECT COUNT(u) FROM Users u WHERE u.email = :email")
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }
}