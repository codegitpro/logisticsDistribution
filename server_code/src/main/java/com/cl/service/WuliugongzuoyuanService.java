package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.WuliugongzuoyuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WuliugongzuoyuanView;


/**
 * 物流工作员
 *
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
public interface WuliugongzuoyuanService extends IService<WuliugongzuoyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WuliugongzuoyuanView> selectListView(Wrapper<WuliugongzuoyuanEntity> wrapper);
   	
   	WuliugongzuoyuanView selectView(@Param("ew") Wrapper<WuliugongzuoyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<WuliugongzuoyuanEntity> wrapper);
   	
   
}

