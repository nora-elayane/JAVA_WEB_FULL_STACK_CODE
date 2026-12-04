import DisplayTask from "./DisplayTask";
export default function DisplayTasks({ filterTasks, toogleTask, deleteTask }) {
  return (
    <>
      {filterTasks.map((elem) => (
        <DisplayTask
          task={elem}
          key={elem.id}
          toogleTask={toogleTask}
          deleteTask={deleteTask}
        />
      ))}
    </>
  );
}
