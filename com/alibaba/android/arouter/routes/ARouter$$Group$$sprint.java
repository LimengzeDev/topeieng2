package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.sprint.activity.CataloguePageActivity;
import com.tpln.sprint.activity.EnsprintCompositeQuestionActivity;
import com.tpln.sprint.activity.EnsprintCompositeQuestionNewActivity;
import com.tpln.sprint.activity.EnsprintIntegratedTrainingAnalyzeActivity;
import com.tpln.sprint.activity.EnsprintIntegratedTrainingNewResultActivity;
import com.tpln.sprint.activity.EnsprintIntegratedTrainingResultActivity;
import com.tpln.sprint.activity.EnsprintLongDifficultSentenceQuestionActivity;
import com.tpln.sprint.activity.EnsprintMilestoneActivity;
import com.tpln.sprint.activity.EnsprintRealQuestionActivity;
import com.tpln.sprint.activity.EnsprintRealQuestionExplanationActivity;
import com.tpln.sprint.activity.EnsprintTcCompositeQuestionNewActivity;
import com.tpln.sprint.activity.EnsprintTcIntegratedTrainingNewResultActivity;
import com.tpln.sprint.activity.EnsprintTestYourSkillsResultActivity;
import com.tpln.sprint.activity.EnsprintWriteResultActivity;
import com.tpln.sprint.activity.SpringWordLoadingActivity;
import com.tpln.sprint.activity.SprintFollowUpActivity;
import com.tpln.sprint.activity.SprintIntegratedFollowUpActivity;
import com.tpln.sprint.activity.SprintLoadingPageActivity;
import com.tpln.sprint.activity.SprintMainActivity;
import com.tpln.sprint.activity.SprintMainSchoolActivity;
import com.tpln.sprint.activity.SprintNewFollowUpActivity;
import com.tpln.sprint.activity.SprintRankActivity;
import com.tpln.sprint.activity.SprintReciteActivity;
import com.tpln.sprint.activity.SprintReciteSentenceActivity;
import com.tpln.sprint.activity.SprintReciteTrainActivity;
import com.tpln.sprint.activity.SprintSpecialTrainingActivity;
import com.tpln.sprint.activity.writing.SprintWritingActivity;
import com.tpln.sprint.fragment.SprintMainFragment;
import com.tpln.sprint.fragment.SprintMainSchoolFragment;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$sprint implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        Map<String, RouteMeta> map2 = map;
        RouteType routeType = RouteType.ACTIVITY;
        RouteType routeType2 = routeType;
        map2.put("/sprint/catalogueList", RouteMeta.build(routeType2, CataloguePageActivity.class, "/sprint/cataloguelist", "sprint", new HashMap<String, Integer>() {
            {
                Integer valueOf = Integer.valueOf(8);
                put("SPRINT_DATA", valueOf);
                put("SPRINTCOURSEID", valueOf);
            }
        }, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/compsoiteQuestion", RouteMeta.build(routeType, EnsprintCompositeQuestionActivity.class, "/sprint/compsoitequestion", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/followup", RouteMeta.build(routeType2, SprintFollowUpActivity.class, "/sprint/followup", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/integrated/newtraining", RouteMeta.build(routeType2, EnsprintIntegratedTrainingNewResultActivity.class, "/sprint/integrated/newtraining", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/integrated/tcnewtraining", RouteMeta.build(routeType2, EnsprintTcIntegratedTrainingNewResultActivity.class, "/sprint/integrated/tcnewtraining", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/integrated/training", RouteMeta.build(routeType2, EnsprintIntegratedTrainingResultActivity.class, "/sprint/integrated/training", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/integrated/training/analyze", RouteMeta.build(routeType2, EnsprintIntegratedTrainingAnalyzeActivity.class, "/sprint/integrated/training/analyze", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/integratedfollowup", RouteMeta.build(routeType2, SprintIntegratedFollowUpActivity.class, "/sprint/integratedfollowup", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/loading_Page", RouteMeta.build(routeType2, SprintLoadingPageActivity.class, "/sprint/loading_page", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/longDifficultQuestionSentence", RouteMeta.build(routeType2, EnsprintLongDifficultSentenceQuestionActivity.class, "/sprint/longdifficultquestionsentence", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType3 = RouteType.FRAGMENT;
        map2.put("/sprint/main_fragment", RouteMeta.build(routeType3, SprintMainFragment.class, "/sprint/main_fragment", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/main_school_fragment", RouteMeta.build(routeType3, SprintMainSchoolFragment.class, "/sprint/main_school_fragment", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/mainactivity", RouteMeta.build(routeType, SprintMainActivity.class, "/sprint/mainactivity", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/mainaschoolctivity", RouteMeta.build(routeType, SprintMainSchoolActivity.class, "/sprint/mainaschoolctivity", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/milestone", RouteMeta.build(routeType, EnsprintMilestoneActivity.class, "/sprint/milestone", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/newcompsoiteQuestion", RouteMeta.build(routeType, EnsprintCompositeQuestionNewActivity.class, "/sprint/newcompsoitequestion", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/newfollowup", RouteMeta.build(routeType2, SprintNewFollowUpActivity.class, "/sprint/newfollowup", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/rank", RouteMeta.build(routeType, SprintRankActivity.class, "/sprint/rank", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/realQuestion", RouteMeta.build(routeType2, EnsprintRealQuestionActivity.class, "/sprint/realquestion", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/realQuestionExplanation", RouteMeta.build(routeType2, EnsprintRealQuestionExplanationActivity.class, "/sprint/realquestionexplanation", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/recitationTraining", RouteMeta.build(routeType, SprintReciteTrainActivity.class, "/sprint/recitationtraining", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/recite", RouteMeta.build(routeType, SprintReciteActivity.class, "/sprint/recite", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/reciteSentence", RouteMeta.build(routeType, SprintReciteSentenceActivity.class, "/sprint/recitesentence", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/specialTraining", RouteMeta.build(routeType, SprintSpecialTrainingActivity.class, "/sprint/specialtraining", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/sprint_special_writing", RouteMeta.build(routeType, SprintWritingActivity.class, "/sprint/sprint_special_writing", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/tcnewcompsoiteQuestion", RouteMeta.build(routeType, EnsprintTcCompositeQuestionNewActivity.class, "/sprint/tcnewcompsoitequestion", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/testyour/skills", RouteMeta.build(routeType2, EnsprintTestYourSkillsResultActivity.class, "/sprint/testyour/skills", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/sprint/wordTraining", RouteMeta.build(routeType, SpringWordLoadingActivity.class, "/sprint/wordtraining", "sprint", null, -1, IPluginManager.PROCESS_AUTO));
        routeType2 = routeType;
        map2.put("/sprint/write/skills", RouteMeta.build(routeType2, EnsprintWriteResultActivity.class, "/sprint/write/skills", "sprint", /* anonymous class already generated */, -1, IPluginManager.PROCESS_AUTO));
    }
}