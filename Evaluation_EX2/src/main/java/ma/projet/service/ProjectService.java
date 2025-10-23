package ma.projet.service;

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
public class ProjectService implements IDao<Project> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Project projet) {
        Session session = sessionFactory.getCurrentSession();
        session.save(projet);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Project projet) {
        sessionFactory.getCurrentSession().delete(projet);
        return true;
    }

    @Override
    @Transactional
    public boolean update(Project projet) {
        sessionFactory.getCurrentSession().update(projet);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Project findById(int id) {
        return sessionFactory.getCurrentSession().get(Project.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Project> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Project", Project.class)
                .list();
    }

    @Transactional(readOnly = true)
    public void afficherTachesPlanifieesParProjet(int projetId) {
        Session session = sessionFactory.getCurrentSession();
        List<Task> taches = session.createQuery(
                        "from Task t where t.projet.id = :id and t.dateFin is null",
                        Task.class
                )
                .setParameter("id", projetId)
                .list();

        if (!taches.isEmpty()) {
            Project projet = taches.get(0).getProjet();
            System.out.println("Project : " + projet.getId() + "\tName : " + projet.getNom() +
                    "\tDate start : " + (projet.getDateDebut() != null ? projet.getDateDebut() : "N/A"));
            System.out.println("Planned tasks list:");
            System.out.printf(
                    "%-5s %-25s %-12s %-12s%n",
                    "Num", "Name", "Date Start", "Date End"
            );

            for (Task t : taches) {
                String dateDebut = t.getDateDebut() != null ? t.getDateDebut().toString() : "N/A";
                String dateFin = t.getDateFin() != null ? t.getDateFin().toString() : "N/A";
                System.out.printf(
                        "%-5s %-25s %-12s %-12s%n",
                        t.getId(), t.getNom(), dateDebut, dateFin
                );

            }
        } else {
            System.out.println("No planned tasks for this project.");
        }
    }

    @Transactional(readOnly = true)
    public void afficherTachesRealiseesParProjet(int projetId) {
        Session session = sessionFactory.getCurrentSession();
        List<Task> taches = session.createQuery(
                        "from Task t where t.projet.id = :id and t.dateFin is not null",
                        Task.class
                )
                .setParameter("id", projetId)
                .list();

        if (!taches.isEmpty()) {
            Project projet = taches.get(0).getProjet();
            System.out.println("Project : " + projet.getId() + "\tName : " + projet.getNom() +
                    "\tDate start : " + (projet.getDateDebut() != null ? projet.getDateDebut() : "N/A"));
            System.out.println("Completed tasks list:");


            System.out.printf(
                    "%-5s %-25s %-12s %-12s%n",
                    "Num", "Name", "Date Start", "Date End"
            );

            for (Task t : taches) {
                String dateDebut = t.getDateDebut() != null ? t.getDateDebut().toString() : "N/A";
                String dateFin = t.getDateFin() != null ? t.getDateFin().toString() : "N/A";

                System.out.printf(
                        "%-5s %-25s %-12s %-12s%n",
                        t.getId(), t.getNom(), dateDebut, dateFin
                );
            }
        } else {
            System.out.println("No completed tasks for this project.");
        }
    }



}
