package vn.ezisolutions.cloud.product_service.repositories.chat_server;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import vn.ezisolutions.cloud.product_service.documents.chat_server.ChatConversation;

@Repository
public interface ChatConversationRepository extends MongoRepository<ChatConversation, String> {

    Page<ChatConversation> findAllByOrderByUpdatedAtDesc(Pageable pageable);

    Page<ChatConversation> findByUserIdContainingIgnoreCaseOrderByUpdatedAtDesc(
            String userId, Pageable pageable);
}
