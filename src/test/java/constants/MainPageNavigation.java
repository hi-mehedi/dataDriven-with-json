package constants;

import lombok.Getter;

@Getter
public enum MainPageNavigation {
    PASSWORD_PAGE("/forgot_password");

    private final String href;

    MainPageNavigation(String href) {
        this.href = href;
    }
}
