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

import com.cl.entity.PeisonghuowuEntity;
import com.cl.entity.view.PeisonghuowuView;

import com.cl.service.PeisonghuowuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 配送货物
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
@RestController
@RequestMapping("/peisonghuowu")
public class PeisonghuowuController {
    @Autowired
    private PeisonghuowuService peisonghuowuService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PeisonghuowuEntity peisonghuowu,
                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    peisonghuowu.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<PeisonghuowuEntity> ew = new EntityWrapper<PeisonghuowuEntity>();
                                                                                                                                                                                                                                            
        
        
        PageUtils page = peisonghuowuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, peisonghuowu), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PeisonghuowuEntity peisonghuowu, 
		HttpServletRequest request){
        EntityWrapper<PeisonghuowuEntity> ew = new EntityWrapper<PeisonghuowuEntity>();

		PageUtils page = peisonghuowuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, peisonghuowu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PeisonghuowuEntity peisonghuowu){
       	EntityWrapper<PeisonghuowuEntity> ew = new EntityWrapper<PeisonghuowuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( peisonghuowu, "peisonghuowu")); 
        return R.ok().put("data", peisonghuowuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PeisonghuowuEntity peisonghuowu){
        EntityWrapper< PeisonghuowuEntity> ew = new EntityWrapper< PeisonghuowuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( peisonghuowu, "peisonghuowu")); 
		PeisonghuowuView peisonghuowuView =  peisonghuowuService.selectView(ew);
		return R.ok("查询配送货物成功").put("data", peisonghuowuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PeisonghuowuEntity peisonghuowu = peisonghuowuService.selectById(id);
		peisonghuowu = peisonghuowuService.selectView(new EntityWrapper<PeisonghuowuEntity>().eq("id", id));
        return R.ok().put("data", peisonghuowu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PeisonghuowuEntity peisonghuowu = peisonghuowuService.selectById(id);
		peisonghuowu = peisonghuowuService.selectView(new EntityWrapper<PeisonghuowuEntity>().eq("id", id));
        return R.ok().put("data", peisonghuowu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增配送货物")
    public R save(@RequestBody PeisonghuowuEntity peisonghuowu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(peisonghuowu);
        peisonghuowuService.insert(peisonghuowu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增配送货物")
    @RequestMapping("/add")
    public R add(@RequestBody PeisonghuowuEntity peisonghuowu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(peisonghuowu);
        peisonghuowuService.insert(peisonghuowu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改配送货物")
    public R update(@RequestBody PeisonghuowuEntity peisonghuowu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(peisonghuowu);
        peisonghuowuService.updateById(peisonghuowu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除配送货物")
    public R delete(@RequestBody Long[] ids){
        peisonghuowuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
