import React, { useState } from 'react'
// react hooks
const Child = ({name = "Guest"}) => {

    const[count, setCount] = useState(10);
    
  return (
    <div>
        <h1>{count}</h1>

        <h1>{name}</h1>
      

      <button onClick={()=>{ 
        
        setCount(count + 1)

      }}>Add</button>


      <button onClick={()=>{
        setCount(count - 1)
      }}>Sub</button>


      <button onClick={()=>{
        setCount(0)
      }}>Reset</button>

    </div>
  )
}

export default Child
