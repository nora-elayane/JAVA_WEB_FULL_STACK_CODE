export default function DisplayTask({ task, toogleTask, deleteTask }) {
  return (
    <>
      <div className="task" onClick={() => toogleTask(task)}>
        <button onClick={() => deleteTask(task)}>delete</button>
        <h3>{task.title}</h3>
        <p>{task.category}</p>
        <p>{task.completed ? "Completed" : "Not completed"}</p>
      </div>
    </>
  );
}
