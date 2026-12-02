package p083J5;

import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.xmlpull.v1.XmlPullParser;
import p003A2.C0033C0;
import p026D.C0478A;
import p038E3.C0767b;
import p040E5.C0867C;
import p040E5.C0872H;
import p112N.C3113J;
import p118N5.C3192l;
import p172U1.C4670V;
import p283g6.AbstractC7517e;
import p283g6.C7518f;
import p435y2.C12062d;
import p435y2.C12063e;
import p435y2.C12065g;

/* renamed from: J5.o */
/* loaded from: classes3.dex */
public abstract class AbstractC1943o {

    /* renamed from: a */
    public final String f7011a;

    /* renamed from: b */
    public final Object f7012b;

    /* renamed from: c */
    public Object f7013c;

    /* renamed from: d */
    public final List f7014d;

    public AbstractC1943o(String str) {
        AbstractC1929a.m3972c(str);
        this.f7011a = str;
        this.f7012b = new C1930b("MediaControlChannel", null);
        this.f7014d = Collections.synchronizedList(new ArrayList());
    }

    /* renamed from: g */
    public static int m4001g(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return -1;
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e3) {
            throw C4670V.m7744b(null, e3);
        }
    }

    /* renamed from: h */
    public static long m4002h(XmlPullParser xmlPullParser, String str, long j8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j8;
        }
        try {
            return Long.parseLong(attributeValue);
        } catch (NumberFormatException e3) {
            throw C4670V.m7744b(null, e3);
        }
    }

    /* renamed from: i */
    public static int m4003i(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            throw new C0033C0(str, 2);
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e3) {
            throw C4670V.m7744b(null, e3);
        }
    }

    /* renamed from: b */
    public abstract Object mo4005b();

    /* renamed from: c */
    public Object m4006c(String str) {
        int i8 = 0;
        while (true) {
            LinkedList linkedList = (LinkedList) this.f7014d;
            if (i8 >= linkedList.size()) {
                AbstractC1943o abstractC1943o = (AbstractC1943o) this.f7013c;
                if (abstractC1943o == null) {
                    return null;
                }
                return abstractC1943o.m4006c(str);
            }
            Pair pair = (Pair) linkedList.get(i8);
            if (((String) pair.first).equals(str)) {
                return pair.second;
            }
            i8++;
        }
    }

    /* renamed from: d */
    public boolean mo4007d(String str) {
        return false;
    }

    /* renamed from: e */
    public Object m4008e(XmlPullParser xmlPullParser) {
        boolean z8 = false;
        int i8 = 0;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            AbstractC1943o abstractC1943o = null;
            if (eventType == 1) {
                return null;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (((String) this.f7012b).equals(name)) {
                    mo4010j(xmlPullParser);
                    z8 = true;
                } else if (z8) {
                    if (i8 > 0) {
                        i8++;
                    } else if (mo4007d(name)) {
                        mo4010j(xmlPullParser);
                    } else {
                        boolean equals = "QualityLevel".equals(name);
                        String str = this.f7011a;
                        if (equals) {
                            abstractC1943o = new C12063e(this, str, "QualityLevel");
                        } else if ("Protection".equals(name)) {
                            abstractC1943o = new C12062d(this, str, "Protection");
                        } else if ("StreamIndex".equals(name)) {
                            abstractC1943o = new C12065g(this, str);
                        }
                        if (abstractC1943o == null) {
                            i8 = 1;
                        } else {
                            mo4004a(abstractC1943o.m4008e(xmlPullParser));
                        }
                    }
                }
            } else if (eventType != 3) {
                if (eventType == 4 && z8 && i8 == 0) {
                    mo4011k(xmlPullParser);
                }
            } else if (!z8) {
                continue;
            } else if (i8 > 0) {
                i8--;
            } else {
                String name2 = xmlPullParser.getName();
                mo4009f(xmlPullParser);
                if (!mo4007d(name2)) {
                    return mo4005b();
                }
            }
            xmlPullParser.next();
        }
    }

    /* renamed from: j */
    public abstract void mo4010j(XmlPullParser xmlPullParser);

    /* renamed from: l */
    public void m4012l(Object obj, String str) {
        ((LinkedList) this.f7014d).add(Pair.create(str, obj));
    }

    /* renamed from: m */
    public void m4013m(C1942n c1942n) {
        this.f7014d.add(c1942n);
    }

    /* renamed from: n */
    public long m4014n() {
        C6062z c6062z = (C6062z) this.f7013c;
        if (c6062z != null) {
            return ((AtomicLong) c6062z.f24122o).getAndIncrement();
        }
        C1930b c1930b = (C1930b) this.f7012b;
        Log.e(c1930b.f6967a, c1930b.m3979d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    /* renamed from: o */
    public void m4015o(long j8, String str) {
        C6062z c6062z = (C6062z) this.f7013c;
        if (c6062z == null) {
            C1930b c1930b = (C1930b) this.f7012b;
            Log.e(c1930b.f6967a, c1930b.m3979d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        C0872H c0872h = (C0872H) c6062z.f24121n;
        if (c0872h == null) {
            throw new IllegalStateException("Device is not connected");
        }
        String str2 = this.f7011a;
        AbstractC1929a.m3972c(str2);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("The message payload cannot be null or empty");
        }
        if (str.length() > 524288) {
            C1930b c1930b2 = C0872H.f3077F;
            Log.w(c1930b2.f6967a, c1930b2.m3979d("Message send failed. Message exceeds maximum size", new Object[0]));
            throw new IllegalArgumentException("Message exceeds maximum size524288");
        }
        C3192l m5577b = C3192l.m5577b();
        m5577b.f11531d = new C0867C(c0872h, str2, str, 1);
        m5577b.f11530c = 8405;
        C0478A m5472c = c0872h.m5472c(1, m5577b.m5578a());
        C0767b c0767b = new C0767b(c6062z, j8, 1);
        m5472c.getClass();
        ((C3113J) m5472c.f1700c).m5488e(new C7518f(AbstractC7517e.f30984a, c0767b));
        m5472c.m1217i();
    }

    public AbstractC1943o(AbstractC1943o abstractC1943o, String str, String str2) {
        this.f7013c = abstractC1943o;
        this.f7011a = str;
        this.f7012b = str2;
        this.f7014d = new LinkedList();
    }

    /* renamed from: a */
    public void mo4004a(Object obj) {
    }

    /* renamed from: f */
    public void mo4009f(XmlPullParser xmlPullParser) {
    }

    /* renamed from: k */
    public void mo4011k(XmlPullParser xmlPullParser) {
    }
}
