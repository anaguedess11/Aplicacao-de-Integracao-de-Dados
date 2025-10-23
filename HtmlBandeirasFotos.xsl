<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>
    <xsl:template match="/">
        <html>
            <head>
                <title>Fotos das Bandeiras</title>
                <style>
                    table { border-collapse: collapse; margin: auto; }
                    th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
                    img { width: 120px; height: auto; }
                    h2 { text-align: center; }
                </style>
            </head>
            <body>
                <h2>Fotos das Bandeiras dos Países</h2>
                <table>
                    <tr>
                        <th>País</th>
                        <th>Bandeira</th>
                    </tr>
                    <xsl:for-each select="//pais[link]">
                        <xsl:if test="not(preceding::pais[link = current()/link])">
                            <tr>
                                <td><xsl:value-of select="@nome"/></td>
                                <td>
                                    <img src="https:{link}" alt="Bandeira de {@nome}"/>
                                </td>
                            </tr>
                        </xsl:if>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>


