package fr.esir.omd.ci;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
trace : historique des appels et procédures du code (appels récursifs)

debug : récupération de variables ou d'attributs

info : historique des actions (création de liste)

warn : problèmes résolus ou qui n'empêchent pas le bon fonctionnement du programme (latence, retry, ...)

error : problèmes qui empêchent le bon fonctionnement du programme (échec d'une opération)
*/

public class TaskManager {
    private List<Task> tasks;
    private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
        logger.info("Nouvelle tâche ajoutée {}", task.getTitle());
    }

    public List<Task> getTasks() {
        logger.debug("Récupération de la liste des {} tâches", tasks.size());
        return tasks;
    }
}
