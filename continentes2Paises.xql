<continentes>{
  for $c in distinct-values(doc("pais.xml")/paises/pais/continente)
  let $paisesDoContinente := doc("pais.xml")/paises/pais[continente = $c]
  let $quantidade := count($paisesDoContinente)
  let $popTotal := sum($paisesDoContinente/populacao)
  where $quantidade > 3
  order by $quantidade descending
  return
    <continente>
      <nome>{ $c }</nome>
      <numeroDePaises>{ $quantidade }</numeroDePaises>
      <populacaoTotal>{ xs:integer($popTotal) }</populacaoTotal>
    </continente>
}</continentes>
