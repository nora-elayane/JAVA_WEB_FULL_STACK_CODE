import { useState } from "react";
import "./App.css";
import DisplayTasks from "./components/DisplayTasks";
import { initialTasks } from "./data/initialTasks";
import AddTask from "./components/AddTask";
import FilterTask from "./components/FilterTask";

function App() {
  const [tasks, setTasks] = useState(initialTasks);
  let [filtering, setFiltring] = useState("All");
  let filterTasks = tasks;

  function filtring(way) {
    setFiltring((prev) => way);
  }

  if (filtering === "Completed") {
    filterTasks = tasks.filter((elem) => elem.completed);
  } else if (filtering === "Active") {
    filterTasks = tasks.filter((elem) => !elem.completed);
  } else {
    filterTasks = tasks;
  }

  function deleteTask(task) {
    setTasks((prev) => prev.filter((tas) => tas.id !== task.id));
  }

  function toogleTask(task) {
    setTasks((prev) =>
      prev.map((tas) => {
        if (tas.id === task.id) {
          return { ...tas, completed: !tas.completed };
        } else {
          return tas;
        }
      }),
    );
  }

  function addTask(id, title, category, completed) {
    title = title.trim();
    if (title === "" || title === undefined) {
      alert("invalid input");
      return;
    }
    setTasks((prev) => [...prev, { id, title, category, completed }]);
    console.log(tasks);
  }
  return (
    <>
      <h1>Student Task Manager</h1>
      <h2>Add A task</h2>
      <AddTask addTask={addTask} />
      <h2>Your Tasks : </h2>
      <FilterTask filtring={filtring} />
      <DisplayTasks
        filterTasks={filterTasks}
        toogleTask={toogleTask}
        deleteTask={deleteTask}
      />
    </>
  );
}

export default App;
