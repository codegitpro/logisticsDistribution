package com.cl.dao;

import com.cl.entity.PandianxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PandianxinxiView;


/**
 * 盘点信息
 * 
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
public interface PandianxinxiDao extends BaseMapper<PandianxinxiEntity> {
	
	List<PandianxinxiView> selectListView(@Param("ew") Wrapper<PandianxinxiEntity> wrapper);

	List<PandianxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<PandianxinxiEntity> wrapper);
	
	PandianxinxiView selectView(@Param("ew") Wrapper<PandianxinxiEntity> wrapper);


}
