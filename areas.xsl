<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" 
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <xsl:output method="text" encoding="UTF-8"/>

  <xsl:template match="/">
    <xsl:text>Áreas e Densidades dos Países&#10;&#10;</xsl:text>
    <xsl:for-each select="paises/pais">
      <xsl:value-of select="@nome"/>
      <xsl:text> - Área: </xsl:text>
      <xsl:value-of select="area"/>
      <xsl:text> km², Densidade: </xsl:text>
      <xsl:value-of select="densidade"/>
      <xsl:text> hab/km²&#10;</xsl:text>
    </xsl:for-each>
  </xsl:template>

</xsl:stylesheet>
