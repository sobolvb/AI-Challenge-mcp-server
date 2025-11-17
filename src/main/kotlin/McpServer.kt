import io.ktor.utils.io.streams.asInput
import io.modelcontextprotocol.kotlin.sdk.CallToolRequest
import io.modelcontextprotocol.kotlin.sdk.CallToolResult
import io.modelcontextprotocol.kotlin.sdk.Implementation
import io.modelcontextprotocol.kotlin.sdk.ServerCapabilities
import io.modelcontextprotocol.kotlin.sdk.TextContent
import io.modelcontextprotocol.kotlin.sdk.Tool
import io.modelcontextprotocol.kotlin.sdk.server.Server
import io.modelcontextprotocol.kotlin.sdk.server.ServerOptions
import io.modelcontextprotocol.kotlin.sdk.server.StdioServerTransport
import kotlinx.coroutines.runBlocking
import kotlinx.io.Source
import kotlinx.io.asSink
import kotlinx.io.buffered


fun main(): kotlin.Unit = runBlocking {
    val server = Server(
        serverInfo = Implementation("example-server", "1.0.0"),
        options = ServerOptions(
            capabilities = ServerCapabilities(
                prompts = ServerCapabilities.Prompts(listChanged = null),
                resources = ServerCapabilities.Resources(subscribe = null, listChanged = null),
                tools = ServerCapabilities.Tools(listChanged = null)
            )
        ),
        instructions = "Local MCP server"
    )

//
//    server as Server
// Добавляем инструменты
    try {
        server.addTool(
            name = "Инструмент 1",
            description = "Echo tool",
            inputSchema = Tool.Input(),
            outputSchema = Tool.Output(),
            title = "Echo Tool",
            handler = { request ->
                CallToolResult(content = listOf(TextContent("test")))
            }
        )
        server.addTool(
            name = "Инструмент 2",
            description = "Echo tool",
            inputSchema = Tool.Input(),
            outputSchema = Tool.Output(),
            title = "Echo Tool",
            handler = { request ->
                CallToolResult(content = listOf(TextContent("test")))
            }
        )
    } catch (e: Exception) {
        println("addTool exception: ${e.message}")
        e.printStackTrace()
    }

    server.createSession(
        transport = StdioServerTransport(System.`in`.asInput(), System.out.asSink().buffered())
    )
//// Выводим список инструментов
    server.tools.forEach {
        println("Инструмент: $it")
    }

}
