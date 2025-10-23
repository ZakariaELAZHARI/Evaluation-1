package ma.projet.service;

import ma.projet.classes.Employee;
import ma.projet.classes.Task;
import ma.projet.dao.IDao;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
public class TaskService implements IDao<Task> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Task tache) {
        Session session = sessionFactory.getCurrentSession();
        session.save(tache);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Task tache) {
        sessionFactory.getCurrentSession().delete(tache);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Task tache) {
        sessionFactory.getCurrentSession().update(tache);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Task findById(int id) {
        return sessionFactory.getCurrentSession().get(Task.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Task", Task.class)
                .list();
    }



    @Transactional(readOnly = true)
    public void afficherTachesPrixSuperieurA1000() {
        Session session = sessionFactory.getCurrentSession();
        List<Task> taches = session.createNamedQuery("Task.findByPrixSuperieur", Task.class)
                .list();

        if (!taches.isEmpty()) {
            System.out.println("List of tasks with price > 1000 :");

            System.out.printf(
                    "%-5s %-25s %-25s %-10s %-12s %-12s%n",
                    "Num", "Name", "Project", "Price", "Date Start", "Date End"
            );

            for (Task t : taches) {
                String dateDebut = t.getDateDebut() != null ? t.getDateDebut().toString() : "N/A";
                String dateFin = t.getDateFin() != null ? t.getDateFin().toString() : "N/A";
                String nomProjet = t.getProjet() != null ? t.getProjet().getNom() : "N/A";
                System.out.printf(
                        "%-5d %-25s %-25s %-10.0f %-12s %-12s%n",
                        t.getId(), t.getNom(), nomProjet, t.getPrix(), dateDebut, dateFin
                );
            }
        } else {
            System.out.println("No tasks with price > 1000.");
        }
    }

    @Transactional(readOnly = true)
    public void afficherTachesEntreDates(LocalDate dateDebut, LocalDate dateFin) {
        Session session = sessionFactory.getCurrentSession();
        List<Task> taches = session.createQuery(
                        "from Task t where t.dateFin between :debut and :fin",
                        Task.class
                )
                .setParameter("debut", dateDebut)
                .setParameter("fin", dateFin)
                .list();

        if (!taches.isEmpty()) {
            System.out.println("List of completed tasks between " + dateDebut + " and " + dateFin + " :");

            System.out.printf(
                    "%-5s %-25s %-25s %-10s %-12s %-12s%n",
                    "Num", "Name", "Project", "Price", "Date Start", "Date End"
            );

            for (Task t : taches) {
                String dateDeb = t.getDateDebut() != null ? t.getDateDebut().toString() : "N/A";
                String dateFinT = t.getDateFin() != null ? t.getDateFin().toString() : "N/A";
                String nomProjet = t.getProjet() != null ? t.getProjet().getNom() : "N/A";
                System.out.printf(
                        "%-5d %-25s %-25s %-10.0f %-12s %-12s%n",
                        t.getId(), t.getNom(), nomProjet, t.getPrix(), dateDeb, dateFinT
                );
            }
        } else {
            System.out.println("No completed tasks in this period.");
        }
    }



}
