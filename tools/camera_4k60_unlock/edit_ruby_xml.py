path_in = r'dump\device_features_ruby.xml'
path_out = r'dump\device_features_ruby_mod.xml'

with open(path_in, 'r', encoding='utf-8') as f:
    xml = f.read()

target = '<bool name="support_camera_4k_quality">true</bool>'
replacement = '''<bool name="support_camera_4k_quality">true</bool>
    <bool name="support_camera_4k_60fps">true</bool>
    <bool name="support_camera_video_4k_60fps">true</bool>
    <bool name="is_support_4k_60fps">true</bool>'''

if target in xml and 'support_camera_4k_60fps' not in xml:
    xml = xml.replace(target, replacement)

with open(path_out, 'w', encoding='utf-8') as f:
    f.write(xml)

print('Generated modified ruby.xml!')
