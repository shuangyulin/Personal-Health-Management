import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import discussjiankangzhishi from '@/views/modules/discussjiankangzhishi/list'
	import news from '@/views/modules/news/list'
	import jiankangshuju from '@/views/modules/jiankangshuju/list'
	import jiankangdaoshi from '@/views/modules/jiankangdaoshi/list'
	import xunliankecheng from '@/views/modules/xunliankecheng/list'
	import storeup from '@/views/modules/storeup/list'
	import kechengleixing from '@/views/modules/kechengleixing/list'
	import forum from '@/views/modules/forum/list'
	import jiankangzhishi from '@/views/modules/jiankangzhishi/list'
	import forumtype from '@/views/modules/forumtype/list'
	import zhishifenlei from '@/views/modules/zhishifenlei/list'
	import yonghu from '@/views/modules/yonghu/list'
	import chat from '@/views/modules/chat/list'
	import forumreport from '@/views/modules/forumreport/list'
	import discussxunliankecheng from '@/views/modules/discussxunliankecheng/list'
	import config from '@/views/modules/config/list'
	import jiankangpinggu from '@/views/modules/jiankangpinggu/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/discussjiankangzhishi',
		name: '健康知识评论',
		component: discussjiankangzhishi
	}
	,{
		path: '/news',
		name: '健康资讯',
		component: news
	}
	,{
		path: '/jiankangshuju',
		name: '健康数据',
		component: jiankangshuju
	}
	,{
		path: '/jiankangdaoshi',
		name: '健康导师',
		component: jiankangdaoshi
	}
	,{
		path: '/xunliankecheng',
		name: '训练课程',
		component: xunliankecheng
	}
	,{
		path: '/storeup',
		name: '我的收藏',
		component: storeup
	}
	,{
		path: '/kechengleixing',
		name: '课程类型',
		component: kechengleixing
	}
	,{
		path: '/forum',
		name: '社区互动',
		component: forum
	}
	,{
		path: '/jiankangzhishi',
		name: '健康知识',
		component: jiankangzhishi
	}
	,{
		path: '/forumtype',
		name: '论坛分类',
		component: forumtype
	}
	,{
		path: '/zhishifenlei',
		name: '知识分类',
		component: zhishifenlei
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/chat',
		name: 'AI咨询',
		component: chat
	}
	,{
		path: '/forumreport',
		name: '举报记录',
		component: forumreport
	}
	,{
		path: '/discussxunliankecheng',
		name: '训练课程评论',
		component: discussxunliankecheng
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/jiankangpinggu',
		name: '健康评估',
		component: jiankangpinggu
	}
	,{
		path: '/newstype',
		name: '健康资讯分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
