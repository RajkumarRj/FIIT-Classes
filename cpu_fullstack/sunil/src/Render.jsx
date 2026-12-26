import React, { useState } from 'react'

const Render = () => {

    const[data, setData] = useState([10,20,30,40,50,60,70,80,90])
  return (
    <div>
      <h1>Render</h1>
      {/* list rendering  */}

      {
        data.map((ele, index)=>{
            return <h2 key={index}>{ele}</h2>
        })
      }

    </div>
  )
}

export default Render
