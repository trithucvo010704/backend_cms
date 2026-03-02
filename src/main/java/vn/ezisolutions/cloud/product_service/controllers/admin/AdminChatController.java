package vn.ezisolutions.cloud.product_service.controllers.admin;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import vn.ezisolutions.cloud.product_service.core.BaseResponse;
import vn.ezisolutions.cloud.product_service.core.PaginationRequest;
import vn.ezisolutions.cloud.product_service.documents.chat_server.ChatConversation;
import vn.ezisolutions.cloud.product_service.documents.chat_server.ChatMessage;
import vn.ezisolutions.cloud.product_service.services.chat.AdminChatService;

@RestController
@RequestMapping("/api/admin/chat")
public class AdminChatController {

    @Autowired
    private AdminChatService adminChatService;

    // Lấy danh sách hội thoại có phân trang.
    @GetMapping("/conversations")
    public BaseResponse getConversations(@Valid @ModelAttribute PaginationRequest request) {
        try {
            Page<ChatConversation> conversations = adminChatService.getConversations(request);
            return new BaseResponse(conversations);
        } catch (Exception e) {
            return BaseResponse.fail(e.getMessage());
        }
    }
    // Lấy chi tiết tin nhắn của 1 hội thoại.

    @GetMapping("/conversations/{id}/messages")
    public BaseResponse getMessages(
            @PathVariable("id") String conversationId,
            @Valid @ModelAttribute PaginationRequest request) {
        try {
            Page<ChatMessage> messages = adminChatService.getMessages(conversationId, request);
            return new BaseResponse(messages);
        } catch (Exception e) {
            return BaseResponse.fail(e.getMessage());
        }
    }


}
