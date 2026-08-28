
```mermaid
erDiagram
    
    ROLES {
        BIGINT id PK
        VARCHAR name UK
        DATETIME created_at
        DATETIME updated_at
    }

    USERS {
        BIGINT id PK
        VARCHAR login_id UK
        VARCHAR nickname UK
        VARCHAR password_hash
        DATETIME created_at
        DATETIME updated_at
        DATETIME deleted_at
    }

    NOTE_GROUPS {
        BIGINT id PK
        VARCHAR name
        DATETIME created_at
        DATETIME updated_at
    }

    GROUP_MEMBERS {
        BIGINT id PK
        BIGINT user_id FK
        BIGINT note_group_id FK
        BIGINT role_id FK
        DATETIME created_at
        DATETIME updated_at
    }

    NOTES {
        BIGINT id PK
        BIGINT group_id FK
        BIGINT user_id FK
        BIGINT assignee FK
        BIGINT update_user_id FK
        VARCHAR title
        TEXT content
        ENUM status
        DATETIME created_at
        DATETIME updated_at
    }

    INVITATIONS {
        BIGINT id PK
        BIGINT group_id FK
        BIGINT owner_id FK
        BIGINT participant_id FK
        VARCHAR code UK
        ENUM status
        DATETIME expired_at
        DATETIME created_at
        DATETIME updated_at
    }


    ROLES ||--o{ GROUP_MEMBERS : "has"

    USERS ||--o{ GROUP_MEMBERS : "joins"
    NOTE_GROUPS ||--o{ GROUP_MEMBERS : "contains"

    NOTE_GROUPS ||--o{ NOTES : "contains"

    USERS ||--o{ NOTES : "creates"
    USERS ||--o{ NOTES : "assigned"
    USERS ||--o{ NOTES : "updates"

    NOTE_GROUPS ||--o{ INVITATIONS : "has"
    USERS ||--o{ INVITATIONS : "creates"
    USERS ||--o{ INVITATIONS : "receives"
```