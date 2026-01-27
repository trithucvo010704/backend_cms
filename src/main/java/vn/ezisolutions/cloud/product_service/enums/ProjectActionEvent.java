package vn.ezisolutions.cloud.product_service.enums;

import lombok.Getter;

@Getter
public enum ProjectActionEvent {
    CREATED("project.created"),
    UPDATED("project.updated"),
    DELETED("project.deleted");

    private final String value;

    ProjectActionEvent(String value) {
        this.value = value;
    }

    public static ProjectActionEvent fromValue(String value) {
        for (ProjectActionEvent status : ProjectActionEvent.values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid status value: " + value);
    }
}
