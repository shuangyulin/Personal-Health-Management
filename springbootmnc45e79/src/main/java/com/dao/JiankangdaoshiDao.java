package com.dao;

import com.entity.JiankangdaoshiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiankangdaoshiVO;
import com.entity.view.JiankangdaoshiView;


/**
 * 健康导师
 * 
 * @author 
 * @email 
 * @date 2025-02-27 17:00:29
 */
public interface JiankangdaoshiDao extends BaseMapper<JiankangdaoshiEntity> {
	
	List<JiankangdaoshiVO> selectListVO(@Param("ew") Wrapper<JiankangdaoshiEntity> wrapper);
	
	JiankangdaoshiVO selectVO(@Param("ew") Wrapper<JiankangdaoshiEntity> wrapper);
	
	List<JiankangdaoshiView> selectListView(@Param("ew") Wrapper<JiankangdaoshiEntity> wrapper);

	List<JiankangdaoshiView> selectListView(Pagination page,@Param("ew") Wrapper<JiankangdaoshiEntity> wrapper);

	
	JiankangdaoshiView selectView(@Param("ew") Wrapper<JiankangdaoshiEntity> wrapper);
	

}
