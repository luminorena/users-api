package rest.api.utils;

import org.springframework.core.io.ClassPathResource;
import org.springframework.util.FileCopyUtils;
import java.nio.charset.StandardCharsets;
import java.io.InputStreamReader;

public final class Files {
    public static String readFile(String path) throws Exception {
        return FileCopyUtils.copyToString(
                new InputStreamReader(
                        new ClassPathResource(path).getInputStream(),
                        StandardCharsets.UTF_8
                )
        );
    }
}


