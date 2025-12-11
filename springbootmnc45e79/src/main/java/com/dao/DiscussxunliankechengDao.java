package com.dao;

import com.entity.DiscussxunliankechengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussxunliankechengVO;
import com.entity.view.DiscussxunliankechengView;


/**
 * 训练课程评论表
 * 
 * @author 
 * @email 
 * @date 2025-02-27 17:00:31
 */
public interface DiscussxunliankechengDao extends BaseMapper<DiscussxunliankechengEntity> {
	
	List<DiscussxunliankechengVO> selectListVO(@Param("ew") Wrapper<DiscussxunliankechengEntity> wrapper);
	
	DiscussxunliankechengVO selectVO(@Param("ew") Wrapper<DiscussxunliankechengEntity> wrapper);
	
	List<DiscussxunliankechengView> selectListView(@Param("ew") Wrapper<DiscussxunliankechengEntity> wrapper);

	List<DiscussxunliankechengView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussxunliankechengEntity> wrapper);

	
	DiscussxunliankechengView selectView(@Param("ew") Wrapper<DiscussxunliankechengEntity> wrapper);
	

}
