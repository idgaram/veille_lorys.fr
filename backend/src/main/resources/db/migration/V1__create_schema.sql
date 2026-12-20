CREATE TABLE tag (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    slug VARCHAR(40) NOT NULL UNIQUE
        constraint tag_slug_format CHECK (slug ~ '^[a-z0-9-]+$'),
    name VARCHAR(40) NOT NULL,
    color VARCHAR(7) NOT NULL
        constraint tag_color_format check (color ~'^#[0-9A-Fa-f]{6}$')
);

CREATE TABLE article (
    id BIGINT generated always as identity PRIMARY KEY,
    slug VARCHAR(120) NOT NULL UNIQUE,
    title VARCHAR(160) NOT NULL,
    excerpt VARCHAR(300) NOT NULL,
    content TEXT NOT NULL,
    status VARCHAR(16) NOT NULL default 'DRAFT'
        constraint article_status_values check (status in ('DRAFT', 'PUBLISHED')),
    published_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ  NOT NULL default now(),
    updated_at TIMESTAMPTZ  NOT NULL default now(),
    constraint article_published_has_date check (status <> 'PUBLISHED' or published_at is NOT NULL)
);

CREATE TABLE article_tag (
    article_id BIGINT NOT NULL REFERENCES article (id) ON DELETE CASCADE,
    tag_id BIGINT NOT NULL REFERENCES tag (id) ON DELETE CASCADE,
    PRIMARY KEY(article_id, tag_id)
);

CREATE TABLE source (
    id BIGINT generated always as identity primary key,
    article_id BIGINT not null references article (id) on delete CASCADE,
    title VARCHAR(160) not null,
    url VARCHAR(500) NOT NULL,
    position int NOT NULL
);

create index article_status_published_at_idx on article (status, published_at DESC);
create index article_tag_tag_id_idx on article_tag (tag_id);
create index source_article_id_idx on source (article_id);

