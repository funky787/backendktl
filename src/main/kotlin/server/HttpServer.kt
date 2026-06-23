package server

import controller.Router
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.ServerSocket
import java.util.concurrent.Executors

class HttpServer(
    private val port: Int,
    private val router: Router
) {

    fun start() {

        val serverSocket =
            ServerSocket(port)

        val pool =
            Executors.newFixedThreadPool(10)

        println("Server started on port $port")

        while (true) {

            val client =
                serverSocket.accept()

            pool.submit {

                try {

                    client.use {

                        val reader =
                            BufferedReader(
                                InputStreamReader(
                                    client.getInputStream()
                                )
                            )

                        val requestBuilder =
                            StringBuilder()

                        while (reader.ready()) {
                            requestBuilder.append(
                                reader.readLine()
                            )
                            requestBuilder.append("\r\n")
                        }

                        val requestText =
                            requestBuilder.toString()

                        if (requestText.isBlank()) {
                            return@submit
                        }

                        val request =
                            HttpParser.parse(requestText)

                        val response =
                            router.route(request)

                        client.getOutputStream()
                            .write(
                                response.toString()
                                    .toByteArray()
                            )

                        client.getOutputStream()
                            .flush()
                    }

                } catch (e: Exception) {

                    e.printStackTrace()
                }
            }
        }
    }

}