import React from "react";
export default class Horloge extends React.Component {
  constructor(props) {
    super(props);
    this.state = { time: "" };
  }
  componentDidMount() {
    this.timer = setInterval(
      () => this.setState({ time: this.bringDate() }),
      1000,
    );
    console.log("monté");
    console.log(this.state.time);
  }
  componentDidUpdate() {
    document.title = this.state.time;
  }
  bringDate() {
    const date = new Date();
    const hours = date.getHours();
    const mins = date.getMinutes();
    const sec = date.getSeconds();
    return hours + ":" + mins + ":" + sec;
  }
  componentWillUnmount() {
    clearInterval(this.timer);
    console.log("unmount");
  }
  render() {
    return (
      <>
        <h1>{this.state.time}</h1>
      </>
    );
  }
}
