package ma.projet.service;

import ma.projet.classes.Employee;
import ma.projet.classes.Project;
import ma.projet.classes.Task;
import ma.projet.dao.IDao;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class EmployeeService implements IDao<Employee> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Employee employe) {
        Session session = sessionFactory.getCurrentSession();
        session.save(employe);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Employee employe) {
        sessionFactory.getCurrentSession().delete(employe);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Employee employe) {
        sessionFactory.getCurrentSession().update(employe);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Employee findById(int id) {
        return sessionFactory.getCurrentSession().get(Employee.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Employee", Employee.class)
                .list();
    }


    @Transactional(readOnly = true)
    public void afficherTachesParEmploye(int employeId) {
        Session session = sessionFactory.getCurrentSession();
        List<Task> taches = session.createQuery(
                        "select e.tache from EmployeeTask e where e.employe.id = :employeId",
                        Task.class
                )
                .setParameter("employeId", employeId)
                .list();

        if (!taches.isEmpty()) {
            Employee employe = session.get(Employee.class, employeId);
            System.out.println("Employee : " + employe.getNom() + " " + employe.getPrenom());
            System.out.println("Task list:");

            System.out.printf(
                    "%-5s %-25s %-25s %-12s %-12s%n",
                    "Num", "Nom", "Projet", "Date Start", "Date End"
            );

            for (Task t : taches) {
                String dateDebut = t.getDateDebut() != null ? t.getDateDebut().toString() : "N/A";
                String dateFin = t.getDateFin() != null ? t.getDateFin().toString() : "N/A";
                String nomProjet = t.getProjet() != null ? t.getProjet().getNom() : "N/A";
                System.out.printf(
                        "%-5d %-25s %-25s %-12s %-12s%n",
                        t.getId(), t.getNom(), nomProjet, dateDebut, dateFin
                );
            }
        } else {
            System.out.println("No task assigned to this employee.");
        }
    }

    @Transactional(readOnly = true)
    public void afficherProjetsGeresParEmploye(int employeId) {
        Session session = sessionFactory.getCurrentSession();
        List<Project> projets = session.createQuery(
                        "from Project p where p.chef.id = :id",
                        Project.class
                )
                .setParameter("id", employeId)
                .list();

        if (!projets.isEmpty()) {
            Employee employe = session.get(Employee.class, employeId);
            System.out.println("Employee : " + employe.getNom() + " " + employe.getPrenom());
            System.out.println("Managed projects list:");

            System.out.printf(
                    "%-5s %-25s %-12s %-12s%n",
                    "ID", "Name", "Date Start", "Date End"
            );


            for (Project p : projets) {
                String dateDebut = p.getDateDebut() != null ? p.getDateDebut().toString() : "N/A";
                String dateFin = p.getDateFin() != null ? p.getDateFin().toString() : "N/A";

                System.out.printf(
                        "%-5d %-25s %-12s %-12s%n",
                        p.getId(), p.getNom(), dateDebut, dateFin
                );
            }
        } else {
            System.out.println("This employee manages no project.");
        }
    }



}
