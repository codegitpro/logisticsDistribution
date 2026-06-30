import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import syslogList from '@/views/pages/syslog/list'
import syslogDetail from '@/views/pages/syslog/formModel'
import syslogAdd from '@/views/pages/syslog/formAdd'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import sijiList from '@/views/pages/siji/list'
import sijiDetail from '@/views/pages/siji/formModel'
import sijiAdd from '@/views/pages/siji/formAdd'
import peisonghuowuList from '@/views/pages/peisonghuowu/list'
import peisonghuowuDetail from '@/views/pages/peisonghuowu/formModel'
import peisonghuowuAdd from '@/views/pages/peisonghuowu/formAdd'
import peisongdingdanList from '@/views/pages/peisongdingdan/list'
import peisongdingdanDetail from '@/views/pages/peisongdingdan/formModel'
import peisongdingdanAdd from '@/views/pages/peisongdingdan/formAdd'
import peisongxinxiList from '@/views/pages/peisongxinxi/list'
import peisongxinxiDetail from '@/views/pages/peisongxinxi/formModel'
import peisongxinxiAdd from '@/views/pages/peisongxinxi/formAdd'
import fuwupingjiaList from '@/views/pages/fuwupingjia/list'
import fuwupingjiaDetail from '@/views/pages/fuwupingjia/formModel'
import fuwupingjiaAdd from '@/views/pages/fuwupingjia/formAdd'
import newsList from '@/views/pages/news/list'
import messagesList from '@/views/pages/messages/list'
import wuliugongzuoyuanList from '@/views/pages/wuliugongzuoyuan/list'
import wuliugongzuoyuanDetail from '@/views/pages/wuliugongzuoyuan/formModel'
import wuliugongzuoyuanAdd from '@/views/pages/wuliugongzuoyuan/formAdd'
import cangkuxinxiList from '@/views/pages/cangkuxinxi/list'
import cangkuxinxiDetail from '@/views/pages/cangkuxinxi/formModel'
import cangkuxinxiAdd from '@/views/pages/cangkuxinxi/formAdd'
import chukuxinxiList from '@/views/pages/chukuxinxi/list'
import chukuxinxiDetail from '@/views/pages/chukuxinxi/formModel'
import chukuxinxiAdd from '@/views/pages/chukuxinxi/formAdd'
import rukuxinxiList from '@/views/pages/rukuxinxi/list'
import rukuxinxiDetail from '@/views/pages/rukuxinxi/formModel'
import rukuxinxiAdd from '@/views/pages/rukuxinxi/formAdd'
import pandianxinxiList from '@/views/pages/pandianxinxi/list'
import pandianxinxiDetail from '@/views/pages/pandianxinxi/formModel'
import pandianxinxiAdd from '@/views/pages/pandianxinxi/formAdd'
import systemintroList from '@/views/pages/systemintro/list'
import systemintroDetail from '@/views/pages/systemintro/formModel'
import systemintroAdd from '@/views/pages/systemintro/formAdd'
import friendshipLinkList from '@/views/pages/friendshipLink/list'
import friendshipLinkDetail from '@/views/pages/friendshipLink/formModel'
import friendshipLinkAdd from '@/views/pages/friendshipLink/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'syslogList',
			component: syslogList
		}, {
			path: 'syslogDetail',
			component: syslogDetail
		}, {
			path: 'syslogAdd',
			component: syslogAdd
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'sijiList',
			component: sijiList
		}, {
			path: 'sijiDetail',
			component: sijiDetail
		}, {
			path: 'sijiAdd',
			component: sijiAdd
		}
		, {
			path: 'peisonghuowuList',
			component: peisonghuowuList
		}, {
			path: 'peisonghuowuDetail',
			component: peisonghuowuDetail
		}, {
			path: 'peisonghuowuAdd',
			component: peisonghuowuAdd
		}
		, {
			path: 'peisongdingdanList',
			component: peisongdingdanList
		}, {
			path: 'peisongdingdanDetail',
			component: peisongdingdanDetail
		}, {
			path: 'peisongdingdanAdd',
			component: peisongdingdanAdd
		}
		, {
			path: 'peisongxinxiList',
			component: peisongxinxiList
		}, {
			path: 'peisongxinxiDetail',
			component: peisongxinxiDetail
		}, {
			path: 'peisongxinxiAdd',
			component: peisongxinxiAdd
		}
		, {
			path: 'fuwupingjiaList',
			component: fuwupingjiaList
		}, {
			path: 'fuwupingjiaDetail',
			component: fuwupingjiaDetail
		}, {
			path: 'fuwupingjiaAdd',
			component: fuwupingjiaAdd
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'messagesList',
			component: messagesList
		}
		, {
			path: 'wuliugongzuoyuanList',
			component: wuliugongzuoyuanList
		}, {
			path: 'wuliugongzuoyuanDetail',
			component: wuliugongzuoyuanDetail
		}, {
			path: 'wuliugongzuoyuanAdd',
			component: wuliugongzuoyuanAdd
		}
		, {
			path: 'cangkuxinxiList',
			component: cangkuxinxiList
		}, {
			path: 'cangkuxinxiDetail',
			component: cangkuxinxiDetail
		}, {
			path: 'cangkuxinxiAdd',
			component: cangkuxinxiAdd
		}
		, {
			path: 'chukuxinxiList',
			component: chukuxinxiList
		}, {
			path: 'chukuxinxiDetail',
			component: chukuxinxiDetail
		}, {
			path: 'chukuxinxiAdd',
			component: chukuxinxiAdd
		}
		, {
			path: 'rukuxinxiList',
			component: rukuxinxiList
		}, {
			path: 'rukuxinxiDetail',
			component: rukuxinxiDetail
		}, {
			path: 'rukuxinxiAdd',
			component: rukuxinxiAdd
		}
		, {
			path: 'pandianxinxiList',
			component: pandianxinxiList
		}, {
			path: 'pandianxinxiDetail',
			component: pandianxinxiDetail
		}, {
			path: 'pandianxinxiAdd',
			component: pandianxinxiAdd
		}
		, {
			path: 'systemintroList',
			component: systemintroList
		}, {
			path: 'systemintroDetail',
			component: systemintroDetail
		}, {
			path: 'systemintroAdd',
			component: systemintroAdd
		}
		, {
			path: 'friendshipLinkList',
			component: friendshipLinkList
		}, {
			path: 'friendshipLinkDetail',
			component: friendshipLinkDetail
		}, {
			path: 'friendshipLinkAdd',
			component: friendshipLinkAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
