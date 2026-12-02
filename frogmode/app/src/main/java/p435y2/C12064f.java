package p435y2;

import java.math.RoundingMode;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import p003A2.C0033C0;
import p083J5.AbstractC1943o;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p172U1.C4699m;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;

/* renamed from: y2.f */
/* loaded from: classes3.dex */
public final class C12064f extends AbstractC1943o {

    /* renamed from: e */
    public final LinkedList f50884e;

    /* renamed from: f */
    public int f50885f;

    /* renamed from: g */
    public int f50886g;

    /* renamed from: h */
    public long f50887h;

    /* renamed from: i */
    public long f50888i;

    /* renamed from: j */
    public long f50889j;

    /* renamed from: k */
    public int f50890k;

    /* renamed from: l */
    public boolean f50891l;

    /* renamed from: m */
    public C12059a f50892m;

    public C12064f(String str) {
        super(null, str, "SmoothStreamingMedia");
        this.f50890k = -1;
        this.f50892m = null;
        this.f50884e = new LinkedList();
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: a */
    public final void mo4004a(Object obj) {
        if (obj instanceof C12060b) {
            this.f50884e.add((C12060b) obj);
        } else if (obj instanceof C12059a) {
            AbstractC3489c.m6426F(this.f50892m == null);
            this.f50892m = (C12059a) obj;
        }
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: b */
    public final Object mo4005b() {
        C12059a c12059a;
        long m9293f0;
        LinkedList linkedList = this.f50884e;
        int size = linkedList.size();
        C12060b[] c12060bArr = new C12060b[size];
        linkedList.toArray(c12060bArr);
        C12059a c12059a2 = this.f50892m;
        if (c12059a2 != null) {
            C4701n c4701n = new C4701n(new C4699m(c12059a2.f50853a, null, "video/mp4", c12059a2.f50854b));
            for (int i8 = 0; i8 < size; i8++) {
                C12060b c12060b = c12060bArr[i8];
                int i9 = c12060b.f50856a;
                if (i9 == 2 || i9 == 1) {
                    int i10 = 0;
                    while (true) {
                        C4711s[] c4711sArr = c12060b.f50865j;
                        if (i10 < c4711sArr.length) {
                            C4709r m7810a = c4711sArr[i10].m7810a();
                            m7810a.f18484q = c4701n;
                            c4711sArr[i10] = new C4711s(m7810a);
                            i10++;
                        }
                    }
                }
            }
        }
        int i11 = this.f50885f;
        int i12 = this.f50886g;
        long j8 = this.f50887h;
        long j9 = this.f50888i;
        long j10 = this.f50889j;
        int i13 = this.f50890k;
        boolean z8 = this.f50891l;
        C12059a c12059a3 = this.f50892m;
        long j11 = -9223372036854775807L;
        if (j9 == 0) {
            c12059a = c12059a3;
            m9293f0 = -9223372036854775807L;
        } else {
            String str = AbstractC5617G.f22445a;
            c12059a = c12059a3;
            m9293f0 = AbstractC5617G.m9293f0(j9, 1000000L, j8, RoundingMode.DOWN);
        }
        if (j10 != 0) {
            String str2 = AbstractC5617G.f22445a;
            j11 = AbstractC5617G.m9293f0(j10, 1000000L, j8, RoundingMode.DOWN);
        }
        return new C12061c(i11, i12, m9293f0, j11, i13, z8, c12059a, c12060bArr);
    }

    @Override // p083J5.AbstractC1943o
    /* renamed from: j */
    public final void mo4010j(XmlPullParser xmlPullParser) {
        this.f50885f = AbstractC1943o.m4003i(xmlPullParser, "MajorVersion");
        this.f50886g = AbstractC1943o.m4003i(xmlPullParser, "MinorVersion");
        this.f50887h = AbstractC1943o.m4002h(xmlPullParser, "TimeScale", 10000000L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
        if (attributeValue == null) {
            throw new C0033C0("Duration", 2);
        }
        try {
            this.f50888i = Long.parseLong(attributeValue);
            this.f50889j = AbstractC1943o.m4002h(xmlPullParser, "DVRWindowLength", 0L);
            this.f50890k = AbstractC1943o.m4001g(xmlPullParser, "LookaheadCount");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
            this.f50891l = attributeValue2 != null ? Boolean.parseBoolean(attributeValue2) : false;
            m4012l(Long.valueOf(this.f50887h), "TimeScale");
        } catch (NumberFormatException e3) {
            throw C4670V.m7744b(null, e3);
        }
    }
}
