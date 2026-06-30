<template>
	<div class="home_view">
		<div class="projectTitle">欢迎使用 {{projectName}}</div>
		<div class="count_list">
			<el-collapse-transition v-if="btnAuth('peisongdingdan','首页总数')">
				<el-card v-show="countTypeList.closepeisongdingdanCountType" class="card_view count-item">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								配送订单
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenpeisongdingdanCountType')" class="showIcons"
									:class="countTypeList.hiddenpeisongdingdanCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closepeisongdingdanCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenpeisongdingdanCountType">
							<div class="count_title">配送订单总数</div>
							<div class="count_num">{{peisongdingdanCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('fuwupingjia','首页总数')">
				<el-card v-show="countTypeList.closefuwupingjiaCountType" class="card_view count-item">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								服务评价
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenfuwupingjiaCountType')" class="showIcons"
									:class="countTypeList.hiddenfuwupingjiaCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closefuwupingjiaCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenfuwupingjiaCountType">
							<div class="count_title">服务评价总数</div>
							<div class="count_num">{{fuwupingjiaCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>
		<div class="card_list">
			<el-collapse-transition v-if="btnAuth('peisongdingdan','首页统计')">
				<el-card v-show="cardTypeList.closepeisongdingdanChartType1" class="card_view chart-item">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								配送订单
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenpeisongdingdanChartType1')" class="showIcons"
										 :class="cardTypeList.hiddenpeisongdingdanChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closepeisongdingdanChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenpeisongdingdanChartType1">
							<div id="peisongdingdanpeisongjiageEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('peisongxinxi','首页统计')">
				<el-card v-show="cardTypeList.closepeisongxinxiChartType1" class="card_view chart-item">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								配送信息
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenpeisongxinxiChartType1')" class="showIcons"
										 :class="cardTypeList.hiddenpeisongxinxiChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closepeisongxinxiChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenpeisongxinxiChartType1">
							<div id="peisongxinxipeisongzhuangtaiEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('fuwupingjia','首页统计')">
				<el-card v-show="cardTypeList.closefuwupingjiaChartType1" class="card_view chart-item">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								服务评价
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenfuwupingjiaChartType1')" class="showIcons"
										 :class="cardTypeList.hiddenfuwupingjiaChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closefuwupingjiaChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenfuwupingjiaChartType1">
							<div id="fuwupingjiapingjiafenshuEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('chukuxinxi','首页统计')">
				<el-card v-show="cardTypeList.closechukuxinxiChartType1" class="card_view chart-item">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								出库信息
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenchukuxinxiChartType1')" class="showIcons"
										 :class="cardTypeList.hiddenchukuxinxiChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closechukuxinxiChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenchukuxinxiChartType1">
							<div id="chukuxinxihuowushuliangEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('rukuxinxi','首页统计')">
				<el-card v-show="cardTypeList.closerukuxinxiChartType1" class="card_view chart-item">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								入库信息
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenrukuxinxiChartType1')" class="showIcons"
										 :class="cardTypeList.hiddenrukuxinxiChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closerukuxinxiChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenrukuxinxiChartType1">
							<div id="rukuxinxihuowushuliangEchart1" class="Echart" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>
	</div>
</template>

<script setup>
	import {
		inject,
		nextTick,
		ref,
		getCurrentInstance
	} from 'vue';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const projectName = context.$project.projectName
	const countTypeList = ref({
	})
	const getCountList=()=>{
		countTypeList.value.closepeisongdingdanCountType = true
		countTypeList.value.hiddenpeisongdingdanCountType = true
		if(btnAuth('peisongdingdan','首页总数')){
			getpeisongdingdanCount()
		}
		countTypeList.value.closefuwupingjiaCountType = true
		countTypeList.value.hiddenfuwupingjiaCountType = true
		if(btnAuth('fuwupingjia','首页总数')){
			getfuwupingjiaCount()
		}
	}
	const peisongdingdanCount = ref(0)
	const getpeisongdingdanCount = () => {
		context?.$http({
			url:'peisongdingdan/count',
			method: 'get'
		}).then(res=>{
			peisongdingdanCount.value = res.data.data
		})
	}
	const fuwupingjiaCount = ref(0)
	const getfuwupingjiaCount = () => {
		context?.$http({
			url:'fuwupingjia/count',
			method: 'get'
		}).then(res=>{
			fuwupingjiaCount.value = res.data.data
		})
	}
	const countTypeClick = (e) => {
		countTypeList.value[e] = !countTypeList.value[e]
	}
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	let echarts = inject("echarts")
	const cardTypeClick = (e) =>{
		cardTypeList.value[e] = !cardTypeList.value[e]
		setTimeout(()=>{
			getCardList()
		},1000)
	}
	const cardTypeList = ref({
		closepeisongdingdanChartType1: true,
		hiddenpeisongdingdanChartType1: true,
		closepeisongxinxiChartType1: true,
		hiddenpeisongxinxiChartType1: true,
		closefuwupingjiaChartType1: true,
		hiddenfuwupingjiaChartType1: true,
		closechukuxinxiChartType1: true,
		hiddenchukuxinxiChartType1: true,
		closerukuxinxiChartType1: true,
		hiddenrukuxinxiChartType1: true,
	})
	const getCardList = () => {
		if(btnAuth('peisongdingdan','首页统计')){
			getpeisongdingdanChart1()
		}
		if(btnAuth('peisongxinxi','首页统计')){
			getpeisongxinxiChart1()
		}
		if(btnAuth('fuwupingjia','首页统计')){
			getfuwupingjiaChart1()
		}
		if(btnAuth('chukuxinxi','首页统计')){
			getchukuxinxiChart1()
		}
		if(btnAuth('rukuxinxi','首页统计')){
			getrukuxinxiChart1()
		}
	}
	import '@/assets/js/echarts-theme'
	const getpeisongdingdanChart1 = () => {
		nextTick(()=>{
			var peisongjiageEchart1 = echarts.init(document.getElementById("peisongdingdanpeisongjiageEchart1"),'theme');
			context?.$http({
				url: `peisongdingdan/value/xiadanriqi/peisongjiage/日`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].xiadanriqi);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].xiadanriqi
				    })
				}
				var option = {};
				option = {
    title: {
        text: '订单金额统计',
        left: 'center'
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis,
        type: 'category',
    },
    yAxis: {
        type: 'value'
    },
    series:{
        data: yAxis,
        type: 'bar'
    }
}

				peisongjiageEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				peisongjiageEchart1.setOption(option);
				//根据窗口的大小变动图表
				peisongjiageEchart1.resize();
			})
		})
	}
	const getpeisongxinxiChart1 = () => {
		nextTick(()=>{
			var peisongzhuangtaiEchart1 = echarts.init(document.getElementById("peisongxinxipeisongzhuangtaiEchart1"),'theme');
			context?.$http({
				url: "peisongxinxi/group/peisongzhuangtai",
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].peisongzhuangtai);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].peisongzhuangtai
				    })
				}
				var option = {};
				option = {
    title:{
        text: '配送状态统计',
        left: 'center'
    },
    legend: {
        orient: 'vertical',
        left: 'left'
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c} ({d}%)'
    },
    series: [
        {
            type: 'pie',
            radius: '55%',
            center: ['50%', '60%'],
            data: dataList,
            emphasis: {
                itemStyle: {
                  shadowBlur: 10,
                  shadowOffsetX: 0,
                  shadowColor: 'rgba(0, 0, 0, 0.5)'
                }
            }
        }
    ]
}
				peisongzhuangtaiEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				peisongzhuangtaiEchart1.setOption(option);
				//根据窗口的大小变动图表
				peisongzhuangtaiEchart1.resize();
			})
		})
	}
	const getfuwupingjiaChart1 = () => {
		nextTick(()=>{
			var pingjiafenshuEchart1 = echarts.init(document.getElementById("fuwupingjiapingjiafenshuEchart1"),'theme');
			context?.$http({
				url: `fuwupingjia/value/huowuleixing/pingjiafenshu`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].huowuleixing);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].huowuleixing
				    })
				}
				var option = {};
				option = {
    title: {
        text: '评价分数统计',
        left: 'center'
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis,
        type: 'category',
    },
    yAxis: {
        type: 'value'
    },
    series:{
        data: yAxis,
        type: 'bar'
    }
}

				pingjiafenshuEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				pingjiafenshuEchart1.setOption(option);
				//根据窗口的大小变动图表
				pingjiafenshuEchart1.resize();
			})
		})
	}
	const getchukuxinxiChart1 = () => {
		nextTick(()=>{
			var huowushuliangEchart1 = echarts.init(document.getElementById("chukuxinxihuowushuliangEchart1"),'theme');
			context?.$http({
				url: `chukuxinxi/value/chukuriqi/huowushuliang/月`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].chukuriqi);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].chukuriqi
				    })
				}
				var option = {};
				option = {
    title: {
        text: '货物出库数量统计',
        left: 'center'
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis,
        type: 'category',
    },
    yAxis: {
        type: 'value'
    },
    series:{
        data: yAxis,
        type: 'bar'
    }
}

				huowushuliangEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				huowushuliangEchart1.setOption(option);
				//根据窗口的大小变动图表
				huowushuliangEchart1.resize();
			})
		})
	}
	const getrukuxinxiChart1 = () => {
		nextTick(()=>{
			var huowushuliangEchart1 = echarts.init(document.getElementById("rukuxinxihuowushuliangEchart1"),'theme');
			context?.$http({
				url: `rukuxinxi/value/rukuriqi/huowushuliang/月`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].rukuriqi);
				    yAxis.push(parseFloat((res[i].total)));
					dataList.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].rukuriqi
				    })
				}
				var option = {};
				option = {
    title: {
        text: '货物入库数量统计',
        left: 'center'
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis,
        type: 'category',
    },
    yAxis: {
        type: 'value'
    },
    series:{
        data: yAxis,
        type: 'line'
    }
}
				huowushuliangEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				huowushuliangEchart1.setOption(option);
				//根据窗口的大小变动图表
				huowushuliangEchart1.resize();
			})
		})
	}

	const init=()=>{
		getCountList()
		getCardList()
	}
	init()
