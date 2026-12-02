package p066H4;

import android.content.Context;
import android.util.Base64;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.security.SecureRandom;
import p005A4.C0163k;
import p041E6.C0900B;
import p041E6.C0907f;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p375q7.C10725c;
import p423w7.AbstractC11858o;

/* renamed from: H4.s */
/* loaded from: classes3.dex */
public final class C1466s implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final C1468u f5112m;

    /* renamed from: n */
    public final Context f5113n;

    /* renamed from: o */
    public final ServerSocket f5114o;

    /* renamed from: p */
    public final String f5115p;

    /* renamed from: q */
    public final C10725c f5116q;

    /* renamed from: r */
    public final C9528m0 f5117r;

    /* renamed from: s */
    public final C9497U f5118s;

    public C1466s(Context context, C1468u c1468u) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c1468u, "kind");
        this.f5112m = c1468u;
        this.f5113n = context.getApplicationContext();
        this.f5114o = new ServerSocket();
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        this.f5115p = Base64.encodeToString(bArr, 11);
        this.f5116q = new C10725c();
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1458k.f5094a);
        this.f5117r = m15748b;
        this.f5118s = new C9497U(m15748b);
    }

    /* renamed from: b */
    public static final String m3153b(C1466s c1466s) {
        C1468u c1468u = c1466s.f5112m;
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0("<!doctype html>\n<html lang=\"en\"><head><meta charset=\"utf-8\">\n<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">\n<title>Frog Anime profile picture</title>\n<style>\nbody{margin:0;font-family:system-ui,-apple-system,sans-serif;background:#0b0b0f;color:#eee;display:flex;min-height:100vh;align-items:center;justify-content:center}\nmain{max-width:420px;width:100%;padding:28px 24px;box-sizing:border-box;text-align:center}\nh1{font-size:22px;margin:0 0 8px}\np{color:#a8a8b3;margin:0 0 24px;line-height:1.45}\n#pv{{{PREVIEW}};background:#1c1c24 center/cover no-repeat;margin:0 auto 24px}\n.btn{display:block;width:100%;padding:16px;border-radius:14px;background:#fff;color:#000;font-size:17px;font-weight:600;cursor:pointer;box-sizing:border-box;user-select:none}\ninput{display:none}\n.bar{height:6px;background:#26262e;border-radius:3px;overflow:hidden;margin-top:18px;visibility:hidden}\n.bar i{display:block;height:100%;width:0;background:#fff;transition:width .15s}\n#st{min-height:2.9em;margin-top:14px;line-height:1.45}\n.err{color:#ff8a80}.ok{color:#9be89b}\nsmall{display:block;color:#6f6f7a;margin-top:18px}\n</style></head><body><main>\n<h1>{{HEADING}}</h1>\n<p>{{INTRO}}</p>\n<div id=\"pv\"></div>\n<label class=\"btn\" for=\"f\" id=\"pick\">Choose a photo</label>\n<input id=\"f\" type=\"file\" accept=\"image/*\">\n<div class=\"bar\" id=\"bar\"><i id=\"fill\"></i></div>\n<div id=\"st\"></div>\n<small>Big photos are shrunk on your phone before sending. The TV takes up to {{MAX_MB}} MB.</small>\n</main><script>\nconst MAX={{MAX}},MIN={{MIN}};\nconst $=id=>document.getElementById(id);\nconst f=$('f'),st=$('st'),pv=$('pv'),bar=$('bar'),fill=$('fill'),pick=$('pick');\nlet busy=false,shown=null;\nfunction say(t,c){st.textContent=t;st.className=c||'';}\nfunction setBusy(b){busy=b;pick.style.opacity=b?.5:1;pick.style.pointerEvents=b?'none':'';}\nasync function shrink(file){\n  let bmp;\n  try{bmp=await createImageBitmap(file);}catch(e){return null;}\n  const w=bmp.width,h=bmp.height;\n  if(Math.min(w,h)<MIN){const e=new Error('small');e.size=w+'×'+h;throw e;}\n  const s=Math.min(1,{{SHORT}}/Math.min(w,h));\n  const c=document.createElement('canvas');\n  c.width=Math.round(w*s);c.height=Math.round(h*s);\n  c.getContext('2d').drawImage(bmp,0,0,c.width,c.height);\n  // Down in quality until it fits the TV's limit; a busy photo at 0.9 can run past it.\n  let out=null;\n  for(const q of [0.9,0.8,0.7,0.6,0.5]){\n    out=await new Promise(r=>c.toBlob(r,'image/jpeg',q));\n    if(!out||out.size<=MAX)break;\n  }\n  return out;\n}\nf.onchange=async()=>{\n  const file=f.files[0];f.value='';\n  if(!file||busy)return;\n  if(file.type&&!file.type.startsWith('image/')){say(\"That isn't a picture. Choose a photo.\",'err');return;}\n  setBusy(true);say('Getting the photo ready…');\n  let body=null;\n  try{body=await shrink(file);}catch(e){\n    setBusy(false);\n    say('That picture is too small ('+e.size+'). Pick one at least '+MIN+' pixels on each side.','err');\n    return;\n  }\n  if(!body)body=file;\n  if(body.size>MAX){setBusy(false);say('That photo is too large. Pick one under '+Math.round(MAX/1048576)+' MB.','err');return;}\n  if(shown)URL.revokeObjectURL(shown);\n  shown=URL.createObjectURL(body);\n  pv.style.backgroundImage='url('+shown+')';\n  send(body);\n};\nfunction send(body){\n  const x=new XMLHttpRequest();\n  x.open('POST',location.pathname);\n  x.timeout=120000;\n  x.upload.onprogress=e=>{if(e.lengthComputable)fill.style.width=(100*e.loaded/e.total)+'%';};\n  const lost=()=>{bar.style.visibility='hidden';setBusy(false);\n    say(\"Couldn't reach the TV. Check your phone is on the same Wi-Fi and the TV is still showing the code.\",'err');};\n  x.onerror=lost;x.ontimeout=lost;\n  x.onload=()=>{\n    bar.style.visibility='hidden';setBusy(false);\n    let m='';try{m=JSON.parse(x.responseText).message;}catch(e){}\n    if(x.status===200){say(m||'Sent! Check your TV to use it.','ok');pick.textContent='Send a different photo';}\n    else say(m||('The TV refused the photo ('+x.status+').'),'err');\n  };\n  fill.style.width='0';bar.style.visibility='visible';say('Sending to your TV…');setBusy(true);\n  x.setRequestHeader('Content-Type','application/octet-stream');\n  x.send(body);\n}\n</script></body></html>", "{{HEADING}}", m3156i(c1468u.f5123a), false), "{{INTRO}}", m3156i(c1468u.f5124b), false), "{{PREVIEW}}", c1468u.f5128f ? "width:100%;aspect-ratio:16/9;border-radius:14px" : "width:176px;height:176px;border-radius:50%", false), "{{SHORT}}", String.valueOf(c1468u.f5127e), false);
        long j8 = c1468u.f5125c;
        return AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(m12388F0, "{{MAX}}", String.valueOf(j8), false), "{{MIN}}", String.valueOf(c1468u.f5126d), false), "{{MAX_MB}}", String.valueOf(j8 / 1048576), false);
    }

    /* renamed from: c */
    public static final String m3154c(C1466s c1466s, BufferedInputStream bufferedInputStream) {
        int read;
        c1466s.getClass();
        StringBuilder sb = new StringBuilder();
        while (sb.length() < 8192 && (read = bufferedInputStream.read()) >= 0) {
            sb.append((char) read);
            if (AbstractC7049p.m12345T0(sb, "\r\n\r\n")) {
                return sb.toString();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b7 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:11:0x0039, B:13:0x00b1, B:15:0x00b7, B:19:0x00ce, B:21:0x00d2, B:23:0x00d6, B:24:0x00de, B:25:0x00ee, B:26:0x00f3, B:41:0x0079), top: B:7:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:11:0x0039, B:13:0x00b1, B:15:0x00b7, B:19:0x00ce, B:21:0x00d2, B:23:0x00d6, B:24:0x00de, B:25:0x00ee, B:26:0x00f3, B:41:0x0079), top: B:7:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* JADX WARN: Type inference failed for: r2v2, types: [M6.i, V6.f] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3155e(C1466s c1466s, BufferedInputStream bufferedInputStream, OutputStream outputStream, Long l8, AbstractC3097c abstractC3097c) {
        C1461n c1461n;
        int i8;
        C10725c c10725c;
        C1454g c1454g;
        InterfaceC1439A interfaceC1439A;
        OutputStream outputStream2 = outputStream;
        c1466s.getClass();
        try {
            if (abstractC3097c instanceof C1461n) {
                c1461n = (C1461n) abstractC3097c;
                int i9 = c1461n.f5103t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c1461n.f5103t = i9 - Integer.MIN_VALUE;
                    Object obj = c1461n.f5101r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c1461n.f5103t;
                    C0900B c0900b = C0900B.f3255a;
                    C9528m0 c9528m0 = c1466s.f5117r;
                    c10725c = c1466s.f5116q;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (l8 == null) {
                            m3158q(outputStream2, 411, "Your browser didn't say how big the photo is. Try another browser.");
                            return c0900b;
                        }
                        long longValue = l8.longValue();
                        C1468u c1468u = c1466s.f5112m;
                        if (longValue > c1468u.f5125c) {
                            c1466s.m3159l(outputStream2, 413, c1468u.f5129g);
                            return c0900b;
                        }
                        if (!c10725c.m17200e()) {
                            m3158q(outputStream2, 409, "The TV is still receiving another photo. Wait a moment and try again.");
                            return c0900b;
                        }
                        C1457j c1457j = new C1457j(new Float(0.0f));
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c1457j);
                        c1454g = new C1454g(bufferedInputStream, l8.longValue(), new C0163k(c1466s, 2, l8));
                        ?? r22 = c1468u.f5130h;
                        Context context = c1466s.f5113n;
                        AbstractC5444k.m9027g(context, "app");
                        c1461n.f5099p = outputStream2;
                        c1461n.f5100q = c1454g;
                        c1461n.f5103t = 1;
                        obj = r22.mo360e(context, c1454g, c1461n);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1454g c1454g2 = c1461n.f5100q;
                        OutputStream outputStream3 = c1461n.f5099p;
                        AbstractC4759u.m7881Y(obj);
                        c1454g = c1454g2;
                        outputStream2 = outputStream3;
                    }
                    interfaceC1439A = (InterfaceC1439A) obj;
                    if (!(interfaceC1439A instanceof C1473z)) {
                        m3158q(outputStream2, 200, "Sent! Check your TV to use it.");
                        C1456i c1456i = new C1456i(((C1473z) interfaceC1439A).f5147a);
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c1456i);
                    } else {
                        if (!(interfaceC1439A instanceof C1472y)) {
                            throw new C0907f();
                        }
                        if (c1454g.f5090r) {
                            c1466s.m3159l(outputStream2, 400, "The photo didn't arrive completely. Try sending it again.");
                        } else {
                            c1466s.m3159l(outputStream2, ((C1472y) interfaceC1439A).f5146b, ((C1472y) interfaceC1439A).f5145a);
                        }
                    }
                    return c0900b;
                }
            }
            if (i8 != 0) {
            }
            interfaceC1439A = (InterfaceC1439A) obj;
            if (!(interfaceC1439A instanceof C1473z)) {
            }
            return c0900b;
        } finally {
            c10725c.m17201f(null);
        }
        c1461n = new C1461n(c1466s, abstractC3097c);
        Object obj2 = c1461n.f5101r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1461n.f5103t;
        C0900B c0900b2 = C0900B.f3255a;
        C9528m0 c9528m02 = c1466s.f5117r;
        c10725c = c1466s.f5116q;
    }

    /* renamed from: i */
    public static String m3156i(String str) {
        return AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false);
    }

    /* renamed from: m */
    public static void m3157m(OutputStream outputStream, int i8, String str, byte[] bArr) {
        String str2 = i8 != 200 ? i8 != 400 ? i8 != 409 ? i8 != 411 ? i8 != 413 ? i8 != 415 ? i8 != 422 ? i8 != 404 ? i8 != 405 ? "Error" : "Method Not Allowed" : "Not Found" : "Unprocessable Content" : "Unsupported Media Type" : "Payload Too Large" : "Length Required" : "Conflict" : "Bad Request" : "OK";
        byte[] bytes = ("HTTP/1.1 " + i8 + " " + str2 + "\r\nContent-Type: " + str + "\r\nContent-Length: " + bArr.length + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n").getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        outputStream.write(bytes);
        outputStream.write(bArr);
        outputStream.flush();
    }

    /* renamed from: q */
    public static void m3158q(OutputStream outputStream, int i8, String str) {
        byte[] bytes = ("{\"message\":" + AbstractC11858o.m19045b(str) + "}").getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        m3157m(outputStream, i8, "application/json; charset=utf-8", bytes);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f5114o.close();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }

    /* renamed from: l */
    public final void m3159l(OutputStream outputStream, int i8, String str) {
        C3057n0.f11008a.m5415e("Profile picture upload refused status=" + i8 + ": " + str);
        C1455h c1455h = new C1455h(str);
        C9528m0 c9528m0 = this.f5117r;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1455h);
        try {
            m3158q(outputStream, i8, str);
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }
}
