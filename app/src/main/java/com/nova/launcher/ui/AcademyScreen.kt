package com.nova.launcher.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nova.launcher.data.academy.*
import kotlinx.coroutines.launch

private enum class AcademyTab{OVERVIEW,KNOWLEDGE,RECALL,MISTAKES,PROGRESS}
@Composable fun AcademyScreen(onBack:()->Unit){
 val context=LocalContext.current;val dao=remember{AcademyDatabase.get(context).dao()};val scope=rememberCoroutineScope()
 val subjects by dao.subjects().collectAsState(emptyList());val mistakes by dao.mistakes().collectAsState(emptyList())
 val due by dao.dueCards().collectAsState(emptyList());val attempts by dao.attemptCount().collectAsState(0);val correct by dao.correctCount().collectAsState(0)
 var tab by remember{mutableStateOf(AcademyTab.OVERVIEW)};var addSubject by remember{mutableStateOf(false)};var addMistake by remember{mutableStateOf(false)}
 Column(Modifier.fillMaxSize()){
 Row(Modifier.fillMaxWidth().padding(12.dp),verticalAlignment=Alignment.CenterVertically){IconButton(onClick=onBack){Icon(Icons.Outlined.ArrowBack,"Back")};Column(Modifier.weight(1f)){Text("N O V A  /  A C A D E M Y",color=NovaCyan,fontSize=10.sp);Text("Knowledge Core",fontSize=23.sp,fontWeight=FontWeight.SemiBold)};Icon(Icons.Outlined.School,null,tint=NovaCyan)}
 ScrollableTabRow(tab.ordinal,edgePadding=8.dp){AcademyTab.values().forEach{t->Tab(tab==t,{tab=t},text={Text(t.name)})}}
 when(tab){
 AcademyTab.OVERVIEW->LazyColumn(Modifier.padding(17.dp),verticalArrangement=Arrangement.spacedBy(13.dp)){item{Text("YOUR NEXT FRONTIER",color=NovaCyan,fontSize=10.sp);Text("Build deeper understanding.",fontSize=27.sp);Text("Think / Solve / Recall / Master",color=NovaMuted)};item{Row(horizontalArrangement=Arrangement.spacedBy(7.dp)){Metric("SUBJECTS",subjects.size.toString(),Modifier.weight(1f));Metric("REVIEWS DUE",due.size.toString(),Modifier.weight(1f));Metric("OPEN MISTAKES",mistakes.count{!it.resolved}.toString(),Modifier.weight(1f))}};item{Action("KNOWLEDGE ARCHITECTURE","Manage subjects and concepts",Icons.Outlined.AccountTree){tab=AcademyTab.KNOWLEDGE}};item{Button(onClick={addSubject=true},modifier=Modifier.fillMaxWidth()){Text("＋  CREATE SUBJECT")}};item{Action("ACTIVE RECALL","Review due questions",Icons.Outlined.Psychology){tab=AcademyTab.RECALL}};item{Action("MISTAKE JOURNAL","Capture and correct errors",Icons.Outlined.EditNote){tab=AcademyTab.MISTAKES}};item{Action("LEARNING EVIDENCE","Inspect your progress",Icons.Outlined.Insights){tab=AcademyTab.PROGRESS}}}
 AcademyTab.KNOWLEDGE->KnowledgeTab(subjects,dao)
 AcademyTab.RECALL->RecallTab(due,dao,scope)
 AcademyTab.MISTAKES->MistakesTab(mistakes,dao,scope){addMistake=true}
 AcademyTab.PROGRESS->Column(Modifier.padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){Text("LEARNING EVIDENCE",color=NovaCyan);Text("Progress, measured honestly.",fontSize=24.sp);Metric("RECORDED ATTEMPTS",attempts.toString(),Modifier.fillMaxWidth());Metric("CORRECT RESPONSES",correct.toString(),Modifier.fillMaxWidth());Metric("ACCURACY",if(attempts==0)"—" else (correct*100/attempts).toString()+"%",Modifier.fillMaxWidth());Text("Accuracy is one signal; transfer and retention need further assessment.",color=NovaMuted)}
 }
 }
 if(addSubject){var name by remember{mutableStateOf("")};var desc by remember{mutableStateOf("")};AlertDialog(onDismissRequest={addSubject=false},title={Text("New subject")},text={Column{OutlinedTextField(name,{name=it},label={Text("Name")});OutlinedTextField(desc,{desc=it},label={Text("Description")})}},confirmButton={TextButton(onClick={if(name.isNotBlank())scope.launch{dao.addSubject(SubjectEntity(name=name.trim(),description=desc.trim()))};addSubject=false}){Text("Create")}},dismissButton={TextButton(onClick={addSubject=false}){Text("Cancel")}})}
 if(addMistake){var subject by remember{mutableStateOf("")};var detail by remember{mutableStateOf("")};AlertDialog(onDismissRequest={addMistake=false},title={Text("Record mistake")},text={Column{OutlinedTextField(subject,{subject=it},label={Text("Subject")});OutlinedTextField(detail,{detail=it},label={Text("What went wrong?")})}},confirmButton={TextButton(onClick={if(subject.isNotBlank()&&detail.isNotBlank())scope.launch{dao.addMistake(MistakeEntity(subject=subject,description=detail))};addMistake=false}){Text("Save")}},dismissButton={TextButton(onClick={addMistake=false}){Text("Cancel")}})}
}
@Composable private fun KnowledgeTab(subjects:List<SubjectEntity>,dao:AcademyDao){
 val scope=rememberCoroutineScope();var selected by remember{mutableStateOf<Long?>(null)};var title by remember{mutableStateOf("")};var note by remember{mutableStateOf("")};var cardConcept by remember{mutableStateOf<Long?>(null)};var prompt by remember{mutableStateOf("")};var answer by remember{mutableStateOf("")}
 val concepts=selected?.let{dao.concepts(it)}?.collectAsState(initial=emptyList())
 LazyColumn(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)){item{Text("Select a subject to expand its concept map.",color=NovaMuted)}
 items(subjects,key={it.id}){s->Surface(onClick={selected=if(selected==s.id)null else s.id},color=NovaPanel,shape=RoundedCornerShape(14.dp)){Column(Modifier.fillMaxWidth().padding(14.dp)){Text(s.name,color=NovaCyan,fontWeight=FontWeight.Bold);Text(s.description,color=NovaMuted);if(selected==s.id){concepts?.value?.forEach{concept->Column{Text("• "+concept.title+" — "+concept.explanation,color=NovaText);TextButton(onClick={cardConcept=concept.id}){Text("CREATE RECALL CARD")}}};OutlinedTextField(title,{title=it},label={Text("Concept title")});OutlinedTextField(note,{note=it},label={Text("Explanation / notes")});TextButton(onClick={if(title.isNotBlank())scope.launch{dao.addConcept(ConceptEntity(subjectId=s.id,title=title,explanation=note));title="";note=""}}){Text("ADD CONCEPT")}}}}}
 if(subjects.isEmpty())item{Text("Create a subject to begin mapping your knowledge.",color=NovaMuted)}
 }
 if(cardConcept!=null){AlertDialog(onDismissRequest={cardConcept=null},title={Text("New recall card")},text={Column(verticalArrangement=Arrangement.spacedBy(8.dp)){OutlinedTextField(prompt,{prompt=it},label={Text("Question / prompt")});OutlinedTextField(answer,{answer=it},label={Text("Answer")})}},confirmButton={TextButton(onClick={val id=cardConcept;if(id!=null&&prompt.isNotBlank()&&answer.isNotBlank())scope.launch{dao.addCard(RecallCardEntity(conceptId=id,prompt=prompt.trim(),answer=answer.trim(),dueAt=System.currentTimeMillis()))};prompt="";answer="";cardConcept=null}){Text("CREATE")}},dismissButton={TextButton(onClick={cardConcept=null}){Text("CANCEL")}})}
}
@Composable private fun RecallTab(cards:List<RecallCardEntity>,dao:AcademyDao,scope:kotlinx.coroutines.CoroutineScope){
 var card by remember(cards){mutableStateOf(cards.firstOrNull())};var reveal by remember{mutableStateOf(false)}
 Column(Modifier.fillMaxSize().padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){Text("RETRIEVAL PRACTICE",color=NovaCyan);Text("Recall, don't reread.",fontSize=25.sp);Text(cards.size.toString()+" cards due",color=NovaMuted)
 if(card==null)Text("Your recall queue is clear. Add recall cards to concepts to begin.",color=NovaMuted)
 else Surface(color=NovaPanel,shape=RoundedCornerShape(18.dp)){Column(Modifier.padding(16.dp)){Text(card!!.prompt,fontSize=20.sp);OutlinedButton(onClick={reveal=!reveal}){Text(if(reveal)"Hide answer" else "Reveal answer")};if(reveal){Text(card!!.answer);Row{listOf("Again","Hard","Good","Easy").forEachIndexed{grade,label->TextButton(onClick={val current=card!!;val days=RecallScheduler.nextInterval(current.intervalDays,current.repetitions,grade);scope.launch{dao.grade(current.id,days,current.repetitions+1,System.currentTimeMillis()+days*86400000L,grade);dao.addAttempt(AttemptEntity(conceptId=current.conceptId,response=if(grade>=2)"recalled" else "needs review",correct=grade>=2,confidence=grade))};card=cards.firstOrNull{it.id!=current.id};reveal=false}){Text(label)}}}}}}
 }
}
@Composable private fun MistakesTab(items:List<MistakeEntity>,dao:AcademyDao,scope:kotlinx.coroutines.CoroutineScope,add:()->Unit){
 LazyColumn(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){item{Button(onClick=add){Text("Record mistake")}};items(items,key={it.id}){m->Surface(color=NovaPanel,shape=RoundedCornerShape(12.dp)){Column(Modifier.padding(13.dp)){Text(m.subject,color=NovaCyan);Text(m.description);if(!m.resolved)TextButton(onClick={scope.launch{dao.resolve(m.id)}}){Text("MARK CORRECTED")}else Text("RESOLVED",color=NovaCyan)}}};if(items.isEmpty())item{Text("No mistakes recorded yet.",color=NovaMuted)}}
}
@Composable private fun Metric(label:String,value:String,modifier:Modifier=Modifier){Surface(modifier,color=NovaPanel,shape=RoundedCornerShape(12.dp)){Column(Modifier.padding(11.dp)){Text(label,color=NovaMuted,fontSize=9.sp);Text(value,color=NovaText,fontSize=21.sp,fontWeight=FontWeight.Bold)}}}
@Composable private fun Action(title:String,desc:String,icon:androidx.compose.ui.graphics.vector.ImageVector,click:()->Unit){Surface(onClick=click,color=NovaPanel,shape=RoundedCornerShape(15.dp)){Row(Modifier.fillMaxWidth().padding(15.dp),verticalAlignment=Alignment.CenterVertically){Icon(icon,null,tint=NovaCyan);Spacer(Modifier.width(12.dp));Column{Text(title,color=NovaCyan,fontSize=10.sp);Text(desc,color=NovaText,fontSize=13.sp)}}}}
