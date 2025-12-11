const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootmnc45e79/",
            name: "springbootmnc45e79",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootmnc45e79/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "个人健康管理系统"
        } 
    }
}
export default base
