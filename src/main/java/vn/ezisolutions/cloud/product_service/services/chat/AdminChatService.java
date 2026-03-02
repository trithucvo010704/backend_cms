package vn.ezisolutions.cloud.product_service.services.chat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.ezisolutions.cloud.product_service.core.PaginationRequest;
import vn.ezisolutions.cloud.product_service.documents.chat_server.ChatConversation;
import vn.ezisolutions.cloud.product_service.documents.chat_server.ChatMessage;
import vn.ezisolutions.cloud.product_service.repositories.chat_server.ChatConversationRepository;
import vn.ezisolutions.cloud.product_service.repositories.chat_server.ChatMessageRepository;

@Service
public class AdminChatService {

    @Autowired
    private ChatConversationRepository conversationRepository;

    @Autowired
    private ChatMessageRepository messageRepository;

    // Lấy danh sách conversations có phân trang.

    public Page<ChatConversation> getConversations(PaginationRequest request) {
        int page = (request.getPage() != null ? request.getPage() : 1) - 1; // convert 1-indexed to 0-indexed
        int limit = request.getLimit() != null ? request.getLimit() : 20;
        Pageable pageable = PageRequest.of(page, limit);

        String searchText = request.getSearchText();
        if (searchText != null && !searchText.trim().isEmpty()) {
            return conversationRepository.findByUserIdContainingIgnoreCaseOrderByUpdatedAtDesc(
                    searchText.trim(), pageable);
        }

        return conversationRepository.findAllByOrderByUpdatedAtDesc(pageable);
    }

    // Lấy danh sách messages theo conversationId có phân trang.

    public Page<ChatMessage> getMessages(String conversationId, PaginationRequest request) {
        int page = (request.getPage() != null ? request.getPage() : 1) - 1;
        int limit = request.getLimit() != null ? request.getLimit() : 50;
        Pageable pageable = PageRequest.of(page, limit);

        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId, pageable);
    }


}
