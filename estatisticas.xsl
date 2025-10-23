<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <xsl:output method="html" encoding="UTF-8" />

  <xsl:template match="/">
    <html>
      <head>
        <title>Estatísticas Globais dos Países</title>
        <style>
            body { font-family: Arial; margin: 20px; }
            h1 { text-align: center; }
            table { margin: auto; }
            th, td { border: 1px solid black; padding: 5px; }
            td.value { text-align: right; }
        </style>
      </head>
      <body>
        <h1>Estatísticas Globais</h1>
        <table>
          <tr><th>Ícone</th><th>Estatística</th><th>Valor</th></tr>
          <tr><td>🌍</td><td>Número total de países</td><td class="value"><xsl:value-of select="count(paises/pais)" /></td></tr>
          <tr><td>📏</td><td>Área total (km²)</td><td class="value"><xsl:value-of select="format-number(sum(paises/pais/area), '##################')" /></td></tr>
          <tr><td>👥</td><td>População total</td><td class="value"><xsl:value-of select="format-number(sum(paises/pais/populacao), '##################')" /></td></tr>
          <tr><td>📊</td><td>Densidade média (hab/km²)</td><td class="value"><xsl:value-of select="format-number(sum(paises/pais/populacao) div sum(paises/pais/area), '0.00')" /></td></tr>
        </table>
      </body>
    </html>
  </xsl:template>
</xsl:stylesheet>
