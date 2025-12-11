package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiankangdaoshiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiankangdaoshiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiankangdaoshiView;


/**
 * 健康导师
 *
 * @author 
 * @email 
 * @date 2025-02-27 17:00:29
 */
public interface JiankangdaoshiService extends IService<JiankangdaoshiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiankangdaoshiVO> selectListVO(Wrapper<JiankangdaoshiEntity> wrapper);
   	
   	JiankangdaoshiVO selectVO(@Param("ew") Wrapper<JiankangdaoshiEntity> wrapper);
   	
   	List<JiankangdaoshiView> selectListView(Wrapper<JiankangdaoshiEntity> wrapper);
   	
   	JiankangdaoshiView selectView(@Param("ew") Wrapper<JiankangdaoshiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiankangdaoshiEntity> wrapper);

   	

}

