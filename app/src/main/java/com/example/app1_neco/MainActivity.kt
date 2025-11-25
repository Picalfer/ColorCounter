package com.example.app1_neco

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView //автоматический импорт элементов дял использования
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {

    private var myText: TextView? = null //создали переменную
    private var layout1: ConstraintLayout? = null //создали переменную
    private var counter = 0 //чило, которым будем считать
    private var start: Boolean = false //условие начала счета
//    private var button1: Button? = null


    override fun onCreate(savedInstanceState: Bundle?) { //при запуске приложения
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        myText = findViewById(R.id.myText) //нашли по id конкретный textView
        layout1 = findViewById(R.id.layout1)
//        button1 = findViewById(R.id.button1)

        Thread { //запускаем второстепенный поток
            start = true //переменную старта меняем на true
            while (start) { //создаем цикл, который раюотает пока start равно true
                Thread.sleep(1000) //делаем задержку чтобы содержимое цикла работала с интервалом в секунду
                runOnUiThread {  //код второстепенного потока не может изменять элементы UI, поэтому прописываем эту команду и пишем внутри неё
                    if (counter % 2 == 0) { //условие чтобы цвет изменялся только при четном значении переменной
                        layout1?.setBackgroundColor(Color.GREEN) //изменение цвета на зеленый
                    } else layout1?.setBackgroundColor(Color.MAGENTA) //измененние цвета на фиолетовый при нечетном значении переменной

                    myText?.text =
                        counter.toString() //textView, который записан в переменной должен отображать переменную счетчика, переведенную в текст
                    counter++ //прибавляем единицу к переменной
                }


            }
        }.start() //запускаем поток

//        Thread {
//            while (true) {
//               runOnUiThread {
//                  button1
//               }
//            }
//        }.start()
//    }


//    fun stopCount() {
//        Thread {
//            runOnUiThread {
//                while (true) {
//                    if (start) {
//                        start = false
//                    } else start = true
//                }
//            }
//        }
//    }


    }


    override fun onDestroy() {
        super.onDestroy()
        start = false //отключаем цикл при закрытиии приложения
    }

}