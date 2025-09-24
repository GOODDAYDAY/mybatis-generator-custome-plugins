package com.goody.utils.mybatis.plugin.model.dao;

import com.goody.utils.mybatis.plugin.model.entity.ExampleDoublePk;
import jakarta.annotation.Generated;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.delete.DeleteDSLCompleter;
import org.mybatis.dynamic.sql.select.CountDSLCompleter;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.update.UpdateDSL;
import org.mybatis.dynamic.sql.update.UpdateDSLCompleter;
import org.mybatis.dynamic.sql.update.UpdateModel;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.CommonCountMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonDeleteMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonInsertMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonUpdateMapper;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import static com.goody.utils.mybatis.plugin.model.dao.ExampleDoublePkDynamicSqlSupport.created;
import static com.goody.utils.mybatis.plugin.model.dao.ExampleDoublePkDynamicSqlSupport.exampleDoublePk;
import static com.goody.utils.mybatis.plugin.model.dao.ExampleDoublePkDynamicSqlSupport.id;
import static com.goody.utils.mybatis.plugin.model.dao.ExampleDoublePkDynamicSqlSupport.id2;
import static com.goody.utils.mybatis.plugin.model.dao.ExampleDoublePkDynamicSqlSupport.updated;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

@Mapper
public interface ExampleDoublePkMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<ExampleDoublePk>, CommonUpdateMapper {
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    BasicColumn[] selectList = BasicColumn.columnList(id, id2, created, updated);

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    static UpdateDSL<UpdateModel> updateAllColumns(ExampleDoublePk row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(id).equalTo(row::getId)
                .set(id2).equalTo(row::getId2)
                .set(created).equalTo(row::getCreated)
                .set(updated).equalTo(row::getUpdated);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(ExampleDoublePk row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(id).equalToWhenPresent(row::getId)
                .set(id2).equalToWhenPresent(row::getId2)
                .set(created).equalToWhenPresent(row::getCreated)
                .set(updated).equalToWhenPresent(row::getUpdated);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    @SelectProvider(type = SqlProviderAdapter.class, method = "select")
    @Results(id = "ExampleDoublePkResult", value = {
            @Result(column = "id", property = "id", jdbcType = JdbcType.BIGINT, id = true),
            @Result(column = "id2", property = "id2", jdbcType = JdbcType.BIGINT, id = true),
            @Result(column = "created", property = "created", jdbcType = JdbcType.TIMESTAMP),
            @Result(column = "updated", property = "updated", jdbcType = JdbcType.TIMESTAMP)
    })
    List<ExampleDoublePk> selectMany(SelectStatementProvider selectStatement);

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    @SelectProvider(type = SqlProviderAdapter.class, method = "select")
    @ResultMap("ExampleDoublePkResult")
    Optional<ExampleDoublePk> selectOne(SelectStatementProvider selectStatement);

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, exampleDoublePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, exampleDoublePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int deleteByPrimaryKey(Long id_, Long id2_) {
        return delete(c ->
                c.where(id, isEqualTo(id_))
                        .and(id2, isEqualTo(id2_))
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int insert(ExampleDoublePk row) {
        return MyBatis3Utils.insert(this::insert, row, exampleDoublePk, c ->
                c.map(id).toProperty("id")
                        .map(id2).toProperty("id2")
                        .map(created).toProperty("created")
                        .map(updated).toProperty("updated")
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int insertMultiple(Collection<ExampleDoublePk> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, exampleDoublePk, c ->
                c.map(id).toProperty("id")
                        .map(id2).toProperty("id2")
                        .map(created).toProperty("created")
                        .map(updated).toProperty("updated")
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int insertSelective(ExampleDoublePk row) {
        return MyBatis3Utils.insert(this::insert, row, exampleDoublePk, c ->
                c.map(id).toPropertyWhenPresent("id", row::getId)
                        .map(id2).toPropertyWhenPresent("id2", row::getId2)
                        .map(created).toPropertyWhenPresent("created", row::getCreated)
                        .map(updated).toPropertyWhenPresent("updated", row::getUpdated)
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default Optional<ExampleDoublePk> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, exampleDoublePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default List<ExampleDoublePk> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, exampleDoublePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default List<ExampleDoublePk> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, exampleDoublePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default Optional<ExampleDoublePk> selectByPrimaryKey(Long id_, Long id2_) {
        return selectOne(c ->
                c.where(id, isEqualTo(id_))
                        .and(id2, isEqualTo(id2_))
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, exampleDoublePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int updateByPrimaryKey(ExampleDoublePk row) {
        return update(c ->
                c.set(created).equalTo(row::getCreated)
                        .set(updated).equalTo(row::getUpdated)
                        .where(id, isEqualTo(row::getId))
                        .and(id2, isEqualTo(row::getId2))
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_double_pk")
    default int updateByPrimaryKeySelective(ExampleDoublePk row) {
        return update(c ->
                c.set(created).equalToWhenPresent(row::getCreated)
                        .set(updated).equalToWhenPresent(row::getUpdated)
                        .where(id, isEqualTo(row::getId))
                        .and(id2, isEqualTo(row::getId2))
        );
    }

    @Insert({"<script>" +
            " INSERT IGNORE INTO example_double_pk" +
            " (`id`, `id2`, `created`, `updated`)" +
            " VALUES" +
            "(#{item.id}, #{item.id2}, #{item.created}, #{item.updated})" +
            "</script>"})
    void insertIgnoreCustom(@Param("item") ExampleDoublePk record);

    @Insert({"<script>" +
            " INSERT IGNORE INTO example_double_pk" +
            " (`id`, `id2`, `created`, `updated`)" +
            " VALUES" +
            "<foreach collection='items' item='item' separator=','>" +
            "(#{item.id}, #{item.id2}, #{item.created}, #{item.updated})" +
            "</foreach> " +
            "</script>"})
    void insertIgnoreBatchCustom(@Param("items") Collection<ExampleDoublePk> records);

    @Insert({"<script>" +
            " INSERT INTO example_double_pk" +
            "(`id`, `id2`, `created`, `updated`)" +
            " VALUES" +
            "(#{item.id}, #{item.id2}, #{item.created}, #{item.updated})" +
            " AS r" +
            " ON DUPLICATE KEY UPDATE" +
            "  created = r.created, updated = r.updated" +
            "</script>"})
    void insertOnDuplicateKeyCustom(@Param("item") ExampleDoublePk record);

    @Insert({"<script>" +
            " INSERT INTO example_double_pk" +
            " (`id`, `id2`, `created`, `updated`)" +
            " values" +
            "<foreach collection='items' item='item' separator=','>" +
            "(#{item.id}, #{item.id2}, #{item.created}, #{item.updated})" +
            "</foreach> " +
            " AS r" +
            " ON DUPLICATE KEY UPDATE" +
            "  created = r.created, updated = r.updated" +
            "</script>"})
    void insertOnDuplicateKeyBatchCustom(@Param("items") Collection<ExampleDoublePk> records);

    @Insert({"<script>" +
            " REPLACE INTO example_double_pk" +
            " (`id`, `id2`, `created`, `updated`)" +
            " VALUES" +
            "(#{item.id}, #{item.id2}, #{item.created}, #{item.updated})" +
            "</script>"})
    void replaceIntoCustom(@Param("item") ExampleDoublePk record);

    @Insert({"<script>" +
            " REPLACE INTO example_double_pk" +
            " (`id`, `id2`, `created`, `updated`)" +
            " VALUES" +
            "<foreach collection='items' item='item' separator=','>" +
            "(#{item.id}, #{item.id2}, #{item.created}, #{item.updated})" +
            "</foreach> " +
            "</script>"})
    void replaceIntoBatchCustom(@Param("items") Collection<ExampleDoublePk> records);
}
