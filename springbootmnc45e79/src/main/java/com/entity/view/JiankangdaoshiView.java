package com.entity.view;

import com.entity.JiankangdaoshiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 健康导师
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-02-27 17:00:29
 */
@TableName("jiankangdaoshi")
public class JiankangdaoshiView  extends JiankangdaoshiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JiankangdaoshiView(){
	}
 
 	public JiankangdaoshiView(JiankangdaoshiEntity jiankangdaoshiEntity){
 	try {
			BeanUtils.copyProperties(this, jiankangdaoshiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
