package server

class HttpResponse(
    private val statusCode: Int,
    private val statusText: String,
    private val body: String
) {
    override fun toString(): String {
        return """
HTTP/1.1 $statusCode $statusText
Content-Type: application/json
Content-Length: ${body.toByteArray().size}

$body
""".trimIndent()
    }
}