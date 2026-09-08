import re

path = r'dump\camera_settings_local_0.xml'
with open(path, 'r', encoding='utf-8') as f:
    text = f.read()

text = re.sub(r'<string name="pref_video_quality_key">.*?</string>', '<string name="pref_video_quality_key">8,60</string>', text)
text = re.sub(r'<string name="pref_camera_pro_video_quality">.*?</string>', '<string name="pref_camera_pro_video_quality">8,60</string>', text)
if 'pref_camera_hsr_value_key' not in text:
    text = text.replace('</map>', '    <string name="pref_camera_hsr_value_key">60</string>\n</map>')
else:
    text = re.sub(r'<string name="pref_camera_hsr_value_key">.*?</string>', '<string name="pref_camera_hsr_value_key">60</string>', text)

with open(path, 'w', encoding='utf-8') as f:
    f.write(text)
print('Preference file updated on host!')
