package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.CangkuxinxiEntity;
import com.cl.entity.view.CangkuxinxiView;

import com.cl.service.CangkuxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 仓库信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
@RestController
@RequestMapping("/cangkuxinxi")
public class CangkuxinxiController {
    @Autowired
    private CangkuxinxiService cangkuxinxiService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CangkuxinxiEntity cangkuxinxi,
                                                                                                                                    @RequestParam(required = false) Double cangkurongliangstart,
                    @RequestParam(required = false) Double cangkurongliangend,
                                                        HttpServletRequest request){
                                    EntityWrapper<CangkuxinxiEntity> ew = new EntityWrapper<CangkuxinxiEntity>();
                                                                                                                                                                                                if(cangkurongliangstart!=null) ew.ge("cangkurongliang", cangkurongliangstart);
                    if(cangkurongliangend!=null) ew.le("cangkurongliang", cangkurongliangend);
                                                                            
        
        
        PageUtils page = cangkuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cangkuxinxi), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CangkuxinxiEntity cangkuxinxi, 
                @RequestParam(required = false) Double cangkurongliangstart,
                @RequestParam(required = false) Double cangkurongliangend,
		HttpServletRequest request){
        EntityWrapper<CangkuxinxiEntity> ew = new EntityWrapper<CangkuxinxiEntity>();
                if(cangkurongliangstart!=null) ew.ge("cangkurongliang", cangkurongliangstart);
                if(cangkurongliangend!=null) ew.le("cangkurongliang", cangkurongliangend);

		PageUtils page = cangkuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cangkuxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CangkuxinxiEntity cangkuxinxi){
       	EntityWrapper<CangkuxinxiEntity> ew = new EntityWrapper<CangkuxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cangkuxinxi, "cangkuxinxi")); 
        return R.ok().put("data", cangkuxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CangkuxinxiEntity cangkuxinxi){
        EntityWrapper< CangkuxinxiEntity> ew = new EntityWrapper< CangkuxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cangkuxinxi, "cangkuxinxi")); 
		CangkuxinxiView cangkuxinxiView =  cangkuxinxiService.selectView(ew);
		return R.ok("查询仓库信息成功").put("data", cangkuxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CangkuxinxiEntity cangkuxinxi = cangkuxinxiService.selectById(id);
		cangkuxinxi = cangkuxinxiService.selectView(new EntityWrapper<CangkuxinxiEntity>().eq("id", id));
        return R.ok().put("data", cangkuxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CangkuxinxiEntity cangkuxinxi = cangkuxinxiService.selectById(id);
		cangkuxinxi = cangkuxinxiService.selectView(new EntityWrapper<CangkuxinxiEntity>().eq("id", id));
        return R.ok().put("data", cangkuxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增仓库信息")
    public R save(@RequestBody CangkuxinxiEntity cangkuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cangkuxinxi);
        cangkuxinxiService.insert(cangkuxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增仓库信息")
    @RequestMapping("/add")
    public R add(@RequestBody CangkuxinxiEntity cangkuxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cangkuxinxi);
        cangkuxinxiService.insert(cangkuxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改仓库信息")
    public R update(@RequestBody CangkuxinxiEntity cangkuxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cangkuxinxi);
        cangkuxinxiService.updateById(cangkuxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除仓库信息")
    public R delete(@RequestBody Long[] ids){
        cangkuxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
