package com.goody.utils.mybatis.plugin.model.dao;

import jakarta.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

import java.sql.JDBCType;
import java.time.LocalDateTime;

public final class ExampleDoublePkDynamicSqlSupport {
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    public static final ExampleDoublePk exampleDoublePk = new ExampleDoublePk();

    /**
     * Database Column Remarks:
     * id
     */
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source field: example_double_pk.id")
    public static final SqlColumn<Long> id = exampleDoublePk.id;

    /**
     * Database Column Remarks:
     * id2
     */
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source field: example_double_pk.id2")
    public static final SqlColumn<Long> id2 = exampleDoublePk.id2;

    /**
     * Database Column Remarks:
     * create time
     */
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source field: example_double_pk.created")
    public static final SqlColumn<LocalDateTime> created = exampleDoublePk.created;

    /**
     * Database Column Remarks:
     * update time
     */
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source field: example_double_pk.updated")
    public static final SqlColumn<LocalDateTime> updated = exampleDoublePk.updated;

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    public static final class ExampleDoublePk extends AliasableSqlTable<ExampleDoublePk> {
        public final SqlColumn<Long> id = column("id", JDBCType.BIGINT);

        public final SqlColumn<Long> id2 = column("id2", JDBCType.BIGINT);

        public final SqlColumn<LocalDateTime> created = column("created", JDBCType.TIMESTAMP);

        public final SqlColumn<LocalDateTime> updated = column("updated", JDBCType.TIMESTAMP);

        public ExampleDoublePk() {
            super("example_double_pk", ExampleDoublePk::new);
        }
    }
}
