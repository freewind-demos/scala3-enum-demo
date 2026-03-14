# Scala3 枚举示例

## 简介

展示 Scala 3 中枚举（enum）的新语法，比 Scala 2 的 sealed trait 更简洁。

## 基本原理

Scala 3 引入了全新的 enum 语法，比 Scala 2 的 sealed trait + case object 更加简洁。枚举可以包含方法、参数，甚至可以像 ADT（代数数据类型）一样使用。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### Scala 2 vs Scala 3 枚举

**Scala 2 写法：**
```scala
sealed trait Color
case object Red extends Color
case object Green extends Color
case object Blue extends Color
```

**Scala 3 写法：**
```scala
enum Color:
  case Red, Green, Blue
```

### 枚举的方法

枚举可以像类一样定义方法：
```scala
enum Color:
  case Red, Green, Blue

  def isBasic: Boolean = this == Red || this == Green || this == Blue
```

### 枚举参数

枚举可以像这样携带参数：
```scala
enum HttpStatus(val code: Int):
  case Ok extends HttpStatus(200)
  case NotFound extends HttpStatus(404)
```

### 枚举与模式匹配

枚举非常适合模式匹配：
```scala
def describe(color: Color): String = color match
  case Color.Red   => "热情如火"
  case Color.Green => "生机盎然"
  case Color.Blue  => "宁静深远"
```

## 关键代码详解

```scala
enum Color:
  case Red, Green, Blue

  def isBasic: Boolean = this == Red || this == Green || this == Blue
```
定义了一个包含方法的自定义枚举。

```scala
enum HttpStatus(val code: Int, val description: String):
  case Ok extends HttpStatus(200, "OK")
```
带参数的枚举，每个 case 可以有不同的参数值。
