package com.nova.launcher.data.academy
object RecallScheduler{
 fun nextInterval(previous:Int,repetitions:Int,grade:Int):Int{
 if(grade<=0)return 1
 if(grade==1)return (previous+1).coerceAtLeast(1)
 val base=when{repetitions<=0->1;repetitions==1->3;else->(previous*2.2).toInt()}
 return (if(grade==3)(base*1.5).toInt() else base).coerceIn(1,365)
 }
}
