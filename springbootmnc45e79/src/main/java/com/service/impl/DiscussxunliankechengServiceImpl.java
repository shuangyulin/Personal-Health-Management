package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscussxunliankechengDao;
import com.entity.DiscussxunliankechengEntity;
import com.service.DiscussxunliankechengService;
import com.entity.vo.DiscussxunliankechengVO;
import com.entity.view.DiscussxunliankechengView;

@Service("discussxunliankechengService")
public class DiscussxunliankechengServiceImpl extends ServiceImpl<DiscussxunliankechengDao, DiscussxunliankechengEntity> implements DiscussxunliankechengService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussxunliankechengEntity> page = this.selectPage(
                new Query<DiscussxunliankechengEntity>(params).getPage(),
                new EntityWrapper<DiscussxunliankechengEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussxunliankechengEntity> wrapper) {
		  Page<DiscussxunliankechengView> page =new Query<DiscussxunliankechengView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussxunliankechengVO> selectListVO(Wrapper<DiscussxunliankechengEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussxunliankechengVO selectVO(Wrapper<DiscussxunliankechengEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussxunliankechengView> selectListView(Wrapper<DiscussxunliankechengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussxunliankechengView selectView(Wrapper<DiscussxunliankechengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
