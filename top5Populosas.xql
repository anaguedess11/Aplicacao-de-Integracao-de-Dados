xquery version "1.0";

let $paises := doc("pais.xml")/paises/pais
let $sorted-paises := (
  for $p in $paises
  order by number($p/populacao) descending
  return $p
)
let $top5 := subsequence($sorted-paises, 1, 5)
return
  <topPaises>{
    for $p in $top5
    return
      <pais>
        <nome>{data($p/@nome)}</nome>
        <populacao>{data($p/populacao)}</populacao>
      </pais>
  }</topPaises>
