import {useEffect, useState} from "react";

function Log() {

    const [status, setStatus] = useState("Carregando...")

    useEffect(() => {
        fetch("http://localhost:8080/users/login"), {
            method: POST
            headers: {
                "Content-type" : "application.json",
            },

            body: JSON.stringify({

            })
        }
            .then((response) => {
                if(!response) {
                    throw new Error("Erro de resposta: " + response);
                }

                return response.text();
            })
            .then((data) => {
                setStatus("Erro de validação: " + )
            })
    })

    return (

        <div className = {userController}>

            <h1>Anatakon API</h1>
        </div>
    );

}



export default Log;
