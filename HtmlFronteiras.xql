xquery version "1.0";

let $nomePais := doc("cidades.xml")/entrada/nome/text()
let $pais := doc("pais.xml")//pais[@nome = $nomePais]

return
<html>
  <head>
    <title>Fronteiras de {data($nomePais)}</title>
  </head> 
  <body>
    <h1>Fronteiras de { $nomePais }</h1>
    {
      if (empty($pais)) then
        <p>País não encontrado.</p>
      else
        let $fronteiras := $pais/paisesfronteira/paisv
        return
          if (empty($fronteiras)) then
            <p>Este país não tem países fronteira registados.</p>
          else
            <ul>{
              for $f in $fronteiras
              order by $f
              return <li>{data($f)}</li>
            }</ul>
    }
  </body>
</html>