</script>
<style lang="scss" scoped>
	// 首页盒子
	.home_view {
        background-image: url("http://localhost:8080/logisticsDistribution/file/2ba09c686491481982bda72452d5ca8f.webp");
	}
	.home_view .projectTitle{
	}

	.showIcons {
		transition: transform 0.3s;
		margin-right: 10px;
	}

	.showIcons1 {
		transform: rotate(-180deg);
	}
	
	// 总数盒子
	.count_list{
		// 总数card
		.card_view {
			// card头部
			.el-card__header {
				// 头部盒子
				.index_card_head {
					// 标题
					.card_head_title {
					}
					// 按钮盒子
					.card_head_right {
						// 按钮
						.el-icon {
						}
					}
				}
			}
			// body
			.el-card__body {
				// body盒子
				.count_item{
					// 总数标题
					.count_title{
					}
					// 总数数字
					.count_num{
					}
				}
			}
		}
	}

	// 统计图盒子
	.card_list {
		// 统计图card
		.card_view {
			// 头部
			.el-card__header {
				// 头部盒子
				.index_card_head {
					// 标题
					.card_head_title {
					}
					// 按钮盒子
					.card_head_right {
						// 按钮
						.el-icon{
						}
					}
				}
			}
			// body
			.el-card__body {
				// body盒子
				.card_item{
				}
			}
		}
	}
