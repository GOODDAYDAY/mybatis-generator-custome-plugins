package com.goody.utils.mybatis.plugin.model.dao;

import com.goody.utils.mybatis.plugin.model.entity.ExampleSinglePk;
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

import static com.goody.utils.mybatis.plugin.model.dao.ExampleSinglePkDynamicSqlSupport.created;
import static com.goody.utils.mybatis.plugin.model.dao.ExampleSinglePkDynamicSqlSupport.exampleSinglePk;
import static com.goody.utils.mybatis.plugin.model.dao.ExampleSinglePkDynamicSqlSupport.id;
import static com.goody.utils.mybatis.plugin.model.dao.ExampleSinglePkDynamicSqlSupport.updated;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

@Mapper
public interface ExampleSinglePkMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<ExampleSinglePk>, CommonUpdateMapper {
    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    BasicColumn[] selectList = BasicColumn.columnList(id, created, updated);

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    static UpdateDSL<UpdateModel> updateAllColumns(ExampleSinglePk row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(id).equalTo(row::getId)
                .set(created).equalTo(row::getCreated)
                .set(updated).equalTo(row::getUpdated);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(ExampleSinglePk row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(id).equalToWhenPresent(row::getId)
                .set(created).equalToWhenPresent(row::getCreated)
                .set(updated).equalToWhenPresent(row::getUpdated);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    @SelectProvider(type = SqlProviderAdapter.class, method = "select")
    @Results(id = "ExampleSinglePkResult", value = {
            @Result(column = "id", property = "id", jdbcType = JdbcType.BIGINT, id = true),
            @Result(column = "created", property = "created", jdbcType = JdbcType.TIMESTAMP),
            @Result(column = "updated", property = "updated", jdbcType = JdbcType.TIMESTAMP)
    })
    List<ExampleSinglePk> selectMany(SelectStatementProvider selectStatement);

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    @SelectProvider(type = SqlProviderAdapter.class, method = "select")
    @ResultMap("ExampleSinglePkResult")
    Optional<ExampleSinglePk> selectOne(SelectStatementProvider selectStatement);

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, exampleSinglePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, exampleSinglePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int deleteByPrimaryKey(Long id_) {
        return delete(c ->
                c.where(id, isEqualTo(id_))
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int insert(ExampleSinglePk row) {
        return MyBatis3Utils.insert(this::insert, row, exampleSinglePk, c ->
                c.map(id).toProperty("id")
                        .map(created).toProperty("created")
                        .map(updated).toProperty("updated")
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int insertMultiple(Collection<ExampleSinglePk> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, exampleSinglePk, c ->
                c.map(id).toProperty("id")
                        .map(created).toProperty("created")
                        .map(updated).toProperty("updated")
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int insertSelective(ExampleSinglePk row) {
        return MyBatis3Utils.insert(this::insert, row, exampleSinglePk, c ->
                c.map(id).toPropertyWhenPresent("id", row::getId)
                        .map(created).toPropertyWhenPresent("created", row::getCreated)
                        .map(updated).toPropertyWhenPresent("updated", row::getUpdated)
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default Optional<ExampleSinglePk> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, exampleSinglePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default List<ExampleSinglePk> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, exampleSinglePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default List<ExampleSinglePk> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, exampleSinglePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default Optional<ExampleSinglePk> selectByPrimaryKey(Long id_) {
        return selectOne(c ->
                c.where(id, isEqualTo(id_))
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, exampleSinglePk, completer);
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int updateByPrimaryKey(ExampleSinglePk row) {
        return update(c ->
                c.set(created).equalTo(row::getCreated)
                        .set(updated).equalTo(row::getUpdated)
                        .where(id, isEqualTo(row::getId))
        );
    }

    @Generated(value = "org.mybatis.generator.api.MyBatisGenerator", comments = "Source Table: example_single_pk")
    default int updateByPrimaryKeySelective(ExampleSinglePk row) {
        return update(c ->
                c.set(created).equalToWhenPresent(row::getCreated)
                        .set(updated).equalToWhenPresent(row::getUpdated)
                        .where(id, isEqualTo(row::getId))
        );
    }

    @Insert({"<script>" +
            " INSERT IGNORE INTO example_single_pk" +
            " (`id`, `created`, `updated`)" +
            " VALUES" +
            "(#{item.id}, #{item.created}, #{item.updated})" +
            "</script>"})
    void insertIgnoreCustom(@Param("item") ExampleSinglePk record);

    @Insert({"<script>" +
            " INSERT IGNORE INTO example_single_pk" +
            " (`id`, `created`, `updated`)" +
            " VALUES" +
            "<foreach collection='items' item='item' separator=','>" +
            "(#{item.id}, #{item.created}, #{item.updated})" +
            "</foreach> " +
            "</script>"})
    void insertIgnoreBatchCustom(@Param("items") Collection<ExampleSinglePk> records);

    @Insert({"<script>" +
            " INSERT INTO example_single_pk" +
            "(`id`, `created`, `updated`)" +
            " VALUES" +
            "(#{item.id}, #{item.created}, #{item.updated})" +
            " AS r" +
            " ON DUPLICATE KEY UPDATE" +
            "  created = r.created, updated = r.updated" +
            "</script>"})
    void insertOnDuplicateKeyCustom(@Param("item") ExampleSinglePk record);

    @Insert({"<script>" +
            " INSERT INTO example_single_pk" +
            " (`id`, `created`, `updated`)" +
            " values" +
            "<foreach collection='items' item='item' separator=','>" +
            "(#{item.id}, #{item.created}, #{item.updated})" +
            "</foreach> " +
            " AS r" +
            " ON DUPLICATE KEY UPDATE" +
            "  created = r.created, updated = r.updated" +
            "</script>"})
    void insertOnDuplicateKeyBatchCustom(@Param("items") Collection<ExampleSinglePk> records);

    @Insert({"<script>" +
            " REPLACE INTO example_single_pk" +
            " (`id`, `created`, `updated`)" +
            " VALUES" +
            "(#{item.id}, #{item.created}, #{item.updated})" +
            "</script>"})
    void replaceIntoCustom(@Param("item") ExampleSinglePk record);

    @Insert({"<script>" +
            " REPLACE INTO example_single_pk" +
            " (`id`, `created`, `updated`)" +
            " VALUES" +
            "<foreach collection='items' item='item' separator=','>" +
            "(#{item.id}, #{item.created}, #{item.updated})" +
            "</foreach> " +
            "</script>"})
    void replaceIntoBatchCustom(@Param("items") Collection<ExampleSinglePk> records);
}
