package ru.landsproject.api.configuration.abstractconfigure.loader;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Collection;
import java.util.Optional;

public interface CommentHandler {
  Optional<String> extractHeader(BufferedReader paramBufferedReader) throws IOException;
  
  Collection<String> toComment(Collection<String> paramCollection);
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/loader/CommentHandler.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */