package fplab

/** Expected failures shared by the pure laboratory modules. */
enum LabError derives CanEqual:
  case NegativeInput(field: String, value: Int)
  case IndexOutOfBounds(index: Int, size: Int)
  case DivisionByZero
  case UnknownVariable(name: String)
  case EmptyInput(context: String)

