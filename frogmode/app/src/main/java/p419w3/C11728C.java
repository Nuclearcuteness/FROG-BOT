package p419w3;

import android.content.ComponentName;
import android.net.Uri;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p037E2.InterfaceC0736r;
import p102L6.EnumC2975a;
import p172U1.C4670V;
import p195W6.AbstractC5444k;
import p225a2.C5887k;
import p266e7.AbstractC7034a;
import p407v.AbstractC11365d;
import p407v.C11368e0;
import p407v.C11405x;
import p431x7.C11921j;
import p432y.C11949F0;
import p435y2.C12061c;
import p435y2.C12064f;
import p441z.AbstractC12290m;
import p441z.C12278a;
import p441z.C12282e;
import p441z.C12285h;

/* renamed from: w3.C */
/* loaded from: classes3.dex */
public final class C11728C implements InterfaceC0736r {

    /* renamed from: m */
    public final /* synthetic */ int f49596m;

    /* renamed from: n */
    public Object f49597n;

    public /* synthetic */ C11728C(int i8, Object obj) {
        this.f49596m = i8;
        this.f49597n = obj;
    }

    @Override // p037E2.InterfaceC0736r
    /* renamed from: X */
    public Object mo1600X(Uri uri, C5887k c5887k) {
        try {
            XmlPullParser newPullParser = ((XmlPullParserFactory) this.f49597n).newPullParser();
            newPullParser.setInput(c5887k, null);
            return (C12061c) new C12064f(uri.toString()).m4008e(newPullParser);
        } catch (XmlPullParserException e3) {
            throw C4670V.m7744b(null, e3);
        }
    }

    /* renamed from: a */
    public Object m18938a(C11949F0 c11949f0, Float f8, Float f9, C12282e c12282e, C12285h c12285h) {
        switch (this.f49596m) {
            case 5:
                Object m19501a = AbstractC12290m.m19501a(c11949f0, f8.floatValue(), AbstractC11365d.m18571b(0.0f, f9.floatValue(), 28), (C11405x) this.f49597n, c12282e, c12285h);
                return m19501a == EnumC2975a.f10724m ? m19501a : (C12278a) m19501a;
            default:
                float floatValue = f8.floatValue();
                float floatValue2 = f9.floatValue();
                Object m19502b = AbstractC12290m.m19502b(c11949f0, Math.signum(floatValue2) * Math.abs(floatValue), floatValue, AbstractC11365d.m18571b(0.0f, floatValue2, 28), (C11368e0) this.f49597n, c12282e, c12285h);
                return m19502b == EnumC2975a.f10724m ? m19502b : (C12278a) m19502b;
        }
    }

    public String toString() {
        switch (this.f49596m) {
            case 3:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.f49597n).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    public C11728C(int i8) {
        this.f49596m = i8;
        switch (i8) {
            case 2:
                try {
                    this.f49597n = XmlPullParserFactory.newInstance();
                    return;
                } catch (XmlPullParserException e3) {
                    throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
                }
            default:
                return;
        }
    }

    public C11728C(InputStream inputStream) {
        this.f49596m = 1;
        AbstractC5444k.m9028h(inputStream, "stream");
        this.f49597n = new C11921j(inputStream, AbstractC7034a.f28352a);
    }
}
