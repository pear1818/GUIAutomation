Feature: 百度搜索功能测试

  @baidu_search @smoke
  Scenario: 搜索关键字并验证结果
    Given 用户打开百度首页
    When 用户在搜索框输入 "Playwright 自动化测试"