</style>
<style>
/*总盒子*/
.home_view{
    padding: 20px 30px 20px 40px;
    margin: 0px;
    height: auto;
    min-height: 100vh;
    background: url() no-repeat center top / cover !important;
    width: 100%;
    border-radius: 0px;
    display:flex;
    flex-wrap:wrap;
    align-items:flex-start;
}
.home_view .projectTitle{
    width: 100%;
    font-size: 33px;
    font-weight: bold;
    padding: 60px 0px 40px;
    height: auto;
    display: flex;
    align-items: center;
    justify-content: center;
    margin: 0px 0px 20px;
    color: rgb(55, 55, 55);
}

/*总数*/
/*总盒子*/
.home_view .count_list {
    display:flex;
    flex-wrap:wrap;
    justify-content:center;
    padding:0px 0px 20px;
    width:100%;
    align-items:flex-start;
}
/*卡片盒子*/
.home_view .count_list .card_view {
    width:23%;
    height:auto;
    margin:0px 1% 20px;
    box-sizing:border-box;
    border:0px;
    border-radius:0px;
    flex: 1;
    padding:0 1%;
    box-shadow: none;
}

.home_view .count_list .card_view:nth-child(1) {
}
.home_view .count_list .card_view:nth-child(2) {
}
.home_view .count_list .card_view:nth-child(3) {
}
.home_view .count_list .card_view:nth-child(4) {
}
.home_view .count_list .card_view:nth-child(2n+5) {
}
.home_view .count_list .card_view:nth-child(2n+6) {
}
.home_view .count_list .card_view:nth-child(1):hover {
}
.home_view .count_list .card_view:nth-child(2):hover {
}
.home_view .count_list .card_view:nth-child(3):hover {
}
.home_view .count_list .card_view:nth-child(4):hover {
}
.home_view .count_list .card_view:nth-child(2n+5):hover {
}
.home_view .count_list .card_view:nth-child(2n+6):hover {
}

