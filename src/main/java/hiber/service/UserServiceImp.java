package hiber.service;

import hiber.dao.UserDao;
import hiber.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImp implements UserService {

   @Autowired
   private UserDao userDao;

   @Autowired
   private SessionFactory sessionFactory;

   @Transactional
   @Override
   public void add(User user) {
      Session session = sessionFactory.getCurrentSession();
      if (user.getCar() != null && user.getCar().getId() == null) {
          session.save(user.getCar());
      }
       userDao.add(user);
   }

   @Transactional(readOnly = true)
   @Override
   public List<User> listUsers() {
      return userDao.listUsers();
   }


    @Transactional(readOnly = true)
    @Override
    public User findUserByCarModelAndSeries(String model, int series) {
        return userDao.findUserByCarModelAndSeries(model, series);
    }

}
