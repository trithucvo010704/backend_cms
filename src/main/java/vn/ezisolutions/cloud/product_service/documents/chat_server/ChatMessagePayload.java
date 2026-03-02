package vn.ezisolutions.cloud.product_service.documents.chat_server;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import lombok.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessagePayload {
    private String content;
    private String type;
    private List<ChatMessagePayload> parts;

    private Map<String, Object> fn;

    @JsonAnySetter
    public void add(String key, Object value) {
        if (fn == null) {
            fn = new HashMap<>();
        }
        fn.put(key, value);
    }
}
