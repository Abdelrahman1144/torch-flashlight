import math, os
from PIL import Image, ImageDraw
names=["circle","squircle","square","hexagon","flower","diamond"]
def se(c,s,n):
    return (math.copysign(abs(c)**(2/n),c), math.copysign(abs(s)**(2/n),s))
def unit(s,t):
    c,sn=math.cos(t),math.sin(t)
    if s==0: return (c,sn)
    if s==1: return se(c,sn,4)
    if s==2: return se(c,sn,9)
    if s==3:
        m=t%(math.pi/3); r=math.cos(math.pi/6)/math.cos(m-math.pi/6); return (r*c,r*sn)
    if s==4:
        r=(1+0.11*math.cos(8*t))/1.11; return (r*c,r*sn)
    return se(c,sn,1.25)
def poly(s,cx,cy,r,N=120):
    return [(cx+r*unit(s,2*math.pi*i/N)[0], cy+r*unit(s,2*math.pi*i/N)[1]) for i in range(N)]
def glyph(cx,cy,g):
    head=[(-.55,-.9),(.55,-.9),(.32,-.35),(-.32,-.35)]
    body=[(-.32,-.28),(.32,-.28),(.32,.9),(-.32,.9)]
    sw=[(-.1,-.05),(.1,-.05),(.1,.3),(-.1,.3)]
    f=lambda P:[(cx+g*x,cy+g*y) for x,y in P]
    return f(head),f(body),f(sw)
def d(P): return "M"+" L".join("%.2f,%.2f"%p for p in P)+" Z"
os.makedirs("res/mipmap-anydpi-v26",exist_ok=True); os.makedirs("res/mipmap-xxxhdpi",exist_ok=True); os.makedirs("res/drawable",exist_ok=True)
BG="#181C24"; FG="#FFB300"
for i,n in enumerate(names):
    r=34; g=r*0.42
    h,b,s=glyph(54,54,g)
    open(f"res/drawable/ic_fg_{n}.xml","w").write(f'<vector xmlns:android="http://schemas.android.com/apk/res/android" android:width="108dp" android:height="108dp" android:viewportWidth="108" android:viewportHeight="108"><path android:fillColor="{BG}" android:strokeColor="#3A4150" android:strokeWidth="1.5" android:pathData="{d(poly(i,54,54,r))}"/><path android:fillColor="{FG}" android:pathData="{d(h)} {d(b)}"/><path android:fillColor="{BG}" android:pathData="{d(s)}"/></vector>')
    open(f"res/mipmap-anydpi-v26/ic_l_{n}.xml","w").write(f'<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android"><background android:drawable="@android:color/transparent"/><foreground android:drawable="@drawable/ic_fg_{n}"/></adaptive-icon>')
    # legacy png
    S=192*4; im=Image.new("RGBA",(S,S),(0,0,0,0)); dr=ImageDraw.Draw(im)
    dr.polygon(poly(i,S/2,S/2,S*0.46),fill=BG,outline="#3A4150",width=8)
    gg=S*0.46*0.42; h,b,s=glyph(S/2,S/2,gg)
    dr.polygon(h,fill=FG); dr.polygon(b,fill=FG); dr.polygon(s,fill=BG)
    im.resize((192,192),Image.LANCZOS).save(f"res/mipmap-xxxhdpi/ic_l_{n}.png")
# preview
W=Image.new("RGB",(6*230+20,3*230+20),"#0E1116")
for i,n in enumerate(names):
    for row,(fill,st,gc) in enumerate([("#252B36","#3A4150","#9aa3b2"),("#FFB300","#FFE082","#1A1405")]):
        S=800; im=Image.new("RGBA",(S,S),(0,0,0,0)); dr=ImageDraw.Draw(im)
        dr.polygon(poly(i,S/2,S/2,S*0.48),fill=fill,outline=st,width=14)
        g=S*0.48*0.42; import math as m
        # power glyph
        cx=cy=S/2
        dr.arc([cx-g,cy-g,cx+g,cy+g],-60+90-90,240+30+30,fill=gc,width=int(g*0.2)) if False else None
        dr.arc([cx-g,cy-g,cx+g,cy+g],-30,-60+360,fill=gc,width=int(g*0.2))
        dr.line([cx,cy-g*1.05,cx,cy-g*.05],fill=gc,width=int(g*.2))
        W.paste(im.resize((210,210),Image.LANCZOS),(10+i*230,10+row*230),im.resize((210,210),Image.LANCZOS))
    im=Image.open(f"res/mipmap-xxxhdpi/ic_l_{n}.png").resize((210,210))
    W.paste(im,(10+i*230,10+2*230),im)
W.save("preview.png")
# manifest aliases
al="".join(f'<activity-alias android:name=".Alias{i}" android:targetActivity=".MainActivity" android:label="Torch" android:icon="@mipmap/ic_l_{n}" android:roundIcon="@mipmap/ic_l_{n}" android:enabled="{"true" if i==1 else "false"}" android:exported="true"><intent-filter><action android:name="android.intent.action.MAIN"/><category android:name="android.intent.category.LAUNCHER"/></intent-filter></activity-alias>\n' for i,n in enumerate(names))
open("AndroidManifest.xml","w").write(f'''<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android" package="com.torch.app" android:versionCode="5" android:versionName="1.4">
<uses-sdk android:minSdkVersion="23" android:targetSdkVersion="34"/>
<uses-feature android:name="android.hardware.camera.flash" android:required="false"/>
<application android:label="Torch" android:icon="@mipmap/ic_l_squircle" android:roundIcon="@mipmap/ic_l_squircle" android:theme="@android:style/Theme.Material.NoActionBar">
<activity android:name=".MainActivity" android:exported="true" android:configChanges="orientation|screenSize|keyboardHidden"/>
{al}<receiver android:name=".TorchWidget" android:label="Torch" android:exported="true">
<intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE"/></intent-filter>
<meta-data android:name="android.appwidget.provider" android:resource="@xml/torch_widget_info"/>
</receiver>
</application>
</manifest>''')
