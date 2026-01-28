INSERT INTO emotion_tags (id, name) VALUES
  (1, '学习'),
  (2, '人际'),
  (3, '恋爱'),
  (4, '就业'),
  (5, '家庭')
ON DUPLICATE KEY UPDATE name = VALUES(name);

INSERT INTO emotion_entries (id, user_id, emotion_type, note, entry_date) VALUES
  (1, 1, 'HAPPY', '今天完成了一个小目标，心情不错。', DATE_SUB(CURDATE(), INTERVAL 2 DAY)),
  (2, 1, 'ANXIOUS', '最近考试压力有点大。', DATE_SUB(CURDATE(), INTERVAL 1 DAY)),
  (3, 1, 'CALM', '午后散步让我感觉平静。', CURDATE())
ON DUPLICATE KEY UPDATE note = VALUES(note);

INSERT INTO emotion_entry_tags (entry_id, tag_id) VALUES
  (1, 1),
  (2, 1),
  (2, 4),
  (3, 5)
ON DUPLICATE KEY UPDATE entry_id = entry_id;

INSERT INTO chat_messages (id, user_id, role, message, emotion_label, created_at) VALUES
  (1, 1, 'USER', '最近考试压力太大了', 'ANXIOUS', DATE_SUB(NOW(), INTERVAL 6 HOUR)),
  (2, 1, 'AI', '听起来你正在承受不小的压力。要不要试着把事情拆成更小的步骤，我们一起慢慢来？', 'ANXIOUS', DATE_SUB(NOW(), INTERVAL 6 HOUR)),
  (3, 1, 'USER', '今天心情还不错', 'POSITIVE', DATE_SUB(NOW(), INTERVAL 2 HOUR)),
  (4, 1, 'AI', '很高兴听到你有一些积极的感受！可以多说一点让你开心的事情吗？', 'POSITIVE', DATE_SUB(NOW(), INTERVAL 2 HOUR))
ON DUPLICATE KEY UPDATE message = VALUES(message);
