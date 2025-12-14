package Models;
import java.util.List;
/**
 *
 * @author 𝕐𝕠𝕦𝕤𝕤𝕚𝕗 𝔸𝕕𝕝𝕪
 */


public class AdminService {

    private DAO dao = new DAO();

    public List<Admin> getAllAdmins() {
        return dao.getAllAdmins();
    }

    public void addAdmin(Admin admin) {
        dao.saveAdmin(admin);
    }

    public boolean deleteAdmin(int userId) {
        List<Admin> all = dao.getAllAdmins();
        boolean removed = all.removeIf(a -> a.getUserId() == userId);

        if (removed) {
            dao.updateAdmins(all);
        }

        return removed;
    }

    public boolean updateAdmin(Admin updatedAdmin) {
        List<Admin> all = dao.getAllAdmins();
        boolean found = false;

        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getUserId() == updatedAdmin.getUserId()) {
                all.set(i, updatedAdmin);
                found = true;
                break;
            }
        }

        if (found) {
            dao.updateAdmins(all);
        }

        return found;
    }

    public int generateId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public Admin getAdminByUsername(String username) {
    for (Admin admin : dao.getAllAdmins()) {
        if (admin.getUsername().equals(username)) {
            return admin;
        }
    }
    return null;
}

}
