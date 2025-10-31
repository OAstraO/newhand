<script>
import "bootstrap/dist/css/bootstrap.min.css"
import "bootstrap/dist/js/bootstrap"
import * as eharts from 'echarts'
export default {
    data() {
        return {
            list: [
                {
                    "id": 88764809,
                    "name": "自行车",
                    "price": 123,
                    "creator": "张三"
                },
                {
                    "id": 88764808,
                    "name": "阿松大",
                    "price": 123,
                    "creator": "张三"
                },
                {
                    "id": 88764805,
                    "name": "阿斯顿",
                    "price": 123,
                    "creator": "张三"
                },
                {
                    "id": 88764684,
                    "name": "吃饭",
                    "price": 600,
                    "creator": "张三"
                },
                {
                    "id": 88764683,
                    "name": "帽子",
                    "price": 90,
                    "creator": "张三"
                },
                {
                    "id": 88764682,
                    "name": "裤子",
                    "price": 100,
                    "creator": "张三"
                },
                {
                    "id": 88763376,
                    "name": "牙刷",
                    "price": 18,
                    "creator": "张三"
                }
            ],
            name: '',
            price: ''
        }
    },
    methods: {
        // 更新图表
        updateMychart() {
            let option = {                
                series: [
                    {                      
                        data: this.list.map(item => ({ value: item.price, name: item.name }))
                       
                    }
                ]
            };
            this.myChart.setOption(option)
        },
        // 增加一条记账信息
        addList() {
            let newId = Math.floor(Math.random() * 100000000).toString().padStart(8, '0');
            let newCost = { id: newId, name: this.name, price: this.price, creator: '张三' }
            this.list.unshift(newCost)
            this.updateMychart()

        },
        // 删除一条记账信息
        delList(id) {
            const elementToRemove = id;
            this.list = this.list.filter(item => item.id !== elementToRemove);
            this.updateMychart()

        }
    },
    computed: {
        totalPrice() {
            let sum = 0
            this.list.forEach((value) => {
                sum += value.price
            })
            return sum.toFixed(2)
        }
    },
    mounted() {
        this.myChart = eharts.init(document.getElementById('main'))
        let option = {
            title: {
                text: '消费账单列表',
                left: 'center'
            },
            tooltip: {
                trigger: 'item'
            },
            legend: {
                orient: 'vertical',
                left: 'left'
            },
            series: [
                {
                    name: 'Access From',
                    type: 'pie',
                    radius: '50%',
                    data: this.list.map(item => ({ value: item.price, name: item.name })),
                    emphasis: {
                        itemStyle: {
                            shadowBlur: 10,
                            shadowOffsetX: 0,
                            shadowColor: 'rgba(0, 0, 0, 0.5)'
                        }
                    }
                }
            ]
        };
        this.myChart.setOption(option);
    }
}
</script>
<template>
    <div id="app">
        <div class="contain">
            <!-- 左侧列表 -->
            <div class="list-box">

                <!-- 添加资产 -->
                <form class="my-form">
                    <input type="text" class="form-control" placeholder="消费名称" v-model="name" />
                    <input type="text" class="form-control" placeholder="消费价格" v-model.number="price" />
                    <button type="button" class="btn btn-primary" @click="addList">添加账单</button>
                </form>

                <table class="table table-hover">
                    <thead>
                        <tr>
                            <th>编号</th>
                            <th>消费名称</th>
                            <th>消费价格</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="(item, index) in list" :key="index">
                            <td>{{ item.id }}</td>
                            <td>{{ item.name }}</td>
                            <td>{{ item.price }}</td>
                            <td><a href="javascript:;" @click="delList(item.id)">删除</a></td>
                        </tr>

                    </tbody>
                    <tfoot>
                        <tr>
                            <td colspan="4">消费总计：{{ totalPrice }}</td>
                        </tr>
                    </tfoot>
                </table>
            </div>

            <!-- 右侧图表 -->
            <div class="echarts-box" id="main"></div>
        </div>
    </div>
</template>
<style scoped>
.red {
    color: red !important;
}

.search {
    width: 300px;
    margin: 20px 0;
}

.my-form {
    display: flex;
    margin: 20px 0;
}

.my-form input {
    flex: 1;
    margin-right: 20px;
}

.table> :not(:first-child) {
    border-top: none;
}

.contain {
    display: flex;
    padding: 10px;
}

.list-box {
    flex: 1;
    padding: 0 30px;
}

.list-box a {
    text-decoration: none;
}

.echarts-box {
    width: 600px;
    height: 400px;
    padding: 30px;
    margin: 0 auto;
    border: 1px solid #ccc;
}

tfoot {
    font-weight: bold;
}

@media screen and (max-width: 1000px) {
    .contain {
        flex-wrap: wrap;
    }

    .list-box {
        width: 100%;
    }

    .echarts-box {
        margin-top: 30px;
    }
}
</style>