/*head 总盒子*/
.home_view .count_list .card_view .el-card__header{
     width: 100%;
    border: 0px solid rgb(238, 238, 238);
    display: none;
}
/*item*/
.home_view .count_list .card_view .el-card__header .index_card_head{
    display: flex;
    align-items: center;
    justify-content: space-between;
    width: 100%;
    height: 10px;
}
/*标题*/
.home_view .count_list .card_view .el-card__header .index_card_head .card_head_title{
    font-size: 14px;
    color: rgb(51, 51, 51);
}
/*按钮盒子*/
.home_view .count_list .card_view .el-card__header .index_card_head .card_head_right{
    display: flex;
    align-items: center;
}
/*按钮*/
.home_view .count_list .card_view .el-card__header .index_card_head .card_head_right .showIcons{
    color: rgb(102, 102, 102);
    font-size: 20px;
    cursor: pointer;
}
/*body 总盒子*/
.home_view .count_list .card_view .el-card__body{
    padding: 0px;
    background: none;
}
/*item*/
.home_view .count_list .card_view .el-card__body .count_item{
    padding: 10px;
    text-align: left;
    display: flex;
    align-items: flex-start;
    justify-content: flex-start;
    flex-direction: column;
}
/*标题*/
.home_view .count_list .card_view .el-card__body .count_item .count_title{
    font-size: 18px;
    color: rgb(0, 0, 0);
    line-height: 2;
    display: inline-block;
    margin: 0px 10px 0px 0px;
    font-weight: 500;
    width: 100%;
    text-align:center;
}
/*数字*/
.home_view .count_list .card_view .el-card__body .count_item .count_num{
    width: 100%;
    font-size: 30px;
    color: #fac12c;
    line-height: 2;
    display: inline-block;
    font-weight: 500;
    text-align:center;
}

/*图表*/
/*总盒子*/
.home_view .card_list{
    width: 100%;
    display: flex;
    flex-wrap: wrap;
    padding: 0px 0px 20px;
    align-items: flex-start;
    order:11;
}
/*卡片 总盒子*/
.home_view .card_list .card_view{
    width: 48%;
    height: auto;
    margin: 0px 1% 30px;
    box-sizing: border-box;
    border: 0px solid #ddd;
    border-radius: 0px;
    padding: 20px 0px 0px;
    box-shadow: 0 0px 0px 0 rgba(0,0,0,.1);
}
/*head 总盒子*/
.home_view .card_list .card_view .el-card__header{
    width: 100%;
    border: 0px solid rgb(238, 238, 238);
    background: rgb(255, 255, 255);
    display: none;
}
/*item*/
.home_view .card_list .card_view .el-card__header .index_card_head{
    display: flex;
    align-items: center;
    justify-content: space-between;
    width: 100%;
    height: 10px;
}
/*标题*/
.home_view .card_list .card_view .el-card__header .index_card_head .card_head_title{
    color: rgb(33, 33, 33);
}
/*按钮盒子*/
.home_view .card_list .card_view .el-card__header .index_card_head .card_head_right{
    display: none;
}
/*按钮*/
.home_view .card_list .card_view .el-card__header .index_card_head .card_head_right .showIcons{
    color: rgb(238, 238, 238);
    font-size: 20px;
    cursor: pointer;
}

/*body 总盒子*/
.home_view .card_list .card_view .el-card__body{
    padding: 0px;
    background: rgb(255, 255, 255);
}
.home_view .card_list .card_view .el-card__body .card_item{
    padding: 10px;
    text-align: center;
}

.home-calendar{
  border: 0px solid rgb(218, 218, 218);
  box-shadow: rgba(0, 0, 0, 0.1) 0px 0px 0px;
  margin: 0px auto 30px;
  border-radius: 0px;
  color: rgb(102, 102, 102);
  background: #fff;
  width: calc(100% - 30px);
  font-size: inherit;
  height: auto;
  padding:0 0 10px;
  order:2;
}
.home-calendar .header{
  padding: 17px 40px;
  border-color: rgba(126, 96, 16, 0.1);
  flex-wrap: wrap;
  background: #fff;
  border-width: 0px 0px 1px;
  display: flex;
  width: 100%;
  border-style: solid;
  justify-content: space-between;
  height: auto;
}
.home-calendar .header .btn{
  cursor: pointer;
  border: 0px solid rgb(153, 153, 153);
  padding: 0px 0px 0px 12px;
  align-items: center;
  color: #333;
  border-radius: 4px;
  display: flex;
  width: auto;
  font-size: 16px;
  justify-content: center;
}
.home-calendar .header .title{
  padding: 0px 10px;
  font-size: 24px;
  align-items: center;
  justify-content: center;
  display: flex;
  color: #333;
}
.home-calendar table{
  width: 100%;
  padding: 0px 0px 20px;
  height: auto;
}
.home-calendar tbody,thead{
  width: 100%;
}
.home-calendar tr{
  width: 100%;
  align-items: center;
  justify-content: center;
  display: flex;
}
.home-calendar th{
  align-items: center;
  flex: 1;
  display: flex;
  line-height: 50px;
  justify-content: center;
}
.home-calendar td{
  cursor: pointer;
  padding: 6px 12px 6px;
  flex: 1;
  display: flex;
  justify-content: center;
  text-align: center;
}
.home-calendar td.today .text{
  width: 80%;
  height: 80%;
  padding:5px 0;
  background: #2f3f5680;
  color:#fff;
  border-radius:0px;
}
.home-calendar td.festival .text{
  width: 80%;
  height: 80%;
  padding:5px 0;
  background: #2f3f5610;
  border-radius:0px;
}

</style>
