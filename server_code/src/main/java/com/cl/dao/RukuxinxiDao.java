package com.cl.dao;

import com.cl.entity.RukuxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.RukuxinxiView;


/**
 * 入库信息
 * 
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
public interface RukuxinxiDao extends BaseMapper<RukuxinxiEntity> {
	
	List<RukuxinxiView> selectListView(@Param("ew") Wrapper<RukuxinxiEntity> wrapper);

	List<RukuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<RukuxinxiEntity> wrapper);
	
	RukuxinxiView selectView(@Param("ew") Wrapper<RukuxinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<RukuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<RukuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<RukuxinxiEntity> wrapper);



}
