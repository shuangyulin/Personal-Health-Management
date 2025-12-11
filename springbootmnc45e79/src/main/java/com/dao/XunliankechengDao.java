package com.dao;

import com.entity.XunliankechengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XunliankechengVO;
import com.entity.view.XunliankechengView;


/**
 * 训练课程
 * 
 * @author 
 * @email 
 * @date 2025-02-27 17:00:29
 */
public interface XunliankechengDao extends BaseMapper<XunliankechengEntity> {
	
	List<XunliankechengVO> selectListVO(@Param("ew") Wrapper<XunliankechengEntity> wrapper);
	
	XunliankechengVO selectVO(@Param("ew") Wrapper<XunliankechengEntity> wrapper);
	
	List<XunliankechengView> selectListView(@Param("ew") Wrapper<XunliankechengEntity> wrapper);

	List<XunliankechengView> selectListView(Pagination page,@Param("ew") Wrapper<XunliankechengEntity> wrapper);

	
	XunliankechengView selectView(@Param("ew") Wrapper<XunliankechengEntity> wrapper);
	

}
