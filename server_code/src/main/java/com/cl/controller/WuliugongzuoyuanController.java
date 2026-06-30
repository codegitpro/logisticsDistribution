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

import com.cl.entity.WuliugongzuoyuanEntity;
import com.cl.entity.view.WuliugongzuoyuanView;

import com.cl.service.WuliugongzuoyuanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 物流工作员
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-04 21:53:20
 */
@RestController
@RequestMapping("/wuliugongzuoyuan")
public class WuliugongzuoyuanController {
    @Autowired
    private WuliugongzuoyuanService wuliugongzuoyuanService;



	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		WuliugongzuoyuanEntity u = wuliugongzuoyuanService.selectOne(new EntityWrapper<WuliugongzuoyuanEntity>().eq("gongzuoyuanzhanghao", username));
        if(u==null || !u.getMima().equals(password)) {
            return R.error("账号或密码不正确");
        }
		String token = tokenService.generateToken(u.getId(), username,"wuliugongzuoyuan",  "管理员" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody WuliugongzuoyuanEntity wuliugongzuoyuan){
    	//ValidatorUtils.validateEntity(wuliugongzuoyuan);
                            WuliugongzuoyuanEntity u = wuliugongzuoyuanService.selectOne(new EntityWrapper<WuliugongzuoyuanEntity>().eq("gongzuoyuanzhanghao", wuliugongzuoyuan.getGongzuoyuanzhanghao()));
                                                                                    		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		wuliugongzuoyuan.setId(uId);
        wuliugongzuoyuanService.insert(wuliugongzuoyuan);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        return R.ok().put("data", wuliugongzuoyuanService.selectView(new EntityWrapper<WuliugongzuoyuanEntity>().eq("id", id)));
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	WuliugongzuoyuanEntity u = wuliugongzuoyuanService.selectOne(new EntityWrapper<WuliugongzuoyuanEntity>().eq("gongzuoyuanzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        wuliugongzuoyuanService.updateById(u);
        return R.ok("密码已重置为：123456");
    }




    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WuliugongzuoyuanEntity wuliugongzuoyuan,
                                                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<WuliugongzuoyuanEntity> ew = new EntityWrapper<WuliugongzuoyuanEntity>();
                                                                                                                                                                                                                                        
        
        
        PageUtils page = wuliugongzuoyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuliugongzuoyuan), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WuliugongzuoyuanEntity wuliugongzuoyuan, 
		HttpServletRequest request){
        EntityWrapper<WuliugongzuoyuanEntity> ew = new EntityWrapper<WuliugongzuoyuanEntity>();

		PageUtils page = wuliugongzuoyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuliugongzuoyuan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WuliugongzuoyuanEntity wuliugongzuoyuan){
       	EntityWrapper<WuliugongzuoyuanEntity> ew = new EntityWrapper<WuliugongzuoyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wuliugongzuoyuan, "wuliugongzuoyuan")); 
        return R.ok().put("data", wuliugongzuoyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WuliugongzuoyuanEntity wuliugongzuoyuan){
        EntityWrapper< WuliugongzuoyuanEntity> ew = new EntityWrapper< WuliugongzuoyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wuliugongzuoyuan, "wuliugongzuoyuan")); 
		WuliugongzuoyuanView wuliugongzuoyuanView =  wuliugongzuoyuanService.selectView(ew);
		return R.ok("查询物流工作员成功").put("data", wuliugongzuoyuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WuliugongzuoyuanEntity wuliugongzuoyuan = wuliugongzuoyuanService.selectById(id);
		wuliugongzuoyuan = wuliugongzuoyuanService.selectView(new EntityWrapper<WuliugongzuoyuanEntity>().eq("id", id));
        return R.ok().put("data", wuliugongzuoyuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WuliugongzuoyuanEntity wuliugongzuoyuan = wuliugongzuoyuanService.selectById(id);
		wuliugongzuoyuan = wuliugongzuoyuanService.selectView(new EntityWrapper<WuliugongzuoyuanEntity>().eq("id", id));
        return R.ok().put("data", wuliugongzuoyuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增物流工作员")
    public R save(@RequestBody WuliugongzuoyuanEntity wuliugongzuoyuan, HttpServletRequest request){
        if(wuliugongzuoyuanService.selectCount(new EntityWrapper<WuliugongzuoyuanEntity>().eq("gongzuoyuanzhanghao", wuliugongzuoyuan.getGongzuoyuanzhanghao()))>0) {
            return R.error("工作员账号已存在");
        }
    	wuliugongzuoyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(wuliugongzuoyuan);
        WuliugongzuoyuanEntity u = wuliugongzuoyuanService.selectOne(new EntityWrapper<WuliugongzuoyuanEntity>().eq("gongzuoyuanzhanghao", wuliugongzuoyuan.getGongzuoyuanzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		wuliugongzuoyuan.setId(new Date().getTime());
        wuliugongzuoyuanService.insert(wuliugongzuoyuan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增物流工作员")
    @RequestMapping("/add")
    public R add(@RequestBody WuliugongzuoyuanEntity wuliugongzuoyuan, HttpServletRequest request){
        if(wuliugongzuoyuanService.selectCount(new EntityWrapper<WuliugongzuoyuanEntity>().eq("gongzuoyuanzhanghao", wuliugongzuoyuan.getGongzuoyuanzhanghao()))>0) {
            return R.error("工作员账号已存在");
        }
    	wuliugongzuoyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(wuliugongzuoyuan);
        WuliugongzuoyuanEntity u = wuliugongzuoyuanService.selectOne(new EntityWrapper<WuliugongzuoyuanEntity>().eq("gongzuoyuanzhanghao", wuliugongzuoyuan.getGongzuoyuanzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		wuliugongzuoyuan.setId(new Date().getTime());
        wuliugongzuoyuanService.insert(wuliugongzuoyuan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改物流工作员")
    public R update(@RequestBody WuliugongzuoyuanEntity wuliugongzuoyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuliugongzuoyuan);
        wuliugongzuoyuanService.updateById(wuliugongzuoyuan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除物流工作员")
    public R delete(@RequestBody Long[] ids){
        wuliugongzuoyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
