package com.nova.launcher.data.academy
import org.junit.Assert.assertEquals
import org.junit.Test
class RecallSchedulerTest{
 @Test fun againResets(){assertEquals(1,RecallScheduler.nextInterval(12,4,0))}
 @Test fun hardKeepsClose(){assertEquals(13,RecallScheduler.nextInterval(12,4,1))}
 @Test fun goodExtends(){assertEquals(26,RecallScheduler.nextInterval(12,4,2))}
 @Test fun easyExtendsFurther(){assertEquals(39,RecallScheduler.nextInterval(12,4,3))}
 @Test fun capsAtYear(){assertEquals(365,RecallScheduler.nextInterval(300,4,3))}
}
