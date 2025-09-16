const val PI = 3.1415
fun main() {
    //2 шаг
    print("Hello world")
    println("Today is sunny!")
    //3 шаг
    println("kfkrkgffffffff,m,,,m,m,m,m,sefo;fffffflpf'f,fffffffffffffff,f,f,,f,f,f,f,f,f,f,ff")
    //4 шаг
    val city = "Moscow"
    var temp = 20
    temp += 5
    println(PI)
    val name = "Liza"
    val year = 2007
    var age = 17
    age += 10
    println(name)
    println(year)
    println(age)
    //5 шаг
    val count: Int = 2
    println(count)
    val myInt: Int = 42
    val myLong: Long = 12345678901234
    val myDouble: Double = 3.14159
    val myFloat: Float = 2.718f
    val myBool: Boolean = true
    val myChar: Char = 'A'
    val myString: String = "Hello, World!"
    val myAny: Any = "This can be any type"
    println("Int: $myInt")
    println("Long: $myLong")
    println("Double: $myDouble")
    println("Float: $myFloat")
    println("Boolean: $myBool")
    println("Char: $myChar")
    println("String: $myString")
    println("Any: $myAny")
    //6 шаг
    val game = "Dota 2"
    val year1 = 2005
    val message = "$game - пользовательская карта для Warcraft III, разрабатываемая с $year1 года"
    println(message)
    //7 шаг
    /*
        многострочный комментарий
        Функций main -
        точка входа в программу
     */
    // fun main(){ начало функции main
    // println("Hello, world!") Вывод строки на консоль
    //} конец функции main
    //fun main(){  // программа начинает исполнение с main
    val name1 = "Denis" // Создаём неизменяемую переменную name присваиваем ей значение "Denis"
    val age1 = 18 // Создаём неизменяемую переменную age типа Int и присваиваем ей 18.
    println("Hello") // Выводит "Hello"
    println("My name is $name1")  // Выводит строку с name
    println("My age is $age1") //Выводит строку с переменной age
    val a = 10 // Создаём неизменяемую переменную c числом 10
    val b = 15 // Создаём неизменяемую переменную c числом  15
    val c = a + b + 8 // Создаём переменную c, где высчитывается a + b + 8
    val str = c.toString() //присваивает переменной str строковое представление объекта, содержащегося в переменной c
    println(str) //выводит строку str
    val numList = arrayOf(1, 2, 3) // Создаём массив чисел 1,2,3
    var x = 0 // Создаём изменяемую переменную x
    while (x < 3) { // Цикл while, который выполняется пока x меньше 3.
        println("Item $x is ${numList[x]}")  // Выводит текущий индекс x и значение элемента массива numList с индексом
        x = x + 1    //увеличивает х(счётчик)
    }
    //}
    //9 шаг
    val number: Double = 12.7
    val integerNumber: Int = number.toInt()
    println(integerNumber)
    val a1: Int = 7
    val b1: Double = 3.5
    val b2: Int = b1.toInt()
    println("Сумма a + b = ${a1 + b2}")
    println("Деление a / b = ${a1 / b2}")
    //10 шаг
    val x1: Double = 65.2
    val isPunk = true
    val message1 = "Hello"
    var y = 15
    y = y + "hello".length
    println("x: $x1")
    println("isPunk: $isPunk")
    println("message: $message1")
    println("y: $y")
    //11 шаг
    print("Hello, ")
    println("Kotlin!")
    print("Введите имя пользователя: ")
    val name3 = readln()
    print("Введите ваш возраст: ")
    val age3 = readln().toInt()
    print("Введите ваш пол: ")
    val pol = readln()
    println("Ваше имя: $name3. Ваш возраст: $age3. Ваш пол: $pol")
    print("Введите ваше имя: ")
    val name4 = readln()
    print("Введите ваш возраст: ")
    val age4 = readln().toInt()
    println("Через 5 лет вам будет ${age4 + 5} лет.")
    //12 шаг
    val unreadCount = 5
    val readCount = 100
    println("У вас ${unreadCount + readCount} сообщений.")
    val k = 10
    val k1 = 3
    println("Сумма: ${k + k1}")
    println("Разность: ${k - k1}")
    println("Произведение: ${k * k1}")
    println("Частное: ${k / k1}")
    println("Остаток: ${k % k1}")
    print("Введите первое число: ")
    val k2 = readln().toInt()
    print("Введите второе число: ")
    val k3 = readln().toInt()
    println("Сумма: ${k2 + k3}")
    println("Разность: ${k2 - k3}")
    println("Произведение: ${k2 * k3}")
    println("Частное: ${k2 / k3}")
    println("Остаток: ${k2 % k3}")
    //13 шаг
    var count1: Int = 10
    count1++
    count1--
    println(count1)
    //14 шаг
    val u = 5
    val u1 = 2
    println(u / u1)
    println(u % u1)
    val totalSeconds = readln().toInt()
    val hours = totalSeconds / 3600
    val minutes = totalSeconds % 3600 / 60
    val seconds = totalSeconds % 3600 % 60
    println("$hours ч $minutes мин $seconds сек")
    //15 шаг
    val fahrenheit = readln().toDouble()
    val celsius = (fahrenheit - 32.0) * (5.0 / 9.0)
    println("$fahrenheit°F = $celsius°C")
}