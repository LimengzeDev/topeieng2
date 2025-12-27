package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.exam.listening.activity.ListenActivity;
import com.tpln.exam.listening.activity.ListeningActivity;
import com.tpln.exam.listening.activity.ListeningAnswerActivity;
import com.tpln.exam.listening.activity.ListeningNewQuestionTypeAnswerActivity;
import com.tpln.exam.listening.activity.ListeningNewQuestionTypeResultFromIsprintActivity;
import com.tpln.exam.listening.activity.ListeningResultActivity;
import com.tpln.exam.listening.activity.SprintLoadingListeningActivity;
import com.tpln.exam.listening.main.ListeningMainActivity;
import com.tpln.exam.word.activity.MemoryWordsActivity;
import com.tpln.exam.word.activity.StudyWordsActivity;
import com.tpln.exam.word.activity.WordCheckActivity;
import com.tpln.exam.word.activity.WordLoadingActivity;
import com.tpln.exam.word.main.WordManActivity;
import com.tpln.exam.word.milestone.MilestoneDetailsActivity;
import java.util.Map;

public class ARouter$$Group$$exam implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/exam/MemoryWordsActivity", RouteMeta.build(routeType, MemoryWordsActivity.class, "/exam/memorywordsactivity", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/StudyWordsActivity", RouteMeta.build(routeType, StudyWordsActivity.class, "/exam/studywordsactivity", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/WordCheckActivity", RouteMeta.build(routeType, WordCheckActivity.class, "/exam/wordcheckactivity", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/Word_Training_Loading", RouteMeta.build(routeType, WordLoadingActivity.class, "/exam/word_training_loading", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listen", RouteMeta.build(routeType, ListenActivity.class, "/exam/listen", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listeningAnswer", RouteMeta.build(routeType, ListeningAnswerActivity.class, "/exam/listeninganswer", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listeningNewQuestionTypeAnswer", RouteMeta.build(routeType, ListeningNewQuestionTypeAnswerActivity.class, "/exam/listeningnewquestiontypeanswer", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listeningNewQuestionTypeResult", RouteMeta.build(routeType, ListeningNewQuestionTypeResultFromIsprintActivity.class, "/exam/listeningnewquestiontyperesult", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listeningRepeat", RouteMeta.build(routeType, ListeningActivity.class, "/exam/listeningrepeat", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listeningResult", RouteMeta.build(routeType, ListeningResultActivity.class, "/exam/listeningresult", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listening_Training_Loading", RouteMeta.build(routeType, SprintLoadingListeningActivity.class, "/exam/listening_training_loading", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/listening_main", RouteMeta.build(routeType, ListeningMainActivity.class, "/exam/listening_main", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/milestone_details", RouteMeta.build(routeType, MilestoneDetailsActivity.class, "/exam/milestone_details", "exam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/exam/word_main", RouteMeta.build(routeType, WordManActivity.class, "/exam/word_main", "exam", null, -1, IPluginManager.PROCESS_AUTO));
    }
}