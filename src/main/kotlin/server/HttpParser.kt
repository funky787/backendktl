package server

object HttpParser {

    fun parse(raw: String): HttpRequest {

        val parts = raw.split("\r\n\r\n")

        val headersPart = parts[0]
        val body = if (parts.size > 1) parts[1] else ""

        val lines = headersPart.split("\r\n")

        val requestLine = lines[0].split(" ")

        val method = requestLine[0]
        val path = requestLine[1]

        val headers = mutableMapOf<String, String>()

        for (i in 1 until lines.size) {
            val line = lines[i]

            if (line.contains(":")) {
                val index = line.indexOf(":")
                headers[line.substring(0, index)] =
                    line.substring(index + 1).trim()
            }
        }

        return HttpRequest(
            method,
            path,
            headers,
            body
        )
    }
}