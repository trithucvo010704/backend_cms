package vn.ezisolutions.cloud.product_service.repositories.chat_server;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import vn.ezisolutions.cloud.product_service.documents.chat_server.ChatMessage;

@Repository
public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {

    Page<ChatMessage> findByConversationIdOrderByCreatedAtAsc(
            String conversationId, Pageable pageable);
}
