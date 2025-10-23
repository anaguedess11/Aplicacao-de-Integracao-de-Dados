<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <xsl:output method="html" encoding="UTF-8" indent="yes"/>
  
  <xsl:template match="/">
    <html>
      <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/>
        <title>Presidentes dos Países</title>
      </head>
      <body>
        <h1>Presidentes dos Países</h1>
        <ul>
          <xsl:for-each select="paises/pais">
            <li>
              <xsl:value-of select="@nome"/>: 
              <xsl:value-of select="presidente"/>
            </li>
          </xsl:for-each>
        </ul>
      </body>
    </html>
  </xsl:template>

</xsl:stylesheet>
