package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussxunliankechengEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussxunliankechengVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussxunliankechengView;


/**
 * 训练课程评论表
 *
 * @author 
 * @email 
 * @date 2025-02-27 17:00:31
 */
public interface DiscussxunliankechengService extends IService<DiscussxunliankechengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussxunliankechengVO> selectListVO(Wrapper<DiscussxunliankechengEntity> wrapper);
   	
   	DiscussxunliankechengVO selectVO(@Param("ew") Wrapper<DiscussxunliankechengEntity> wrapper);
   	
   	List<DiscussxunliankechengView> selectListView(Wrapper<DiscussxunliankechengEntity> wrapper);
   	
   	DiscussxunliankechengView selectView(@Param("ew") Wrapper<DiscussxunliankechengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussxunliankechengEntity> wrapper);

   	

}

