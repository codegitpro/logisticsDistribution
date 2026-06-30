package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.WuliugongzuoyuanDao;
import com.cl.entity.WuliugongzuoyuanEntity;
import com.cl.service.WuliugongzuoyuanService;
import com.cl.entity.view.WuliugongzuoyuanView;

@Service("wuliugongzuoyuanService")
public class WuliugongzuoyuanServiceImpl extends ServiceImpl<WuliugongzuoyuanDao, WuliugongzuoyuanEntity> implements WuliugongzuoyuanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WuliugongzuoyuanEntity> page = this.selectPage(
                new Query<WuliugongzuoyuanEntity>(params).getPage(),
                new EntityWrapper<WuliugongzuoyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<WuliugongzuoyuanEntity> wrapper) {
		  Page<WuliugongzuoyuanView> page =new Query<WuliugongzuoyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<WuliugongzuoyuanView> selectListView(Wrapper<WuliugongzuoyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WuliugongzuoyuanView selectView(Wrapper<WuliugongzuoyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
