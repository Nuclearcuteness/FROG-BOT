package p317k2;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8318Q;
import p308j2.InterfaceC8919h;

/* renamed from: k2.m */
/* loaded from: classes3.dex */
public abstract class AbstractC8984m {

    /* renamed from: m */
    public final C4711s f37615m;

    /* renamed from: n */
    public final AbstractC8318Q f37616n;

    /* renamed from: o */
    public final long f37617o;

    /* renamed from: p */
    public final List f37618p;

    /* renamed from: q */
    public final C8981j f37619q;

    public AbstractC8984m(C4711s c4711s, AbstractC8318Q abstractC8318Q, AbstractC8990s abstractC8990s, ArrayList arrayList) {
        AbstractC3489c.m6489z(!abstractC8318Q.isEmpty());
        this.f37615m = c4711s;
        this.f37616n = AbstractC8318Q.m13922p(abstractC8318Q);
        this.f37618p = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.f37619q = abstractC8990s.mo15085a(this);
        String str = AbstractC5617G.f22445a;
        this.f37617o = AbstractC5617G.m9293f0(abstractC8990s.f37636c, 1000000L, abstractC8990s.f37635b, RoundingMode.DOWN);
    }

    /* renamed from: a */
    public abstract String mo15074a();

    /* renamed from: b */
    public abstract InterfaceC8919h mo15075b();

    /* renamed from: d */
    public abstract C8981j mo15076d();
}
