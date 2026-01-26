package com.github.vikthorvergara.langchain4j.rag;

import java.nio.file.Path;

public record DocumentMetadata(
    String fileName,
    Path filePath,
    int chunkIndex,
    int totalChunks
) {}
