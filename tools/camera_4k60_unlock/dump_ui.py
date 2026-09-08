import xml.etree.ElementTree as ET

tree = ET.parse(r'dump\window_dump.xml')
for n in tree.getroot().iter('node'):
    t = n.attrib.get('text', '')
    d = n.attrib.get('content-desc', '')
    rid = n.attrib.get('resource-id', '')
    b = n.attrib.get('bounds', '')
    if t or d or 'quality' in rid or 'fps' in rid or 'video' in rid:
        print(f"{rid} -> text: '{t}' | desc: '{d}' | bounds: {b}")
