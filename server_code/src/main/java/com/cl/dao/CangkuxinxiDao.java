package com.cl.dao;

import com.cl.entity.CangkuxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CangkuxinxiView;


/**
 * 仓库信息
 * 
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
public interface CangkuxinxiDao extends BaseMapper<CangkuxinxiEntity> {
	
	List<CangkuxinxiView> selectListView(@Param("ew") Wrapper<CangkuxinxiEntity> wrapper);

	List<CangkuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<CangkuxinxiEntity> wrapper);
	
	CangkuxinxiView selectView(@Param("ew") Wrapper<CangkuxinxiEntity> wrapper);


}
