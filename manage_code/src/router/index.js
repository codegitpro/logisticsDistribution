	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import siji from '@/views/siji/list'
	import news from '@/views/news/list'
	import peisonghuowu from '@/views/peisonghuowu/list'
	import wuliugongzuoyuan from '@/views/wuliugongzuoyuan/list'
	import peisongxinxi from '@/views/peisongxinxi/list'
	import syslog from '@/views/syslog/list'
	import peisongdingdan from '@/views/peisongdingdan/list'
	import fuwupingjia from '@/views/fuwupingjia/list'
	import rukuxinxi from '@/views/rukuxinxi/list'
	import systemintro from '@/views/systemintro/list'
	import yonghu from '@/views/yonghu/list'
	import chat from '@/views/chat/list'
	import friendshipLink from '@/views/friendshipLink/list'
	import messages from '@/views/messages/list'
	import pandianxinxi from '@/views/pandianxinxi/list'
	import config from '@/views/config/list'
	import cangkuxinxi from '@/views/cangkuxinxi/list'
	import chukuxinxi from '@/views/chukuxinxi/list'
	import usersCenter from '@/views/users/center'
	import sijiRegister from '@/views/siji/register'
	import sijiCenter from '@/views/siji/center'
	import wuliugongzuoyuanCenter from '@/views/wuliugongzuoyuan/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/sijiCenter',
			name: '司机个人中心',
			component: sijiCenter
		}
		,{
			path: '/wuliugongzuoyuanCenter',
			name: '物流工作员个人中心',
			component: wuliugongzuoyuanCenter
		}
		,{
			path: '/siji',
			name: '司机',
			component: siji
		}
		,{
			path: '/news',
			name: '新闻资讯',
			component: news
		}
		,{
			path: '/peisonghuowu',
			name: '配送货物',
			component: peisonghuowu
		}
		,{
			path: '/wuliugongzuoyuan',
			name: '物流工作员',
			component: wuliugongzuoyuan
		}
		,{
			path: '/peisongxinxi',
			name: '配送信息',
			component: peisongxinxi
		}
		,{
			path: '/syslog',
			name: '操作日志',
			component: syslog
		}
		,{
			path: '/peisongdingdan',
			name: '配送订单',
			component: peisongdingdan
		}
		,{
			path: '/fuwupingjia',
			name: '服务评价',
			component: fuwupingjia
		}
		,{
			path: '/rukuxinxi',
			name: '入库信息',
			component: rukuxinxi
		}
		,{
			path: '/systemintro',
			name: '网站介绍',
			component: systemintro
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/chat',
			name: '客服聊天',
			component: chat
		}
		,{
			path: '/friendshipLink',
			name: '友情链接',
			component: friendshipLink
		}
		,{
			path: '/messages',
			name: '留言板',
			component: messages
		}
		,{
			path: '/pandianxinxi',
			name: '盘点信息',
			component: pandianxinxi
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/cangkuxinxi',
			name: '仓库信息',
			component: cangkuxinxi
		}
		,{
			path: '/chukuxinxi',
			name: '出库信息',
			component: chukuxinxi
		}
		]
	},
	{
		path: '/sijiRegister',
		name: '司机注册',
		component: sijiRegister
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
