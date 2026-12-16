import React from "react";

const Sunil = (props) => {
  console.log(props);

  return (
    <div>
      <p
        style={{
          backgroundColor: "blue",
          color: "white",
          marginBottom: "10px",
          padding: "5px",
          width: "fit-content",
          boxShadow : "0px 0px 10px orange"
        }}
      >
        {props.name} - {props.age}
      </p>
    </div>
  );
};

export default Sunil;
