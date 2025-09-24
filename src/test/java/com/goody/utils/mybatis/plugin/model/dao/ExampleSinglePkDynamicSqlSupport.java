package com.goody.utils.mybatis.plugin.model.dao;

import jakarta.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

import java.sql.JDBCType;
import java.time.LocalDateTime;

public final class ExampleSinglePkDynamicSqlSupport {
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    public static final ExampleSinglePk exampleSinglePk = new ExampleSinglePk();

    /**
     * Database Column Remarks:
     * id
     */
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source field: example_single_pk.id")
    public static final SqlColumn<Long> id = exampleSinglePk.id;

    /**
     * Database Column Remarks:
     * create time
     */
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source field: example_single_pk.created")
    public static final SqlColumn<LocalDateTime> created = exampleSinglePk.created;

    /**
     * Database Column Remarks:
     * update time
     */
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source field: example_single_pk.updated")
    public static final SqlColumn<LocalDateTime> updated = exampleSinglePk.updated;

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    public static final class ExampleSinglePk extends AliasableSqlTable<ExampleSinglePk> {
        public final SqlColumn<Long> id = column("id", JDBCType.BIGINT);

        public final SqlColumn<LocalDateTime> created = column("created", JDBCType.TIMESTAMP);

        public final SqlColumn<LocalDateTime> updated = column("updated", JDBCType.TIMESTAMP);

        public ExampleSinglePk() {
            super("example_single_pk", ExampleSinglePk::new);
        }
    }
}
