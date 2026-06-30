package com.cl.dao;

import com.cl.entity.PeisonghuowuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PeisonghuowuView;


/**
 * 配送货物
 * 
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
public interface PeisonghuowuDao extends BaseMapper<PeisonghuowuEntity> {
	
	List<PeisonghuowuView> selectListView(@Param("ew") Wrapper<PeisonghuowuEntity> wrapper);

	List<PeisonghuowuView> selectListView(Pagination page,@Param("ew") Wrapper<PeisonghuowuEntity> wrapper);
	
	PeisonghuowuView selectView(@Param("ew") Wrapper<PeisonghuowuEntity> wrapper);


}
