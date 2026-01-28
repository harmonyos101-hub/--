package com.example.mood.service;

import com.example.mood.model.EmotionType;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {
    public List<String> recommendForEmotion(EmotionType emotionType) {
        List<String> recommendations = new ArrayList<>();
        if (emotionType == EmotionType.SAD || emotionType == EmotionType.ANXIOUS || emotionType == EmotionType.STRESSED) {
            recommendations.add("播放轻柔的放松音乐");
            recommendations.add("4-7-8 呼吸训练：吸气4秒，屏息7秒，呼气8秒，重复4次");
            recommendations.add("5分钟冥想引导音频");
            recommendations.add("烦恼拆解练习：写下困扰、可控的部分、下一步最小行动");
        } else if (emotionType == EmotionType.CALM) {
            recommendations.add("保持规律作息，适度运动巩固状态");
            recommendations.add("记录今天让你平静的三件小事");
        } else {
            recommendations.add("把积极体验记录下来，给未来的自己打气");
            recommendations.add("和朋友分享一件让你开心的小事");
        }
        return recommendations;
    }
}
