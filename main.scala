// Scala 3 枚举示例
@main
def main(): Unit =
  // 使用 enum 定义颜色枚举
  val red = Color.Red
  println(s"选择的颜色: $red")
  println(s"颜色名称: ${red.name}")

  // 使用枚举的方法
  println(s"Red 是基础颜色: ${Color.Red.isBasic}")

  // 遍历所有枚举值
  println("所有颜色:")
  Color.values.foreach(c => println(s"  - $c"))

  // 使用枚举进行模式匹配
  def describe(color: Color): String = color match
    case Color.Red   => "热情如火"
    case Color.Green => "生机盎然"
    case Color.Blue  => "宁静深远"

  println(s"Red: ${describe(red)}")
  println(s"Blue: ${describe(Color.Blue)}")

  // 枚举与自定义值
  println(s"HTTP OK 状态码: ${HttpStatus.Ok.code}")
  println(s"HTTP NotFound 描述: ${HttpStatus.NotFound.description}")

// 定义枚举 - Scala 3 语法
enum Color:
  case Red, Green, Blue

  // 枚举可以包含方法
  def isBasic: Boolean = this == Red || this == Green || this == Blue

// 枚举可以包含参数
enum HttpStatus(val code: Int, val description: String):
  case Ok        extends HttpStatus(200, "OK")
  case NotFound  extends HttpStatus(404, "Not Found")
  case ServerError extends HttpStatus(500, "Internal Server Error")
