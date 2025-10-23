xquery version "1.0";

for $pais in doc("pais.xml")//pais
where $pais/@nome = doc("cidades.xml")/entrada/nome/text()
return
  for $cidade in $pais/cidadesimportantes/cidade
  order by $cidade
  return concat(data($cidade), "&#10;")


