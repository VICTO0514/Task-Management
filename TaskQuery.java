package queries;

public final class TaskQuery {

    private TaskQuery() {}

    public static final String INSERT =
            "INSERT INTO tasks(project_id, title, description, status, priority, due_date) VALUES(?,?,?,?,?,?)";

    public static final String FIND_BY_TITLE =
            "SELECT * FROM tasks WHERE title=?";

    public static final String UPDATE =
            "UPDATE tasks SET title=?, description=?, status=?, priority=?, due_date=? WHERE task_id=?";

    public static final String DELETE =
            "DELETE FROM tasks WHERE task_id=?";

    public static final String FIND_BY_PROJECT =
            "SELECT * FROM tasks WHERE project_id=? ORDER BY created_at DESC";

    public static final String ASSIGN_USER =
            "INSERT INTO task_assignees(task_id, user_id) VALUES(?,?)";

    public static final String REMOVE_ASSIGNEE =
            "DELETE FROM task_assignees WHERE task_id=? AND user_id=?";

    public static final String LIST_ASSIGNEES =
            "SELECT u.user_id, u.username, u.email " +
            "FROM task_assignees ta " +
            "JOIN users u ON ta.user_id=u.user_id WHERE ta.task_id=?";

    public static final String FIND_BY_STATUS =
            "SELECT * FROM tasks WHERE project_id=? AND status=? ORDER BY created_at DESC";

    public static final String FIND_BY_PRIORITY =
            "SELECT * FROM tasks WHERE project_id=? AND priority=? ORDER BY created_at DESC";

    public static final String FIND_OVERDUE =
            "SELECT * FROM tasks WHERE project_id=? AND due_date < CURRENT_DATE AND status!='DONE'";
}
