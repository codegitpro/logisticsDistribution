<template>
	<div>
		<div class="home_box">
			<!-- 系统简介 -->
			<div class="systemInfo_view">
				<div class="systemInfo_title"><span>{{systemInfoDetail.title}}</span></div>
				<div class="systemInfo_subtitle"><span>{{systemInfoDetail.subtitle}}</span></div>
				<div class="systemInfo_content"><div v-html="systemInfoDetail.content"></div></div>
				<div class="systemInfo_img_box">
					<img class="systemInfo_img1" :src="systemInfoDetail.picture1?$config.url + systemInfoDetail.picture1:''" alt="">
					<img class="systemInfo_img2" :src="systemInfoDetail.picture2?$config.url + systemInfoDetail.picture2:''" alt="">
					<img class="systemInfo_img3" :src="systemInfoDetail.picture3?$config.url + systemInfoDetail.picture3:''" alt="">
				</div>
				<div class="systemInfo_default1"></div>
				<div class="systemInfo_default2"></div>
				<div class="systemInfo_default3"></div>
				<div class="systemInfo_default4"></div>
			</div>
			<!-- 新闻资讯 -->
			<div class="newsList_view">
				<div class="ntitle"> <div class="n1">新闻资讯</div> </div>
				
				    <div class="nlist">
				         <ul> 
				        <li v-for="(item,index) in newsList" :key="index" @click="newsDetailClick(item)">
				          
				          <div class="imgbox">
				                <img :src="item.imgUrl" >
				            </div>
				          
				          <div class="infobox">
				            <div class="nam">{{item.title}}</div>
				            <div class="info">{{item.introduction}}</div>
				          </div>
				          
				          <div class="tim"><div class="t2">{{moment(item.addtime).format('YYYY-MM-DD')}}</div></div>
				          
				        </li>
				         </ul> 
				    </div>
				
				<div class="nmore" @click="moreClick('news')" style="cursor: pointer">更多 +</div>
			</div>

			<!--友情链接-->
			<div class="friendLink" v-if="friendLinkList && friendLinkList.length">
				<div class="title-wrapper">
					<div>友情链接</div>
				</div>
				<div class="list">
					<div class="item" v-for="(item,index) in friendLinkList" :key="index" @click="friendlinkClick(item.linkUrl)">
						<img class="img" :src="item.linkImage?($config.url + item.linkImage.split(',')[0]): ''">
						<div class="name">{{item.linkName}}</div>
					</div>
				</div>
			</div>
		</div>
		<formModel ref="newsFormModelRef"></formModel>
	</div>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import moment from 'moment'
	import {
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	//系统简介
	const systemInfoDetail = ref({})
	const getSystemInfo = () => {
		context?.$http({
			url: 'systemintro/detail/1',
			method: 'get',
		}).then(res=>{
			systemInfoDetail.value = res.data.data
		})
	}
	//新闻资讯弹窗
	import formModel from './news/formModel'
	const newsFormModelRef = ref(null)
	//新闻资讯
	const newsList = ref([])
	const getNewsList = () => {
		context?.$http({
			url: 'news/list',
			method: 'get',
			params:{
				page:1,
				limit: 6
			}
		}).then(res=>{
			newsList.value = res.data.data.list
			newsList.value.forEach(item=>{
				if(!isHttp(item.picture)){
					item.imgUrl=context.$config.url+item.picture.split(',')[0]
				}
			})
		})
	}
	const newsDetailClick = (item) => {
		if (item && item.id){
			newsFormModelRef.value.init(item.id)
		}
	}
	// 友情链
	const friendLinkList = ref([])
	const getFriendLinkList = ()=>{
		context.$http.get('friendshiplink/list', {
            params:{
                page: 1,
                limit: 5,
                sort:'id',
                order:'desc'
            }
        }).then(res => {
			if(res.data.code == 0) {
				friendLinkList.value = res.data.data.list
			}
		})
	}
	const friendlinkClick = (url)=>{
		if(url){
			window.open(url)
		}
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		getSystemInfo()
		//新闻资讯
		getNewsList()
		getFriendLinkList()
	}
	init()
</script>

<style lang="scss">
	.home_box {
	}

	.systemInfo_view {
		.systemInfo_title {
		}

		.systemInfo_subtitle {
		}
		.systemInfo_content {
		}
		.systemInfo_img_box {
			.systemInfo_img1 {
			}

			.systemInfo_img2 {
			}

			.systemInfo_img3 {
			display: none;
			}
		}
		// 自定义盒子一
		.systemInfo_default1 {
			margin: 0 auto;
			background: #d5a1b1;
			display: none;
			width: 100px;
			height: 100px;
		}
		// 自定义盒子二
		.systemInfo_default2 {
			margin: 0 auto;
			background: #d5a1b1;
			display: none;
			width: 100px;
			height: 100px;
		}
		// 自定义盒子三
		.systemInfo_default3 {
			margin: 0 auto;
			background: #d5a1b1;
			display: none;
			width: 100px;
			height: 100px;
		}
		// 自定义盒子四
		.systemInfo_default4 {
			margin: 0 auto;
			background: #d5a1b1;
			display: none;
			width: 100px;
			height: 100px;
		}
	}
	// 推荐
	.recomList_view {
		.recomList_title {
		}
		// list
		.recommend_list_one {
			.recommend_item {
			}
			.recommend_img_box {
				.recommend_img {
				}
			}
			.recommend_content {
				.recommend_title {
				}
				.recommend_price {
				}
				.recommend_bottom {
					.recommend_like {
						.like_icon {
						}
						.num {
						}
					}
					.recommend_collect {
						.el-icon {
						}
						.num {
						}
					}
					.recommend_clickNum {
						color: #999;
						display: flex;
						font-size: 16px;
						align-items: center;
						.el-icon {
							margin: 0 4px 0 0;
							color: inherit;
						}
						.num {
							color: inherit;
						}
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1.05) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.recommend_more_view {
			.recommend_more_text {
			}
		}
	}
	// 推荐
	// 新闻资讯
	.newsList_view {

		.newsList_title {
		}
		// list
		.news_list_one {
			display: flex;
			flex-wrap: wrap;
			.news_item {
				box-shadow: 0 4px 6px rgba(0,0,0,.3);
				margin: 0 10px 10px;
				background: #fff;
				display: flex;
				width: calc(33% - 20px);
				align-items: center;
				.news_img_box {
					width: 40%;
					font-size: 0;
					.news_img {
						object-fit: cover;
						width: 100%;
						height: 200px;
					}
				}
				.news_content {
					margin: 0 0 0 20px;
					width: calc(60% - 20px);
					.news_title {
						font-weight: bold;
						font-size: 20px;
					}
					.news_text {
						font-size: 14px;
						line-height: 1.5;
					}
					.news_time {
						color: #999;
						width: 100%;
						text-align: right;
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.news_more_view {
			.news_more_text {
			}
			.el-icon {
			}
		}
	}
	// 新闻资讯
	// 首页展示
	.homeList_view {

		.homeList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.homeList_more_view {
			cursor: pointer;
			.homeList_more_text {
			}
		}
	}
	// 首页展示
</style>
<style>
.home_box{
    width: 100%;
    margin: 0px auto;
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
    background: #fff;
}
/* 总盒子 */
.systemInfo_view {
    width: 100%;
    margin:0;
    padding: 20px calc((100% - 1200px)/2) 20px;
    background: #fff;
    overflow: hidden;
    position:relative;
    order: 10;
    display: block;
}
.systemInfo_view .systemInfo_title{
    display: block;
    font-size: 24px;
    font-weight: 500;
    background:none;
    color: #333;
    width: calc(62% - 500px);
    text-align: center;
    margin:20px 0 0;
    position:absolute;
    left:calc((100% - 1180px)/2);
    top:0;
}
.systemInfo_view .systemInfo_subtitle{
    display:none;
    font-size: 28px;
    line-height:30px;
    color:#ff6637;
}
/* 内容 */
.systemInfo_view .systemInfo_content{
    width: calc(100% - 500px);
    padding: 0px;
    border: 0px solid rgb(238, 238, 238);
    font-size: 14px;
    color: rgb(102, 102, 102);
    line-height: 24px;
    height: 288px;
    overflow:hidden;
    text-indent: 2em;
    float:left;
    margin:40px 0 0;
    background:none;
}
.systemInfo_view .systemInfo_img_box{
    display: inline-block;
    width: 450px; 
    height: 320px;
    float:right;
    margin: 0px 0 0;
}
.systemInfo_view .systemInfo_img_box .systemInfo_img1{
    width: 100%; 
    height: 100%;
    object-fit:cover;
}
.systemInfo_view .systemInfo_img_box .systemInfo_img2{
    display: none;
}
.systemInfo_view .systemInfo_img_box .systemInfo_img3{
    display: none;
}
/* 自定义盒子 */
.systemInfo_view .systemInfo_default1{
    width: 100px;
    height: 100px;
    background: rgb(213, 161, 177);
    margin: 0px auto;
    display: none;
}
/* 更多 */
.systemInfo_view .more{
    position: absolute;
    right: calc((100% - 1180px) / 2);
    bottom: 80px;
}

/* 总盒子 */
.newsList_view {
    width: 100%;
    margin:0;
    padding: 0px 0;
    background: #fff;
    overflow: hidden;
    position:relative;
    order: 2;
    display:block;
}
/* 自定义 start*/
.newsList_view .ntitle{
    width: 1200px;
    margin: 0px auto 20px;
    border-left:4px solid #d00;
    padding-left:10px;
}
.newsList_view .ntitle .n1{
    display:block;
    text-align: left;
    font-size: 22px;
    color: #333;
}
.newsList_view .ntitle .n2{
    display:block;
    font-size: 18px;
    line-height:30px;
    color:#ccc;
    margin-left:5px;
}
.newsList_view .nlist{
    width: 1200px;
    margin:30px auto 0;
}
.newsList_view .nlist ul{
    margin:0;
    padding:0;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    align-content: flex-start;
}
.newsList_view .nlist ul li{
    width: calc(32% - 0px);
    text-align: left;
    background: none;
    border: 0px dashed #aaa;
    cursor:pointer;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    justify-content: space-between;
    margin:0 2% 30px 0;
}
.newsList_view .nlist ul li:nth-child(3n){
    margin-right:0px; 
}
.newsList_view .nlist ul li .imgbox{
    width: 100%;
    height: 220px;
    margin-bottom:5px; 
}
.newsList_view .nlist ul li .imgbox img{
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.newsList_view .nlist ul li .tim {
    display: flex;
    flex-wrap: wrap;
    width: 100%;
}
.newsList_view .nlist ul li .tim .t1 {
    width: 100%;
    text-align: left;
    font-size: 48px;
    line-height: 1;
    border-bottom:1px solid #ddd;
    color: #ddd;
}
.newsList_view .nlist ul li .tim .t2 {
    width: 100%;
    text-align: left;
    line-height: 30px;
    color: #999;
}
.newsList_view .nlist ul li .infobox {
    width: calc(100% - 0px);
    padding:0;
}
.newsList_view .nlist ul li .infobox .nam {
    color: #333;
    font-size: 15px;
    font-weight: 600;
    line-height: 24px;
    width:100%; 
    white-space:nowrap;
    overflow:hidden;
    text-overflow:ellipsis;
}
.newsList_view .nlist ul li .infobox .info {
    color: #888;
    font-size: 15px;
    line-height: 24px;
    height:48px;
    overflow:hidden;
    margin-top: 5px;
}

/* 更多 */
.newsList_view .nmore{
    width: auto;
    margin: 0px;
    cursor: pointer;
    font-size: 16px;
    color:#333;
    text-align: center;
    background: none;
    display: inline-block;
    padding: 0px;
    position: absolute;
    top: 6px;
    right: calc((100% - 1220px) / 2);
}
/* 自定义 end*/

.friendLink {
    width: 100%;
    margin:20px 10px;
    padding: 0px calc((100% - 1200px)/2);
    background: #fff;
    overflow: hidden;
    position:relative;
    order: 12;
}
.friendLink .title-wrapper {
    width: 101%;
    text-align: left;
    font-size: 22px;
    color: #333;
    margin: 0px 0px 20px;
    border-left:4px solid #d00;
    padding-left:10px;
}
.friendLink .list {
    display: block;
    column-gap: 20px;
    text-align: left;
    margin:10px 0 0;
}
.friendLink .list .item{
    width: calc(20% - 10px);
    display: inline-block;
    cursor:pointer;
    margin:0 10px 10px 0;
}
.friendLink .list .item img {
    width: 100%;
    height:80px;
    object-fit:contain;
    border:1px solid #eee;
    display: block;
}
.friendLink .list .item .name{
    font-size: 14px;
    line-height: 30px;
    width: 100%;
    text-align: center;
}

</style>