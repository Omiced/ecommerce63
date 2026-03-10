//url relativa, esto esta permitido porque esta embebido en spring el front
// localhostL:8080, 35.127.01.0:8080
const URLBASE = `/api`

//add user
export const addUser = async (user) => {
  const response = await fetch(`${URLBASE}/users`, 
    {
      method:"POST",
      headers: {
    'Content-Type': 'application/json',
  },
      body: JSON.stringify(user),
      
    }
  )
  return response;
}

export const loginUser = async(user) => {
   const response = await fetch(`${URLBASE}/users/login`,
    {
      method:"POST",
      headers: {
    'Content-Type': 'application/json',
  },
      body: JSON.stringify(user),
      
    }
   );
   const data = await response.json();
   return data;
}

export const addProduct = async (product) => {
    const response = await fetch(`${URLBASE}/products`, {
        method: "POST",
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(product)
    });
    const data = await response.json();
    console.log(data);
    return data;
}

export const getAllProducts = async() => {
    const response = await fetch(`${URLBASE}/products`);
    const data = await response.json();
    console.log(data);
    return data;
}


export const getAllUsers = async(token) => {
    const response = await fetch(`${URLBASE}/users`, {
        headers: {
            "Authorization" : `Bearer ${token}`
        }
    });
    const data = await response.json();
    console.log(data);
    return data;
}


