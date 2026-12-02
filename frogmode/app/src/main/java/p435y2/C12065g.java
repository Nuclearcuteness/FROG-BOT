package p435y2;

import java.util.ArrayList;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import p003A2.C0033C0;
import p083J5.AbstractC1943o;
import p172U1.C4670V;
import p172U1.C4711s;

/* renamed from: y2.g */
/* loaded from: classes3.dex */
public final class C12065g extends AbstractC1943o {

    /* renamed from: e */
    public final String f50893e;

    /* renamed from: f */
    public final LinkedList f50894f;

    /* renamed from: g */
    public int f50895g;

    /* renamed from: h */
    public String f50896h;

    /* renamed from: i */
    public long f50897i;

    /* renamed from: j */
    public String f50898j;

    /* renamed from: k */
    public String f50899k;

    /* renamed from: l */
    public int f50900l;

    /* renamed from: m */
    public int f50901m;

    /* renamed from: n */
    public int f50902n;

    /* renamed from: o */
    public int f50903o;

    /* renamed from: p */
    public String f50904p;

    /* renamed from: q */
    public ArrayList f50905q;

    /* renamed from: r */
    public long f50906r;

    public C12065g(AbstractC1943o abstractC1943o, String str) {
        super(abstractC1943o, str, "StreamIndex");
        this.f50893e = str;
        this.f50894f = new LinkedList();
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: a */
    public final void mo4004a(Object obj) {
        if (obj instanceof C4711s) {
            this.f50894f.add((C4711s) obj);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 y2.b, still in use, count: 2, list:
          (r3v0 y2.b) from 0x007f: MOVE (r27v0 y2.b) = (r3v0 y2.b) (LINE:128)
          (r3v0 y2.b) from 0x004c: MOVE (r27v2 y2.b) = (r3v0 y2.b) (LINE:77)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p083J5.AbstractC1943o
    /* renamed from: b */
    public final java.lang.Object mo4005b() {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p435y2.C12065g.mo4005b():java.lang.Object");
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: d */
    public final boolean mo4007d(String str) {
        return "c".equals(str);
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: j */
    public final void mo4010j(XmlPullParser xmlPullParser) {
        int i8 = 1;
        if (!"c".equals(xmlPullParser.getName())) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new C0033C0("Type", 2);
            }
            if (!"audio".equalsIgnoreCase(attributeValue)) {
                if ("video".equalsIgnoreCase(attributeValue)) {
                    i8 = 2;
                } else {
                    if (!"text".equalsIgnoreCase(attributeValue)) {
                        throw C4670V.m7744b("Invalid key value[" + attributeValue + "]", null);
                    }
                    i8 = 3;
                }
            }
            this.f50895g = i8;
            m4012l(Integer.valueOf(i8), "Type");
            if (this.f50895g == 3) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                if (attributeValue2 == null) {
                    throw new C0033C0("Subtype", 2);
                }
                this.f50896h = attributeValue2;
            } else {
                this.f50896h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            m4012l(this.f50896h, "Subtype");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
            this.f50898j = attributeValue3;
            m4012l(attributeValue3, "Name");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
            if (attributeValue4 == null) {
                throw new C0033C0("Url", 2);
            }
            this.f50899k = attributeValue4;
            this.f50900l = AbstractC1943o.m4001g(xmlPullParser, "MaxWidth");
            this.f50901m = AbstractC1943o.m4001g(xmlPullParser, "MaxHeight");
            this.f50902n = AbstractC1943o.m4001g(xmlPullParser, "DisplayWidth");
            this.f50903o = AbstractC1943o.m4001g(xmlPullParser, "DisplayHeight");
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
            this.f50904p = attributeValue5;
            m4012l(attributeValue5, "Language");
            long m4001g = AbstractC1943o.m4001g(xmlPullParser, "TimeScale");
            this.f50897i = m4001g;
            if (m4001g == -1) {
                this.f50897i = ((Long) m4006c("TimeScale")).longValue();
            }
            this.f50905q = new ArrayList();
            return;
        }
        int size = this.f50905q.size();
        long m4002h = AbstractC1943o.m4002h(xmlPullParser, "t", -9223372036854775807L);
        if (m4002h == -9223372036854775807L) {
            if (size == 0) {
                m4002h = 0;
            } else {
                if (this.f50906r == -1) {
                    throw C4670V.m7744b("Unable to infer start time", null);
                }
                m4002h = this.f50906r + ((Long) this.f50905q.get(size - 1)).longValue();
            }
        }
        this.f50905q.add(Long.valueOf(m4002h));
        this.f50906r = AbstractC1943o.m4002h(xmlPullParser, "d", -9223372036854775807L);
        long m4002h2 = AbstractC1943o.m4002h(xmlPullParser, "r", 1L);
        if (m4002h2 > 1 && this.f50906r == -9223372036854775807L) {
            throw C4670V.m7744b("Repeated chunk with unspecified duration", null);
        }
        while (true) {
            long j8 = i8;
            if (j8 >= m4002h2) {
                return;
            }
            this.f50905q.add(Long.valueOf((this.f50906r * j8) + m4002h));
            i8++;
        }
    }
}
