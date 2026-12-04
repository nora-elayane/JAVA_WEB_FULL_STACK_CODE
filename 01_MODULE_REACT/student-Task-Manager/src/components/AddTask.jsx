import { useState } from "react";

export default function AddTask({ addTask }) {
  const [newTask, setNewTask] = useState("");
  const [category, setCategory] = useState("Study");
  return (
    <>
      <input
        type="text"
        name="task"
        id="task"
        value={newTask}
        onChange={(e) => setNewTask(e.target.value)}
      />
      <select
        name=""
        id=""
        value={category}
        onChange={(e) => setCategory(e.target.value)}
      >
        <option></option>
        <option value="Study">Study</option>
        <option value="Java">Java</option>
        <option value="Project">Project</option>
      </select>
      <button onClick={() => addTask(Date.now(), newTask, category, false)}>
        Add Task
      </button>
    </>
  );
}
