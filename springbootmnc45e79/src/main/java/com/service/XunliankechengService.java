package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XunliankechengEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XunliankechengVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XunliankechengView;


/**
 * 训练课程
 *
 * @author 
 * @email 
 * @date 2025-02-27 17:00:29
 */
public interface XunliankechengService extends IService<XunliankechengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XunliankechengVO> selectListVO(Wrapper<XunliankechengEntity> wrapper);
   	
   	XunliankechengVO selectVO(@Param("ew") Wrapper<XunliankechengEntity> wrapper);
   	
   	List<XunliankechengView> selectListView(Wrapper<XunliankechengEntity> wrapper);
   	
   	XunliankechengView selectView(@Param("ew") Wrapper<XunliankechengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XunliankechengEntity> wrapper);

   	

}

