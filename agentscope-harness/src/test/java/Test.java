import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Test {

    public static void main(String[] args) throws IOException {
//        URI uri = URI.create("D:/java/code/agentscope-java/agentscope-harness/src/test/java/io/agentscope/harness/agent/WorkspaceResolutionTest.java");
//        System.out.println(uri.toString());
        Path dir = Paths.get("D:/java/code/agentscope-java/agentscope-harness/src/test/java/io/agentscope/harness/agent");
        Files.walk(dir).forEach(dirPath -> {
            System.out.println(dirPath.toString());
        });
    }
}
